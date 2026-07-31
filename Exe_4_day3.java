import java.util.Scanner;
class Exe_4_day3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int I =6;
        switch(I) {
            default: I+=2;
            case 4: I=4;
            case 5: I++;
            break;
        }
        System.out.println(I);
    }
}
