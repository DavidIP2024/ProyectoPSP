
# Protocolo de la calculadora distribuida

## 1. Comunicación

- Transporte: TCP.
- Puerto: 5813.
- Codificación: UTF-8.
- Formato: texto, una petición por línea y una respuesta por línea.
- El cliente envía las peticiones y el servidor responde.

## 2. Comandos

| Petición | Respuesta correcta | Errores |
|---|---|---|
| SUMA a b | OK resultado | ERR 400, ERR 409 |
| RESTA a b | OK resultado | ERR 400, ERR 409 |
| MULT a b | OK resultado | ERR 400, ERR 409 |
| DIV a b | OK resultado | ERR 400, ERR 409, ERR 422 |
| HISTORIAL | OK HISTORIAL ... | Ninguno |
| ADIOS | OK ADIOS | Ninguno |

Los operandos pueden ser números enteros, decimales con punto o ANS.

## 3. Códigos de error

- ERR 400: comando desconocido, formato incorrecto o número no válido.
- ERR 409: se intenta utilizar ANS sin haber realizado antes una operación correcta.
- ERR 422: división entre cero.

## 4. Estado del servidor

Cada cliente tiene su propio último resultado, llamado ANS.

El historial es compartido por todos los clientes y almacena las 10 últimas operaciones correctas, junto con la IP y el puerto del cliente.

El historial se mantiene en memoria y se protege frente a accesos simultáneos.

## 5. Finalización

El cliente puede enviar ADIOS para terminar la sesión.

El servidor responde OK ADIOS y cierra la conexión.

Si el cliente se desconecta inesperadamente, el servidor cierra únicamente esa conexión y continúa funcionando.

## 6. Ejemplo de sesión

Cliente: SUMA 3 4
Servidor: OK 7

Cliente: MULT ANS 10
Servidor: OK 70

Cliente: DIV 10 0
Servidor: ERR 422

Cliente: HISTORIAL
Servidor: OK HISTORIAL SUMA 3 4 = 7 || MULT ANS 10 = 70

Cliente: ADIOS
Servidor: OK ADIOS
