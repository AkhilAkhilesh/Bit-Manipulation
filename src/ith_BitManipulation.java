import java.lang.classfile.attribute.SyntheticAttribute;
import java.util.Scanner;

public class ith_BitManipulation extends Conversion{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number : ");
        System.out.println("Enter no.of Shifts : ");
        long n = s.nextInt();
        int i = s.nextInt();
        System.out.println("Before Manipulating on bit for number : "+n+" bits = " + numtobits(n));
        n = clearbit(n, i);
        System.out.println("After Manipulating on bit for number : "+n+" bits = " + numtobits(n));
    }

    //this method set the ith bit of a number to 0
    /*ex : let num=12 and i=3
            12=1 1 0 0  the 3rd bit should be set to 0 */
    public static long clearbit(long num,int i)
    {
        return num & (~(1 << i));
    }

    //this method set the ith bit of a number to 1
    /*ex : let num=12 and i=3
            12=1 1 0 0  the 3rd bit should be set to 1 */
    public static long setbit(long num,int i)
    {
        return (num | (1 << i));
    }

    //this method set the ith bit of a number to its complement
    /*ex : let num=12 and i=3
            12 = 1 1 0 0  the 3rd bit should be set to 0 if it was 1 ans should be 1 if it was 0 */
    public static long togglebit(long num,int i)
    {
        return num ^ (1 << i);
    }

    //this method checks the bit
    /*ex : let num=12 and i=3
            12=1 1 0 0  if the 3rd bit is 1 return true else return false  */
    public static boolean isbitis1(long num,int i)
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Type yes to check using leftshift : ");
        String k = s.nextLine();
        if (k.toLowerCase().equals("yes")) return checkbyLeftShift(num, i);
        else return checkbyRightShift(num, i);
    }

    //called by isbitis1 ()
    private static boolean checkbyLeftShift(long num,int i)
    {
        if ((num & (1 << i)) != 0) return true;
        return false;
    }

    //called by isbitis1 ()
    private static boolean checkbyRightShift(long num,int i)
    {
        if ((1 & num >> i) != 0) return true;
        return false;
    }

    //this method remove last set bit (last bit having 1)
    /*ex : let num=12 and i=3
            12=1 1 0 0  last set bit at 3rd position so, it has to be set to 0 */
    public static long clearLastSetbit(long num)
    {
        //for all num-1 the bits towards the right will be 1
        //for 12 = 1 1 0 0 and num-1= 11 = 1 0 1 1 so 12 & 11 will set the last bit set to 0;
        return num & num - 1;
    }

    //this method checks whether the num is direct power of 2
   // ex : 12= 2^3 + 2^2 so false and 16=2^4 hence true
    public static boolean isPowerof2(long num)
    {
        return ((num & (num - 1))==0);
    }
}
