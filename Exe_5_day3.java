import java.util.Scanner;
class Exe_5_day3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int x,y,z;
        System.out.println("Enter the value of x :");
        x = sc.nextInt();
        System.out.println("Enter the value of y :");
        y = sc.nextInt();
        System.out.println("Enter the value of z :");
        z = sc.nextInt();
        z/= y/z == 3 ? y/z: x*y;
        System.out.println(z);

    }
}

