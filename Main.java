import java.util.Scanner;
class HelloWorld {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number");
        int n = sc.nextInt();
        if (n>=91 && n <=100){
            System.out.print("A");
        }
        else if (n>=81){
            System.out.print("B");
        }
        else if (n>=71){
            System.out.print("C");
        }
        else if (n>=61){
            System.out.print("D");
        }
        else if (n <= 60){
            System.out.print("not up to the marks");
        }
    }
}
