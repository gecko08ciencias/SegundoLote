# Segundo Lote
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348.
Segundo Lote de ejercicios

70. climbing stairs
El código usa dos if para los casos base n == 1 y n == 2, y para los mayores usa un for desde 3 hasta n donde calcula pasos = actual + anterior y  anterior pasa a valer actual y actual se actualiza y vale lo mismo que pasos para la siguiente vuelta, y asi se van costruyendo hasta al final  que regresa pasos.
Para este vi como se comportaban los pasos mientras mas grande se hacia n y vi un patron similar al de fibonacci.

83.Remove duplicates
El código usa una referencia actual y un while que recorre mientras actual y actual.next no sean null y con un if compara el valor actual con el siguiente, si son distintos avanza actual, y si son iguales salta el repetido con actual.next = actual.next.next para eliminar al repetido, y al final regresa head.

88. Merge Sorted Array
El código usa tres índices desde el final (i, j, k) y un while que se repite mientras j >= 0; con un if compara nums1[i] con nums2[j] y copia el mayor en nums1[k], retrocediendo el índice correspondiente, y k retorcede.

100.Same Tree
El código usa recursión y primero dos if para los casos base, si ambos son nulos regresa verdadero y si uno es nulo y el otro no regresa falso. Luego compara los valores de las raíces y si p.val es distinto de q.val devuelve false. Si pasa esas verificaciones, llama recursivamente a isSameTree sobre los hijos izquierdos y sobre los hijos derechos, y devuelve true solo si ambas llamadas son verdaderas usando &&.

112. Path Sum
Usa recursión restando el valor de cada nodo al objetivo conforme baja. Primero el caso base, si root es null devuelve false. Luego si el nodo es hoja, compara si targetSum == root.val, es decir, si lo que queda del objetivo coincide con el valor de la hoja. Si no es hoja, llama recursivamente sobre el hijo izquierdo y sobre el hijo derecho pasando targetSum - root.val como nuevo objetivo, y devuelve true si cualquiera de las dos llamadas da true usando ||.

118.Triangulo Pascal
El codigo crea resultado, una lista de listas, y recorre con i desde 0 hasta numRows - 1. En cada iteración arma una fila nueva y siempre le agrega un 1 al inicio. Si i > 0, toma la fila anterior con resultado.get(i - 1) y llena los valores de en medio con un for desde j = 1 hasta j < i, sumando anterior.get(j - 1) + anterior.get(j), que son los dos valores de arriba a la izquierda y a la derecha. Después agrega un 1 al final de la fila. Al terminar el ciclo interno, agrega la fila a resultado. Finalmente devuelve resultado con todas las filas del triángulo. 

119.  Pascal's Triangle II
El codigo empieza con anterior que contiene solo el 1 de la fila 0. Luego recorre con i desde 1 hasta rowIndex, y en cada iteración arma una fila nueva, agrega un 1 al inicio, llena los valores de en medio con un for desde j = 1 hasta j < i sumando anterior.get(j - 1) + anterior.get(j), y agrega un 1 al final. Al terminar la fila, hace anterior = fila para que en la siguiente iteración se use como base. Cuando el ciclo termina, anterior ya es la fila rowIndex y la devuelve.

125.Valid Palindrome
El codigo primero elimina todo lo que no se una letra minuscula o un digito con replaceAll("[^a-z0-9]", ""), Después revisas si s quedó vacía con s == "", Luego recorre solo la primera mitad con i < s.length() / 2 comparando s.charAt(i) con s.charAt(s.length() - 1 - i) si en algún momento son distintos devuelve false, y si el ciclo termina sin diferencias devuelves true. 

141. Linked list cycle
El codigo tiene un ciclo usando dos referencias que avanzan a distinta velocidad. tortuga y liebre empiezan ambas en head. El while continúa mientras liebre y liebre.next no sean null, porque la liebre avanza dos pasos y hay que asegurarse de no salirse. Dentro del ciclo, tortuga avanza un nodo con tortuga = tortuga.next y liebre avanza dos con liebre = liebre.next.next. Después compara si ambas referencias apuntan al mismo nodo con tortuga == liebre: si se encuentran, significa que la liebre le dio la vuelta al ciclo y alcanzó a la tortuga, así que devuelve true. Si el while termina porque la liebre llegó al final de la lista, significa que no hay ciclo y devuelve false.


168. Excell Sheet Column Title
El codigo usa un StringBuilder llamado resultado. Mientras columnNumber > 0, primero le resta 1 para ajustar al sistema de base 26 donde las letras van de 1 a 26 en lugar de 0 a 25, luego saca el residuo de dividir entre 26 con columnNumber % 26 y lo convierte a letra sumándolo a 'A' con (char) ('A' + ...), agregando esa letra al StringBuilder. Después divide columnNumber /= 26 para seguir con el siguiente dígito. Al final invierte el StringBuilder con reverse() porque las letras se fueron agregando de derecha a izquierda, y lo devuelve como string.

Clases externas que utilize
ArraysList. Consiste en un arreglo dinámico que crece automáticamente cuando agregas elementos.  La use porque necesitaba una lista a la que le puedas ir agregando elementos sin saber de antemano cuántos van a ser y necesitaba acceder a los indices.



