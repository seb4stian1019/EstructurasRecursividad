# Taller de Recursividad (Java)

Objetivo: aplicar recursividad para resolver problemas. Este proyecto implementa dos ejercicios (independientes):

- Producto de dos números usando sumas (`src/ProductoPorSumas.java`)
- Serie de Padovan (`src/Padovan.java`)

## Requisitos
- JDK 8+ instalado y `javac`/`java` disponibles en PATH.

## Compilar y ejecutar (Windows PowerShell)
```powershell
# Desde la raíz del proyecto
if (!(Test-Path out)) { New-Item -ItemType Directory -Path out | Out-Null }
# Compilar todos los programas
javac -d out src/*.java

# Ejecutar cada programa de forma independiente
java -cp out ProductoPorSumas
java -cp out Padovan
```

## Uso
- Producto por sumas: ingresa dos enteros `a` y `b` cuando lo solicite.
- Padovan: ingresa `n` (>=0) cuando lo solicite.

## Detalles de implementación
- `Recursivo.productoPorSumas(int a, int b)`: manejo de `b` negativo, caso base b=0.
- `Recursivo.padovan(int n)`: casos base P(0)=P(1)=P(2)=1 y recurre como P(n-2)+P(n-3).

## Entrega
1) Crea un repositorio en GitHub (p. ej., "taller-recursividad-java").
2) Sube estos archivos (`src/ProductoPorSumas.java`, `src/Padovan.java`, `README.md`).
3) Comparte el enlace público del repositorio.
4) Fecha límite: 28-Agosto-2025.
