//118 Pascal triangulo
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> resultado = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            List<Integer> fila = new ArrayList<>();
            fila.add(1);                                  

            if (i > 0) {
                List<Integer> anterior = resultado.get(i - 1);

                for (int j = 1; j < i; j++) {             
                    fila.add(anterior.get(j - 1) + anterior.get(j));
                }

                fila.add(1);                              
            }

            resultado.add(fila);
        }

        return resultado;
    }
}
