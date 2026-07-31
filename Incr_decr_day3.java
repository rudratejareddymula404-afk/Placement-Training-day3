import java.util.Scanner;
class Incr_decr_day3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a=sc.nextInt();
        for(int i=1,j=a;i<=a&&j>=1;i++,j--)
        {
            System.out.println(i+"-"+j);
        }
    }
}
