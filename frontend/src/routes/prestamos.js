const express = require('express');
const router = express.Router();
const apiClient = require('../services/apiClient');

// Listado de prestamos
router.get('/', async (req, res) => {
    try {
        const { data: prestamos } = await apiClient.get('/prestamos');
        res.render('prestamos/lista', { prestamos, error: null });
    } catch (err) {
        console.error('Error al listar prestamos:', err.message);
        res.render('prestamos/lista', { prestamos: [], error: 'No se pudieron cargar los prestamos.' });
    }
});

// Formulario para registrar un nuevo prestamo
router.get('/nuevo', async (req, res) => {
    try {
        const { data: libros } = await apiClient.get('/libros');
        const librosDisponibles = libros.filter(l => l.disponible);
        res.render('prestamos/formulario', {
            libros: librosDisponibles,
            errorGeneral: null,
            errores: null,
            valores: { prestatario: '', fechaPrestamo: new Date().toISOString().split('T')[0] }
        });
    } catch (err) {
        console.error('Error al obtener libros:', err.message);
        res.render('prestamos/formulario', {
            libros: [],
            errorGeneral: 'No se pudieron cargar los libros disponibles.',
            errores: null,
            valores: { prestatario: '', fechaPrestamo: '' }
        });
    }
});

// Registrar el prestamo
router.post('/guardar', async (req, res) => {
    const { libroId, prestatario, fechaPrestamo } = req.body;

    try {
        await apiClient.post('/prestamos', { libroId: Number(libroId), prestatario, fechaPrestamo });
        res.redirect('/prestamos');
    } catch (err) {
        console.error('Error al registrar prestamo:', err.message);
        const errorGeneral = err.response?.data?.mensaje || 'Ocurrio un error al registrar el prestamo.';
        const errores = err.response?.data?.errores || null;

        let libros = [];
        try {
            const { data } = await apiClient.get('/libros');
            libros = data.filter(l => l.disponible);
        } catch (e) { /* si tampoco carga esto, dejamos libros vacio */ }

        res.render('prestamos/formulario', {
            libros,
            errorGeneral,
            errores,
            valores: { prestatario, fechaPrestamo }
        });
    }
});

// Marcar como devuelto
router.get('/devolver/:id', async (req, res) => {
    try {
        await apiClient.put(`/prestamos/${req.params.id}/devolver`);
    } catch (err) {
        console.error('Error al marcar devolucion:', err.message);
    }
    res.redirect('/prestamos');
});

// Eliminar prestamo
router.get('/eliminar/:id', async (req, res) => {
    try {
        await apiClient.delete(`/prestamos/${req.params.id}`);
    } catch (err) {
        console.error('Error al eliminar prestamo:', err.message);
    }
    res.redirect('/prestamos');
});

module.exports = router;
