const express = require('express');
const router = express.Router();
const apiClient = require('../services/apiClient');

// Listado de libros
router.get('/', async (req, res) => {
    try {
        const { data: libros } = await apiClient.get('/libros');
        res.render('libros/lista', { libros, error: null });
    } catch (err) {
        console.error('Error al listar libros:', err.message);
        res.render('libros/lista', { libros: [], error: 'No se pudieron cargar los libros.' });
    }
});

// Formulario para crear un libro nuevo
router.get('/nuevo', (req, res) => {
    res.render('libros/formulario', {
        libro: { id: null, titulo: '', autor: '', isbn: '' },
        errores: null
    });
});

// Formulario para editar un libro existente
router.get('/editar/:id', async (req, res) => {
    try {
        const { data: libro } = await apiClient.get(`/libros/${req.params.id}`);
        res.render('libros/formulario', { libro, errores: null });
    } catch (err) {
        console.error('Error al obtener libro:', err.message);
        res.redirect('/libros');
    }
});

// Crear o actualizar (segun venga o no un id oculto en el formulario)
router.post('/guardar', async (req, res) => {
    const { id, titulo, autor, isbn } = req.body;
    const payload = { titulo, autor, isbn };

    try {
        if (id) {
            await apiClient.put(`/libros/${id}`, payload);
        } else {
            await apiClient.post('/libros', payload);
        }
        res.redirect('/libros');
    } catch (err) {
        const errores = err.response?.data?.errores || null;
        console.error('Error al guardar libro:', err.message);
        res.render('libros/formulario', {
            libro: { id, titulo, autor, isbn },
            errores
        });
    }
});

// Eliminar libro
router.get('/eliminar/:id', async (req, res) => {
    try {
        await apiClient.delete(`/libros/${req.params.id}`);
    } catch (err) {
        console.error('Error al eliminar libro:', err.message);
    }
    res.redirect('/libros');
});

module.exports = router;
