public class recursividad{
    public static void main(String[] args){
        
        int [] numeros = {5, 10, 25, 11, 15};
        for (int num : numeros ){
        long resultado = factorial(num);
        System.out.println(num + "! = " + resultado);

        }

    }

    public static long factorial(int n) {
        if (n== 0 || n==1){
            return 1;
        }else{

            return n*factorial(n-1);
        }

        
    }
}
   