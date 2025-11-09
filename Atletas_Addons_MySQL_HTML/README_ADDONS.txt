Add-ons MySQL + HTML – Proyecto Final Atletas
Autor: René Abraham Pirir Cuc (7690-23-22174)
Fecha: 2025-11-08

Archivos:
- mysql_schema.sql
- mysql_seed.sql
- backend_patch/application-mysql.properties
- backend_patch/CorsGlobalConfig.java
- frontend_web/form_atletas.html

Pasos rápidos:
1) mysql -u root -p < mysql_schema.sql
   (opcional) mysql -u root -p < mysql_seed.sql
   Crear usuario si no existe:
   CREATE USER 'atletas_user'@'localhost' IDENTIFIED BY 'Atletas_2025!';
   GRANT ALL PRIVILEGES ON atletasdb.* TO 'atletas_user'@'localhost';
   FLUSH PRIVILEGES;

2) Copiar application-mysql.properties a src/main/resources y activar el perfil mysql en tu app.

3) Ejecutar la app y abrir Swagger: http://localhost:8080/swagger-ui/index.html

4) Servir el HTML desde un servidor estático (Live Server, python http.server o npx serve) y abrir:
   http://localhost:5500/form_atletas.html

5) Si hay problema de CORS, agrega CorsGlobalConfig y habilita http.cors().
