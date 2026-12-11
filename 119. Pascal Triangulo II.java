//119. Pascal Triangulo II
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> anterior = new ArrayList<>();
        anterior.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            List<Integer> fila = new ArrayList<>();
            fila.add(1);                                   

            for (int j = 1; j < i; j++) {                  
                fila.add(anterior.get(j - 1) + anterior.get(j));
            }

            fila.add(1);                                   
            anterior = fila;                               
        }
        return anterior;
    }
}
