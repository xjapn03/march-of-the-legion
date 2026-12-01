# March of the Legion

## Uso del programa

Para ejecutar el programa debes pasar los parametros en la forma `clave=valor`. A continuacion los ejemplos y explicaciones:


### Ejemplos de ejecución

- Ejecutar con símbolos numéricos para tropas (orientación norte):
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=i t=n u=1,2,5,5,10 f=10

- Ejecutar con símbolos de caracteres para tropas (orientación sur):
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=q t=c u=1,2,5,5,10 f=10

- Ejecutar que genera error por parámetros inválidos:
  ```bash
  java -jar target/legion-1.0-SNAPSHOT.jar a=1 t= r=12345
  ```


## Parametros
| Parametro | Descripcion                                                                 | Valores permitidos                     | Obligatorio |
| --------- | --------------------------------------------------------------------------- | -------------------------------------- | ----------- |
| `a`       | Algoritmo de ordenamiento a usar                                            | `i`, `b`, `q`, `m` | Si          |
| `t`       | Tipo de simbolos para representar tropas                                    | `n` (numeros), `c` (caracteres)        | Si          |
| `u`       | Cantidad de unidades para cada tipo de tropa (5 valores separados por coma) | Enteros positivos, ej: `1,1,2,3,5`     | Si          |
| `f`       | Tamaño del campo de batalla (lado del tablero cuadrado)                     | Entero entre 5 y 1000                  | Si          |


## Algoritmos
| Codigo | Algoritmo      |
| ------ | -------------- |
| `i`    | Insertion Sort |
| `b`    | Bubble Sort    |
| `q`    | Quick Sort     |
| `m`    | Merge Sort     |


## Orientacion
| Clave | Valor      |
| ------ | -------------- |
| `s`    | Sur a Norte |
| `n`    | Norte a Sur    |
| `e`    | Oeste a Este     |
| `w`    | Este a Oeste     |

## Tropas
| Posicion en `u` | Tropa     | Simbolo (tipo `c`) | Numero (tipo `n`)
| --------------- | --------- | ------------------ |------------------
| 1               | Commander | C                  | 1
| 2               | Medic     | M                  | 2
| 3               | Infantry  | I                  | 3
| 4               | Sniper    | S                  | 4
| 5               | Tank      | T                  | 5