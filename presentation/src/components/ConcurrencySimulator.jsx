import { useState, useEffect } from 'react';
import { Container, Box, Typography, Button, Card, CardContent, Grid, Alert, Divider } from '@mui/material';
import api from '../api/api';

export default function ConcurrencySimulator() {
  const [targetSlot, setTargetSlot] = useState(null);
  const [simulationLog, setSimulationLog] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    fetchTargetSlot();
  }, []);

  const fetchTargetSlot = async () => {
    try {
      const res = await api.get('/availability/provider/1');
      if (res.data && res.data.length > 0) {
        setTargetSlot(res.data[0]);
      } else {
        setError('No available slots found for Provider 1. Please restart backend to reseed database.');
      }
    } catch (err) {
      setError('Failed to fetch slot data.');
    }
  };

  const runSimulation = async () => {
    if (!targetSlot) return;
    setLoading(true);
    setSimulationLog(null);
    setError('');

    const payloadUserA = { userId: 1, providerId: 1, serviceId: 1, availabilityId: targetSlot.availabilityId };
    const payloadUserB = { userId: 2, providerId: 1, serviceId: 1, availabilityId: targetSlot.availabilityId };

    const startTime = performance.now();

    const requestA = api.post('/appointments/create', payloadUserA)
      .then(res => ({ user: 'User A', status: 'Success (200 OK)', data: res.data }))
      .catch(err => ({ user: 'User A', status: 'Failed', error: err.response?.data?.message || err.message }));

    const requestB = api.post('/appointments/create', payloadUserB)
      .then(res => ({ user: 'User B', status: 'Success (200 OK)', data: res.data }))
      .catch(err => ({ user: 'User B', status: 'Failed', error: err.response?.data?.message || err.message }));

    const [resultA, resultB] = await Promise.all([requestA, requestB]);
    const endTime = performance.now();

    setSimulationLog({
      duration: (endTime - startTime).toFixed(2),
      resultA,
      resultB
    });
    setLoading(false);
    
    fetchTargetSlot();
  };

  return (
    <Container maxWidth="md">
      <Box sx={{ mt: 8, mb: 8 }}>
        <Typography variant="h4" gutterBottom>Concurrency Control Simulation</Typography>
        <Typography variant="body1" color="textSecondary" sx={{ mb: 4 }}>
           Executes two simultaneous POST requests to book the exact same availability slot. 
        </Typography>

        {error && <Alert severity="error" sx={{ mb: 3 }}>{error}</Alert>}

        <Card variant="outlined" sx={{ mb: 4 }}>
          <CardContent sx={{ textAlign: 'center' }}>
            <Typography variant="h6" gutterBottom>Target Resource</Typography>
            {targetSlot ? (
              <Box sx={{ p: 2, bgcolor: '#f5f5f5', borderRadius: 1, mb: 3, display: 'inline-block' }}>
                <Typography variant="body2" sx={{ fontFamily: 'monospace' }}>
                  AvailabilityID: {targetSlot.availabilityId} <br/>
                  Date: {targetSlot.availableDate} <br/>
                  Time: {targetSlot.startTime} - {targetSlot.endTime}
                </Typography>
              </Box>
            ) : (
              <Typography color="error">Target slot unavailable.</Typography>
            )}
            
            <Box>
              <Button 
                variant="contained" 
                color="error" 
                size="large"
                onClick={runSimulation}
                disabled={!targetSlot || loading}
              >
                {loading ? 'Executing...' : 'Trigger Race Condition'}
              </Button>
            </Box>
          </CardContent>
        </Card>

        {simulationLog && (
          <Box>
            <Typography variant="h6" gutterBottom>Execution Results ({simulationLog.duration}ms)</Typography>
            <Grid container spacing={3}>
              <Grid item xs={12} md={6}>
                <ResultTerminal result={simulationLog.resultA} />
              </Grid>
              <Grid item xs={12} md={6}>
                <ResultTerminal result={simulationLog.resultB} />
              </Grid>
            </Grid>
          </Box>
        )}
      </Box>
    </Container>
  );
}

function ResultTerminal({ result }) {
  const isSuccess = result.status.includes('Success');
  return (
    <Box sx={{ 
      backgroundColor: '#1e1e1e', 
      color: isSuccess ? '#4caf50' : '#f44336', 
      p: 2, 
      borderRadius: 1, 
      fontFamily: 'monospace',
      height: '100%',
      minHeight: '200px'
    }}>
      <Typography variant="subtitle2" sx={{ color: '#fff', borderBottom: '1px solid #333', pb: 1, mb: 1 }}>
        Thread: {result.user}
      </Typography>
      <Typography variant="body2">Status: {result.status}</Typography>
      <Divider sx={{ my: 1, borderColor: '#333' }} />
      <pre style={{ margin: 0, whiteSpace: 'pre-wrap', wordBreak: 'break-all' }}>
        {isSuccess 
          ? JSON.stringify(result.data, null, 2) 
          : `Exception:\n${result.error}`
        }
      </pre>
    </Box>
  );
}