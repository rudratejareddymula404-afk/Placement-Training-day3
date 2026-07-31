import java.util.Scanner;
class Exe_6_day3  {
    public static void main(String args[]) {
        Scanner sc=new Scanner(System.in);
        int a,b,c,d,e;
        System.out.println("Enter a :");
        a = sc.nextInt();
        System.out.println("Enter b :");
        b = sc.nextInt();
        System.out.println("Enter c :");
        c = sc.nextInt();
        System.out.println("Enter d:");
        d = sc.nextInt();
        System.out.println("Enter e :");
        e = sc.nextInt();
        a+=b-=c*=d/=e%=5;
        System.out.println(a + "\n" +b+"\n" +c+"\n"+d + "\n" + e);
    }
}

