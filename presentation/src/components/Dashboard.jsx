import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import { 
  Container, Box, Typography, Button, FormControl, InputLabel, 
  Select, MenuItem, Alert, Card, CardContent, Divider,
  Table, TableBody, TableCell, TableContainer, TableHead, TableRow, Paper, Chip
} from '@mui/material';import api from '../api/api';

export default function Dashboard() {
  const navigate = useNavigate();
  const userId = localStorage.getItem('userId');

  const [services, setServices] = useState([]);
  const [providers, setProviders] = useState([]);
  const [availabilities, setAvailabilities] = useState([]);

  const [selectedService, setSelectedService] = useState('');
  const [selectedProvider, setSelectedProvider] = useState('');
  const [selectedAvailability, setSelectedAvailability] = useState('');

  const [myAppointments, setMyAppointments] = useState([]);

  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  
  const [syncLog, setSyncLog] = useState('');

  useEffect(() => {
    if (!userId) {
      navigate('/login');
      return;
    }
    fetchInitialData();
    fetchMyAppointments();
  }, [userId, navigate]);

  const fetchInitialData = async () => {
    try {
      const [servicesRes, providersRes] = await Promise.all([
        api.get('/services'),
        api.get('/providers')
      ]);
      setServices(servicesRes.data);
      setProviders(providersRes.data);
    } catch (err) {
      setError('Failed to load scheduling data.');
    }
  };

  const fetchMyAppointments = async () => {
    try {
      const res = await api.get(`/appointments/user/${userId}`);
      setMyAppointments(res.data);
    } catch (err) {
      console.error('Failed to load user appointments', err);
    }
  };

  const handleProviderChange = async (e) => {
    const providerId = e.target.value;
    setSelectedProvider(providerId);
    setSelectedAvailability('');
    
    try {
      const availRes = await api.get(`/availability/provider/${providerId}`);
      setAvailabilities(availRes.data);
    } catch (err) {
      setError('Failed to load provider availability.');
    }
  };

  const handleBooking = async () => {
    setError('');
    setSuccess('');
    setSyncLog(''); 
    
    const payload = {
      userId: parseInt(userId),
      providerId: selectedProvider,
      serviceId: selectedService,
      availabilityId: selectedAvailability
    };

    try {
      const res = await api.post('/appointments/create', payload);
      setSuccess('Appointment booked successfully.');
      
      if (res.data.syncLog) {
        setSyncLog(res.data.syncLog);
      }

      setSelectedService('');
      setSelectedProvider('');
      setSelectedAvailability('');
      setAvailabilities([]);
      fetchMyAppointments();
    } catch (err) {
      setError(err.response?.data?.message || 'Booking failed due to conflict or system error.');
    }
  };

  const getServiceName = (id) => {
    const service = services.find(s => s.serviceId === id);
    return service ? service.serviceType : `Service ID: ${id}`;
  };

  const getProviderName = (id) => {
    const provider = providers.find(p => p.providerId === id);
    return provider ? `Dr. ${provider.lastName}` : `Provider ID: ${id}`;
  };

  return (
    <Container maxWidth="md">
      <Box sx={{ mt: 8, mb: 8 }}>
        <Typography variant="h4" gutterBottom>Book an Appointment</Typography>
        
        {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}
        {success && <Alert severity="success" sx={{ mb: 2 }}>{success}</Alert>}

        {/* Distributed System Terminal UI */}
        {syncLog && (
          <Box sx={{ 
            backgroundColor: '#1e1e1e', 
            color: '#00ff00', 
            p: 2, 
            borderRadius: 1, 
            mb: 3, 
            fontFamily: 'monospace',
            fontSize: '0.875rem'
          }}>
            <Typography variant="caption" sx={{ color: '#888', display: 'block', mb: 1 }}>
              --  Distributed Boundary Called --
            </Typography>
            &gt; {syncLog}
          </Box>
        )}

        <Card variant="outlined" sx={{ mb: 6 }}>
          <CardContent>
            <FormControl fullWidth margin="normal">
              <InputLabel id="service-select-label">Select Service</InputLabel>
              <Select
                labelId="service-select-label"
                value={selectedService}
                label="Select Service"
                onChange={(e) => setSelectedService(e.target.value)}
              >
                {services.map((s) => (
                  <MenuItem key={s.serviceId} value={s.serviceId}>
                    {s.serviceType} - {s.duration} mins (${s.price})
                  </MenuItem>
                ))}
              </Select>
            </FormControl>

            <FormControl fullWidth margin="normal" disabled={!selectedService}>
              <InputLabel id="provider-select-label">Select Provider</InputLabel>
              <Select
                labelId="provider-select-label"
                value={selectedProvider}
                label="Select Provider"
                onChange={handleProviderChange}
              >
                {providers.map((p) => (
                  <MenuItem key={p.providerId} value={p.providerId}>
                    {p.firstName} {p.lastName} - {p.role}
                  </MenuItem>
                ))}
              </Select>
            </FormControl>

            <FormControl fullWidth margin="normal" disabled={!selectedProvider || availabilities.length === 0}>
              <InputLabel id="availability-select-label">Select Time Slot</InputLabel>
              <Select
                labelId="availability-select-label"
                value={selectedAvailability}
                label="Select Time Slot"
                onChange={(e) => setSelectedAvailability(e.target.value)}
              >
                {availabilities.length === 0 && selectedProvider ? (
                  <MenuItem disabled value="">No slots available</MenuItem>
                ) : (
                  availabilities.map((a) => (
                    <MenuItem key={a.availabilityId} value={a.availabilityId}>
                      {a.availableDate} | {a.startTime} - {a.endTime}
                    </MenuItem>
                  ))
                )}
              </Select>
            </FormControl>

            <Button 
              variant="contained" 
              color="primary" 
              fullWidth 
              sx={{ mt: 3 }}
              disabled={!selectedService || !selectedProvider || !selectedAvailability}
              onClick={handleBooking}
            >
              Confirm Booking
            </Button>
          </CardContent>
        </Card>

        <Divider sx={{ mb: 4 }} />

        <Typography variant="h5" gutterBottom>My Upcoming Appointments</Typography>
        
        {myAppointments.length === 0 ? (
          <Typography color="textSecondary">You have no scheduled appointments.</Typography>
        ) : (
          <TableContainer component={Paper} variant="outlined">
            <Table aria-label="appointments table">
              <TableHead sx={{ backgroundColor: '#f5f5f5' }}>
                <TableRow>
                  <TableCell>Appt ID</TableCell>
                  <TableCell>Service</TableCell>
                  <TableCell>Provider</TableCell>
                  <TableCell>Slot Ref</TableCell>
                  <TableCell>Status</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {myAppointments.map((appt) => (
                  <TableRow key={appt.appointmentId}>
                    <TableCell>#{appt.appointmentId}</TableCell>
                    <TableCell>{getServiceName(appt.serviceId)}</TableCell>
                    <TableCell>{getProviderName(appt.providerId)}</TableCell>
                    <TableCell>Slot #{appt.availabilityId}</TableCell>
                    <TableCell>
                      <Chip 
                        label={appt.status} 
                        color={appt.status === 'SCHEDULED' ? 'primary' : 'default'} 
                        size="small" 
                      />
                    </TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </TableContainer>
        )}
      </Box>
    </Container>
  );
}