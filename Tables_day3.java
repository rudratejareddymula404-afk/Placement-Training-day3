import java.util.Scanner;
class Tables_day3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int no=sc.nextInt();
         System.out.print("Enter the table of: ");
         int t=sc.nextInt();
        for(int i=1;i<=no;i++)
        {
            System.out.println(i+"*"+t+"="+(i*t));
        }
    }
}