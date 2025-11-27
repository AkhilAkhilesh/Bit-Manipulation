import java.util.Scanner;

public class Conversion {
    public static void main(String[] args) {
        System.out.println("Enter a number : ");
        Scanner s=new Scanner(System.in);

        long num=s.nextInt();
        String str=numtobits(num);
        System.out.println(str);
        long number=bitstonum(str,str.length()-1);
        System.out.println(number);
    }

    public static String numtobits(long num)
    {
        if(num==1) return "1";
        String str=""+num%2;
        return numtobits(num/2)+str;
    }

    public static long bitstonum(String str,int power)
    {
        if (str.length() == 0) return 0;
        long bitnum = 0;
        if (str.charAt(0) == '1') {
            bitnum = (long) Math.pow(2, power);
        }
        long n = bitstonum(str.substring(1), power - 1);
        return bitnum + n;
    }

}