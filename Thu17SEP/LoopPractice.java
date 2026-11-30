package Thu17SEP;

import Stack.MyStack;

public class LoopPractice 
{
    public static boolean isValidExpretion(String str, MyStack mystack)
    {
        if(str == null)
            return false;


        boolean isValidEXP = true;

        for(int i = 0; i < str.length(); i++)
        {
            char ch = str.charAt(i);
            if(ch == '(')
            {
                mystack.push(ch);
                continue;
            }

            else if(ch == ')')
            {
                if(mystack.peek() == -1)
                {
                    isValidEXP = false;
                    break;
                }
                mystack.pop();
            }
        }

        if(mystack.peek() != -1)
            isValidEXP = false;

        return isValidEXP;
    }

    public static void demoSubString()
    {
        String str1 = "java is programming language";

        System.out.println();
        System.out.println(str1.substring(8));
        System.out.println(str1.substring(5, 7));
    }


    public static void demoMatchOneDigit()
    {
        String a = "8";
        System.out.println(a.matches("\\d"));
        System.out.println("A".matches("\\d"));
    }

    //2) \w -- MATCHES ONE word
    public static void demoMatchOneWord()
    {
        String a = "8";
        System.out.println(a.matches("\\w"));
        System.out.println("A".matches("\\w"));
        System.out.println("@".matches("\\w"));
        System.out.println("_".matches("\\w"));
    }



    

    public static void main(String args)
    {
        for (int i = 1; i <= 10; i++) 
        {

            if (i % 2 == 0) 
            {
                continue;
            }

            System.out.print(i + " ");
        }
    }
    
}
