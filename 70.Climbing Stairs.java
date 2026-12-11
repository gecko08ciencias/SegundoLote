// 70. clmibing stairs
class Solution {
    public int climbStairs(int n) {
        
        int pasos = 0;
        int anterior = 1;
        int actual = 2;

        if(n==1){ 
        return 1;
        }else if(n==2){
            
            return 2;
        }
    
        for(int i = 3; i <= n;i++ ){
          pasos = actual + anterior;
          
          anterior = actual;
          actual = pasos;
          

         
        }
        return pasos;
        
    }
}
