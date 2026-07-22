import java.util.Scanner;

    public class GreaterThan10 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int num = sc.nextInt();

            if(num > 10) {
                System.out.println("Yes, The Number is Greater");
            } else {
                System.out.println("No, The Number is not Greater ");
            }
            sc.close();
        }
        
    
}
