const express = require('express');
const router = express.Router();
const apiClient = require('../services/apiClient');

router.get('/', async (req, res) => {
    try {
        const { data: estadisticas } = await apiClient.get('/estadisticas');
        res.render('index', { estadisticas, error: null });
    } catch (err) {
        console.error('Error al obtener estadisticas:', err.message);
        res.render('index', {
            estadisticas: { totalLibros: 0, librosDisponibles: 0, prestamosActivos: 0 },
            error: 'No se pudo conectar con el backend. Verifica que la API este corriendo.'
        });
    }
});

module.exports = router;
