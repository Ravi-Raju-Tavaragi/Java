package Visualization_Problems;

public class Sort
{
    public static void bubbleSort(int[] arr) 
    {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) 
        {
        for (int j = 0; j < n - i - 1; j++) 
        {
            if(arr[j] > arr[j + 1]) 
            {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        }
        }
    }

    public static int binarySearch(int[] arr, int key) 
    {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) 
        {
            int mid = low + (high - low) / 2;

            if(arr[mid] == key) 
            {
                return mid;
            } 
            else if(arr[mid] < key) 
            {
                low = mid + 1;
            } else 
            {
                high = mid - 1;
            }
        }
        return -1;
    }

   
    static boolean isPalindrome(char[] str)
    {
    int left = 0;
    int right = str.length - 1;

    while(left < right)
    {
        if(str[left] != str[right])
        {
            return false;
        }

        left++;
        right--;
    }

    return true;
}

static void printSLL(Node head)
    {
        if(head == null)
        {
            System.out.println("List emty");
            return ;
        }    
        System.out.print("head -->");

        while(head != null)
        {
            System.out.print(head.data + "-->");
            head = head.next;
        }

        System.out.print("null");
    }


    public static Node insertAtStart(int value, Node currenthead)
    {
      Node newNode = new Node();
      newNode.data = value;
      newNode.next = currenthead;
    
       return newNode;
    }


    //return nth node
    static Node getNode(Node head, int n)
    {
        if(head == null || n <= 0)
            return null;

        int count = 1;
        while(count <= n)
        {
            count = count + 1;
            if(head == null)
                return null;
            else
                head = head.next;
        }
        return head;
    }
    
}
