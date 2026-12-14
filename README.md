# Sistema de Procesamiento de Reparaciones Tecnológicas

Proyecto Final — Programación Orientada a Objetos  
Universidad Católica Andrés Bello (UCAB) — Escuela de Ingeniería Informática

## Integrantes
* [ Víctor Rodrigues - 27.670.793 ]
* [ Luis González - 28.490.786 ] 
* [ Luis Moreno - 29.933.931 ]

## Descripción del Sistema
Aplicación de consola desarrollada en Java que modela y gestiona el ciclo de vida completo de una orden de reparación en un centro de servicio técnico, abarcando desde la recepción del equipo electrónico (`ComputadoraPortatil` o `TelefonoMovil`), asignación de técnico, diagnóstico especializado, reparación y cálculo de costos, hasta la entrega final al propietario. El programa solo puede manejar una orden a la vez, por lo que al crear un dispositivo se recomienda de terminar la orden.

## Instrucciones para Compilar y Ejecutar

Extraer el .zip en la carpeta IdeaProjects de tu computadora, abrir el IntelliJ y correr el Main.java.

En caso de no querer usar el IntelliJ, podrás ejecutarlo con las siguientes instrucciones siempre y cuando tengas OpenJDK 22.0.2 o superiores instalado en la computadora.
Desde la terminal, ubicado en la carpeta raíz del proyecto (donde se encuentra `src`):

1. **Compilar el proyecto:**
   ```bash
   mkdir -p bin
   javac -d bin src/excepciones/*.java src/modelo/*.java src/modelo/dispositivo/*.java src/modelo/orden/*.java src/servicio/*.java src/main.java

Es mejor correr el programa desde IntelliJ, probablemente haya algunos errores al compilar por PowerShell debido a que hay que configurar la línea de comandos para poder compilar archivos con javac.