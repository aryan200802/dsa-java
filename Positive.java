import java.util.Scanner;

public class Positive {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int a=sc.nextInt();
        // if(a>0) {
        //     System.out.println("positive");
        // }
        // else if(a<0){
        //     System.out.println("negative");
        // }
        // else{
        //     System.out.println("zero");
        // }
        // if(a>=18){
        //     System.out.println("available to vote");
        // }
        // else{
        //     System.out.println("not eligible");
        // }

        System.out.print("Enter first number : ");
        int a=sc.nextInt();
        System.out.print("Enter second number: ");
        int b=sc.nextInt();
        if(a>b){
            System.out.println(a+ "is greater than " + b);
        }
        else{
            System.out.println(b+ " is greater than "+ a);
        }


    }
}
