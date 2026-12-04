import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter x and y:");
        int x =sc.nextInt();
        int y =sc.nextInt();
        int temp=x;
        x=y;
        y=temp;
        System.out.println(x);
        System.out.println(y);
    }
}