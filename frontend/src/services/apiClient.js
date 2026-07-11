const axios = require('axios');

// URL base de la API del backend Spring Boot (configurable por variable de entorno)
const API_URL = process.env.API_URL || 'http://localhost:8080/api';

const apiClient = axios.create({
    baseURL: API_URL,
    timeout: 5000,
    headers: { 'Content-Type': 'application/json' }
});

module.exports = apiClient;
