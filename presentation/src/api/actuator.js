import axios from "axios";

const actuatorApi = axios.create({
    baseURL: `${import.meta.env.VITE_BACK_END_URL || 'http://localhost:8080'}/actuator`,
});

export default actuatorApi;