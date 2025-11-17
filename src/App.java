public class App {
    public static void main(String[] args) throws Exception {
        int suma= 0;
        System.out.print("Tirada de 3 dados ");
        for(int i = 1;i<=3;i++){
            int num = (int)(Math.random()*6+1);
            System.out.print(num+" "); 
            suma +=num;
        }
        System.out.println();
        System.out.printf("Suma de los numeros es %d",suma);
    }
}
