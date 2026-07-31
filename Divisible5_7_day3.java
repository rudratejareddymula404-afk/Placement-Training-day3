import java.util.Scanner;
class Divisible5_7_day3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        if(a%5==0 && a%7==0)
        {
            System.out.println("The number is divisible by 5 and 7");
        }
        else
        {
            System.out.println("The number is not divisible by 5 and 7");
        }
    }
}
