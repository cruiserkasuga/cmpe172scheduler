import { useState } from 'react';
import { useNavigate, Link as RouterLink } from 'react-router-dom';
import { Container, Box, Typography, TextField, Button, Alert, Link, Divider } from '@mui/material';
import api from '../api/api';

export default function Login() {
  const navigate = useNavigate();
  const [formData, setFormData] = useState({ email: '', password: '' });
  const [error, setError] = useState('');

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleUserSubmit = async (e) => {
    e.preventDefault();
    setError('');
    try {
      const response = await api.post('/users/login', formData);
      localStorage.setItem('userId', response.data.userID);
      navigate('/dashboard');
    } catch (err) {
      setError(err.response?.data?.message || 'Invalid credentials.');
    }
  };

  const handleProviderBypass = () => {
    localStorage.setItem('providerId', '1');
    navigate('/provider-dashboard');
  };

  return (
    <Container maxWidth="xs">
      <Box sx={{ mt: 8, display: 'flex', flexDirection: 'column', alignItems: 'center' }}>
        <Typography component="h1" variant="h5">Sign In</Typography>
        {error && <Alert severity="error" sx={{ width: '100%', mt: 2 }}>{error}</Alert>}
        
        <Box component="form" onSubmit={handleUserSubmit} sx={{ mt: 1, width: '100%' }}>
          <TextField
            margin="normal" required fullWidth
            label="Email Address" name="email" type="email"
            value={formData.email} onChange={handleChange} autoFocus
          />
          <TextField
            margin="normal" required fullWidth
            label="Password" name="password" type="password"
            value={formData.password} onChange={handleChange}
          />
          <Button type="submit" fullWidth variant="contained" sx={{ mt: 3, mb: 2 }}>
            Sign In as User
          </Button>
          
          <Divider sx={{ my: 2 }}>OR</Divider>
          
          <Button 
            fullWidth variant="outlined" color="secondary" 
            onClick={handleProviderBypass} sx={{ mb: 2 }}
          >
            Sign In as Provider (Admin)
          </Button>

          <Box sx={{ textAlign: 'center' }}>
            <Link component={RouterLink} to="/register" variant="body2">
              {"Don't have an account? Sign Up"}
            </Link>
          </Box>
        </Box>
      </Box>
    </Container>
  );
}