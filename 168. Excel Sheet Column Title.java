//168. Excel Sheet Column Title
class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder resultado = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--;
            resultado.append((char) ('A' + columnNumber % 26));
            columnNumber /= 26;
        }

        return resultado.reverse().toString();
    }
}
