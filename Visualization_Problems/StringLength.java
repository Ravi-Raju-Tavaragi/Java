package Visualization_Problems;

public class StringLength
{
    static int getLength(char[] str)
    {
    int count = 0;

    for(int i = 0; i < str.length; i++)
    {
        count++;
    }

    return count;

    }



    static char[] concatinationOfStrings(char[] str1, char[] str2)
    {
    char[] result = new char[str1.length + str2.length];

    for(int i = 0; i < str1.length; i++)
    {
        result[i] = str1[i];
    }

    for(int i = 0; i < str2.length; i++)
    {
        result[str1.length + i] = str2[i];
    }

    return result;
    }


    public static int fibonacci(int n)
{
    int[] dp = new int[n + 1];

    dp[0] = 0;

    if(n >= 1)
        dp[1] = 1;

    for(int i = 2; i <= n; i++)
    {
        dp[i] = dp[i - 1] + dp[i - 2];
    }

    return dp[n];
}


public static int climbingStairs(int n)
{
    if(n <= 2)
        return n;

    int[] dp = new int[n + 1];

    dp[1] = 1;
    dp[2] = 2;

    for(int i = 3; i <= n; i++)
    {
        dp[i] = dp[i - 1] + dp[i - 2];
    }

    return dp[n];
}


public static int coinChange(int[] coins, int amount)
{
    int[] dp = new int[amount + 1];

    for(int i = 1; i <= amount; i++)
        dp[i] = amount + 1;

    dp[0] = 0;

    for(int i = 1; i <= amount; i++)
    {
        for(int j = 0; j < coins.length; j++)
        {
            if(coins[j] <= i)
            {
                dp[i] = Math.min(
                    dp[i],
                    dp[i - coins[j]] + 1
                );
            }
        }
    }

    if(dp[amount] == amount + 1)
        return -1;

    return dp[amount];
}



public static int knapsack(int[] weights, int[] values, int capacity)
{
    int n = weights.length;

    int[][] dp = new int[n + 1][capacity + 1];

    for(int i = 1; i <= n; i++)
    {
        for(int j = 0; j <= capacity; j++)
        {
            if(weights[i - 1] <= j)
            {
                dp[i][j] = Math.max(
                    values[i - 1] + dp[i - 1][j - weights[i - 1]],
                    dp[i - 1][j]
                );
            }
            else
            {
                dp[i][j] = dp[i - 1][j];
            }
        }
    }

    return dp[n][capacity];
}



public static int longestCommonSubsequence(String s1, String s2)
{
    int n = s1.length();
    int m = s2.length();

    int[][] dp = new int[n + 1][m + 1];

    for(int i = 1; i <= n; i++)
    {
        for(int j = 1; j <= m; j++)
        {
            if(s1.charAt(i - 1) == s2.charAt(j - 1))
            {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            }
            else
            {
                dp[i][j] = Math.max(
                    dp[i - 1][j],
                    dp[i][j - 1]
                );
            }
        }
    }

    return dp[n][m];
}



public static int longestCommonSubsequece(String s1, String s2)
{
    int n = s1.length();
    int m = s2.length();

    int[][] dp = new int[n + 1][m + 1];

    for(int i = 1; i <= n; i++)
    {
        for(int j = 1; j <= m; j++)
        {
            if(s1.charAt(i - 1) == s2.charAt(j - 1))
            {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            }
            else
            {
                dp[i][j] = Math.max(
                    dp[i - 1][j],
                    dp[i][j - 1]
                );
            }
        }
    }

    return dp[n][m];
}




    public static void main(String[] args) 
    {
        char[] s1 = {'h', 'e', 'l', 'l', 'o'};
        char[] s2 = {'w', 'o', 'r', 'l', 'd'};




        System.out.println("Length of s1: " + getLength(s1));

        System.out.print("Concatenation: ");
        System.out.println(concatinationOfStrings(s1, s2));
    }
    
}
