# March of the Legion

## Uso del programa

Para ejecutar el programa debes pasar los parámetros en la forma `clave=valor`. A continuación los ejemplos y explicaciones:

### Ejemplos de ejecución

- Ejecutar con símbolos numéricos para tropas:  
  ```bash
  java -jar target/marchofthelegion-1.0-SNAPSHOT.jar a=i t=n u=1,1,2,3,5 f=6

- Ejecutar con símbolos  símbolos de caracteres para tropas: 
  ```bash
  java -jar target/marchofthelegion-1.0-SNAPSHOT.jar a=i t=c u=1,1,2,3,5 f=6

- Ejecutar que genera error parámetros inválidos:
  ```bash
  java -jar target/marchofthelegion-1.0-SNAPSHOT.jar a=1 t= r=12345


## Parametros
| Parámetro | Descripción                                                                 | Valores permitidos                     | Obligatorio |
| --------- | --------------------------------------------------------------------------- | -------------------------------------- | ----------- |
| `a`       | Algoritmo de ordenamiento a usar                                            | `i`, `b`, `q`, `h`, `m`, `r`, `c`, `s` | Sí          |
| `t`       | Tipo de símbolos para representar tropas                                    | `n` (números), `c` (caracteres)        | Sí          |
| `u`       | Cantidad de unidades para cada tipo de tropa (5 valores separados por coma) | Enteros positivos, ej: `1,1,2,3,5`     | Sí          |
| `f`       | Tamaño del campo de batalla (lado del tablero cuadrado)                     | Entero entre 5 y 1000                  | Sí          |


## Algoritmos
| Código | Algoritmo      |
| ------ | -------------- |
| `i`    | Insertion Sort |
| `b`    | Bubble Sort    |
| `q`    | Quick Sort     |
| `h`    | Heap Sort      |
| `m`    | Merge Sort     |
| `r`    | Radix Sort     |


## Tropas
| Posición en `u` | Tropa     | Símbolo (tipo `c`) |
| --------------- | --------- | ------------------ |
| 1               | Commander | C                  |
| 2               | Medic     | M                  |
| 3               | Infantry  | I                  |
| 4               | Sniper    | S                  |
| 5               | Tank      | T                  |
