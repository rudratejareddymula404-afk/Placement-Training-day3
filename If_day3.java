import java.util.Scanner;
class If
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a value: ");
        int a=sc.nextInt();
        System.out.print("Enter b value: ");
        int b=sc.nextInt();
        System.out.print("Enter c value: ");
        int c=sc.nextInt();
        System.out.print("Enter d value: ");
        int d= sc.nextInt();
        if((a>b) && (c==++d))
        {
            System.out.println("a++: "+a++);
            System.out.println("--b: "+--b);
            System.out.println("++c: "+(++c));
            System.out.println("d--:"+(d--));

        }
        else
        {
            System.out.println("a++: "+a++);
            System.out.println("b: "+b);
            System.out.println("++c: "+(++c));
            System.out.println("d:"+d);
        }
    }
}
