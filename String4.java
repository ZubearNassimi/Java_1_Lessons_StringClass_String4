package Lessons.StringClass;

public class String4
{
    public static void main(String[]args)
    {
        String str1 = "Welcome to Java";
        String str2 = str1.substring(0,10) + "HTML";
        String str3 = str1.substring(1) + "HTML";
        System.out.println(str2);
        System.out.println(str3);

        System.out.println("hamburger".substring(4,8));
        System.out.println("smiles".substring(1,5));
    }
}
//W is index number 0
//returns endIndex -1

//with one argument, line 9 returns string without 'w'
//because it will start from index number 1