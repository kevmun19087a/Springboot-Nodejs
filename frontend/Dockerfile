FROM node:20-alpine

WORKDIR /app

# Copiamos primero package.json para aprovechar la cache de dependencias
COPY package.json ./
RUN npm install --omit=dev

# Copiamos el resto del codigo fuente
COPY src ./src

EXPOSE 3000

CMD ["node", "src/app.js"]
