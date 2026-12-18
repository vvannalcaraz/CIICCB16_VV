import java.util.Scanner;

public class Task7 {

     public int add(int a, int b){
            return a + b;
        }
      public int subtract(int a, int b){
            return a - b;
        }
     public int multiply(int a, int b) {
            return a*b;
        }
      public   int divide(int a, int b) {
            return a/b; 
    }
    public static void main(String[] args) {
        Task7 task7 = new Task7();
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number:");
            int a = scanner.nextInt();
            System.out.print("Enter a number:" );
            int b = scanner.nextInt();
           

        System.out.println("Addition:"+ task7.add(a,b));
        System.out.println("Subtraction:" + task7.subtract(a,b));
        System.out.println("Multiplication:" +  task7.multiply(a,b));
        System.out.println("Division:"+ task7.divide(a,b));
       
        scanner.close();
    }
        
}
