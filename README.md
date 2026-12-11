# SegundoLote
Segundo Lote de ejercicios

70. climbing stairs
El código usa dos if para los casos base n == 1 y n == 2, y para los mayores usa un for desde 3 hasta n donde calcula pasos = actual + anterior y  anterior pasa a valer actual y actual se actualiza y vale lo mismo que pasos para la siguiente vuelta, y asi se van costruyendo hasta al final  que regresa pasos.
Para este vi como se comportaban los pasos mientras mas grande se hacia n y vi un patron similar al de fibonacci.

83.Remove duplicates
El código usa una referencia actual y un while que recorre mientras actual y actual.next no sean null y con un if compara el valor actual con el siguiente, si son distintos avanza actual, y si son iguales salta el repetido con actual.next = actual.next.next para eliminar al repetido, y al final regresa head.

88. Merge Sorted Array
El código usa tres índices desde el final (i, j, k) y un while que se repite mientras j >= 0; con un if compara nums1[i] con nums2[j] y copia el mayor en nums1[k], retrocediendo el índice correspondiente, y k retorcede.


