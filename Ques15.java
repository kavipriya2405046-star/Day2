import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter x,y and z:");
        int x =sc.nextInt();
        int y =sc.nextInt();
        int z =sc.nextInt();
        int sum=x+y+z;
        System.out.println(sum/3);
    }
}