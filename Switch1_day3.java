import java.util.Scanner;
class Switch1_day3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a char:");
        char c=sc.next().charAt(0);
        switch (c) {
            case 'a','e','i','o','u','A','E','I','O','U':
                System.out.println("Vowel");
                break;
                default:
                    System.out.println("Consonant");
        }
    }
}
