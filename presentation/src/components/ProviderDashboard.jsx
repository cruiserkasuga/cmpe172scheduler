import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { Container, Box, Typography, Button, Card, CardContent, Divider, Stack } from '@mui/material';
import actuatorApi from '../api/actuator';

export default function ProviderDashboard() {
  const navigate = useNavigate();
  const [actuatorData, setActuatorData] = useState(null);
  const [dataType, setDataType] = useState('');

  const fetchHealth = async () => {
    try {
      const res = await actuatorApi.get('/health');
      setActuatorData(res.data);
      setDataType('System Health');
    } catch (err) {
      setActuatorData(err.response?.data || err.message);
      setDataType('System Health (Error)');
    }
  };

  const fetchMetrics = async () => {
    try {
      const res = await actuatorApi.get('/metrics/bookings.failed');
      setActuatorData(res.data);
      setDataType('Failed Bookings Metric');
    } catch (err) {
      if (err.response?.status === 404) {
        setActuatorData({ message: "Metric 'bookings.failed' not found. It may not be initialized until a failure occurs." });
      } else {
        setActuatorData(err.response?.data || err.message);
      }
      setDataType('Failed Bookings Metric (Error)');
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('providerId');
    navigate('/login');
  };

  return (
    <Container maxWidth="md">
      <Box sx={{ mt: 8, mb: 8 }}>
        <Box display="flex" justifyContent="space-between" alignItems="center" mb={4}>
          <Typography variant="h4">Provider Management Dashboard</Typography>
          <Button variant="outlined" color="error" onClick={handleLogout}>Logout</Button>
        </Box>

        <Card variant="outlined" sx={{ mb: 4 }}>
          <CardContent>
            <Typography variant="h6" gutterBottom>System Monitoring (Actuator)</Typography>
            <Typography variant="body2" color="textSecondary" sx={{ mb: 3 }}>
              Trigger  calls to Spring Boot Atuator and distributed boundaries.
            </Typography>
            
            <Stack direction="row" spacing={2}>
              <Button variant="contained" color="primary" onClick={fetchHealth}>
                GET /actuator/health
              </Button>
              <Button variant="contained" color="secondary" onClick={fetchMetrics}>
                GET /actuator/metrics/bookings.failed
              </Button>
            </Stack>
          </CardContent>
        </Card>

        {actuatorData && (
          <Box sx={{ 
            backgroundColor: '#1e1e1e', 
            color: '#d4d4d4', 
            p: 3, 
            borderRadius: 1, 
            fontFamily: 'monospace',
            overflowX: 'auto'
          }}>
            <Typography variant="caption" sx={{ color: '#569cd6', display: 'block', mb: 2 }}>
              // Output for: {dataType}
            </Typography>
            <pre style={{ margin: 0 }}>
              {JSON.stringify(actuatorData, null, 2)}
            </pre>
          </Box>
        )}
      </Box>
    </Container>
  );
}