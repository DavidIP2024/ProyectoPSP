
# Calculadora distribuida

## Descripción

Proyecto de una calculadora distribuida desarrollada en Java.

El programa utiliza una arquitectura cliente-servidor mediante conexiones TCP.

Las operaciones se realizan en el servidor y los clientes pueden conectarse simultáneamente.

## Tecnologías utilizadas

- Java.
- Sockets TCP.
- BufferedReader.
- PrintWriter.
- Threads.
- Git y GitHub.

## Clases

- Servidor.java: inicia el servidor y acepta conexiones.
- Cliente.java: permite enviar comandos desde la consola.
- ManejadorCliente.java: procesa las peticiones de cada cliente.
- RegistroCompartido.java: almacena las últimas diez operaciones.

## Puerto

El servidor utiliza el puerto 5813.

## Comandos disponibles

| Comando | Función |
|---|---|
| SUMA a b | Suma dos números |
| RESTA a b | Resta dos números |
| MULT a b | Multiplica dos números |
| DIV a b | Divide dos números |
| ANS | Utiliza el último resultado propio |
| HISTORIAL | Muestra las últimas operaciones |
| ADIOS | Cierra la conexión |

## Ejecución

1. Ejecutar primero la clase Servidor.
2. Ejecutar la clase Cliente.
3. Escribir las operaciones en la consola.

Se pueden ejecutar varios clientes simultáneamente.

## Pruebas realizadas

- Sumar dos números.
- Restar dos números.
- Multiplicar dos números.
- Dividir dos números.
- Dividir entre cero.
- Utilizar ANS.
- Consultar el historial.
- Enviar comandos incorrectos.
- Conectar varios clientes simultáneamente.
- Desconectar un cliente sin cerrar el servidor.

## Uso de inteligencia artificial

Se ha utilizado ChatGPT como herramienta de apoyo para comprender los requisitos de la práctica, organizar las clases, redactar el readme y resolver dudas sobre Java y sockets.

El código se ha revisado y adaptado durante el desarrollo para comprender su funcionamiento y poder explicarlo en la defensa oral.
