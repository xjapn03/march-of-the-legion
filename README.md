# March of the Legion

## Uso del programa

Para ejecutar el programa debes pasar los parametros en la forma `clave=valor`. A continuacion los ejemplos y explicaciones:

### Ejemplos de ejecucion

- Ejecutar con simbolos numericos para tropas:  
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=i t=n u=1,1,2,3,5 f=6

- Ejecutar con simbolos  simbolos de caracteres para tropas: 
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=i t=c u=1,1,2,3,5 f=6

- Ejecutar que genera error parametros invalidos:
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=1 t= r=12345


## Parametros
| Parametro | Descripcion                                                                 | Valores permitidos                     | Obligatorio |
| --------- | --------------------------------------------------------------------------- | -------------------------------------- | ----------- |
| `a`       | Algoritmo de ordenamiento a usar                                            | `i`, `b`, `q`, `h`, `m`, `r`, `c`, `s` | Si          |
| `t`       | Tipo de simbolos para representar tropas                                    | `n` (numeros), `c` (caracteres)        | Si          |
| `u`       | Cantidad de unidades para cada tipo de tropa (5 valores separados por coma) | Enteros positivos, ej: `1,1,2,3,5`     | Si          |
| `f`       | Tamaño del campo de batalla (lado del tablero cuadrado)                     | Entero entre 5 y 1000                  | Si          |


## Algoritmos
| Codigo | Algoritmo      |
| ------ | -------------- |
| `i`    | Insertion Sort |
| `b`    | Bubble Sort    |
| `q`    | Quick Sort     |
| `h`    | Heap Sort      |
| `m`    | Merge Sort     |
| `r`    | Radix Sort     |


## Tropas
| Posicion en `u` | Tropa     | Simbolo (tipo `c`) |
| --------------- | --------- | ------------------ |
| 1               | Commander | C                  |
| 2               | Medic     | M                  |
| 3               | Infantry  | I                  |
| 4               | Sniper    | S                  |
| 5               | Tank      | T                  |
