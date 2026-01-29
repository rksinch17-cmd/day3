import java.util.Scanner; // Fixed capitalization

class Code6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number:");
        int num = sc.nextInt(); // You correctly stored the input here...
        
        if (num % 2 == 0) {    // ...so use 'num' here, not 'sc'!
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}