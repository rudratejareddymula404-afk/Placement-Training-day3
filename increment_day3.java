import java.util.Scanner;
class Increment
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int i=sc.nextInt();
        int x= ++i + ++i + ++i;
        System.out.print("X: "+x);
    }
}
