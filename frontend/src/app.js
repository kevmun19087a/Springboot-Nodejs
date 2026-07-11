const express = require('express');
const path = require('path');

const indexRoutes = require('./routes/index');
const librosRoutes = require('./routes/libros');
const prestamosRoutes = require('./routes/prestamos');

const app = express();
const PORT = process.env.PORT || 3000;

// Motor de plantillas EJS
app.set('view engine', 'ejs');
app.set('views', path.join(__dirname, 'views'));

// Archivos estaticos (CSS)
app.use(express.static(path.join(__dirname, 'public')));

// Para leer datos de formularios (application/x-www-form-urlencoded)
app.use(express.urlencoded({ extended: true }));
app.use(express.json());

// Rutas
app.use('/', indexRoutes);
app.use('/libros', librosRoutes);
app.use('/prestamos', prestamosRoutes);

// Manejo simple de rutas no encontradas
app.use((req, res) => {
    res.status(404).send('Pagina no encontrada');
});

app.listen(PORT, () => {
    console.log(`Frontend corriendo en http://localhost:${PORT}`);
    console.log(`Consumiendo API en: ${process.env.API_URL || 'http://localhost:8080/api'}`);
});
