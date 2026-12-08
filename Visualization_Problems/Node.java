package Visualization_Problems;

public class Node 
{
    int data; // Blueprint
    Node next;

    public Node() // Node created
    {
        data = 0;
        next = null;
    }

    // print data and address of head node
    public void printNode()
    {
        System.out.println("Data: " + data);
        System.out.println("Next: " + next);
        System.out.println("Node: " + this);
    }

    // print list created
    public void printList(Node head)
    {
        Node movingNode = head;

        while(movingNode != null)
        {
            System.out.print(movingNode.data + " --> ");
            movingNode = movingNode.next;
        }

        System.out.print("null");
        System.out.println();
    }

    // Insert At Start
    public Node insertAtStart(Node head, int data)
    {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;

        // Edge Case : Linked List is Empty
        if(head == null)
        {
            return newNode;
        }

        // General Case
        newNode.next = head;
        return newNode;
    }

    //Insert at end
    public Node insertAtEnd(Node head, int data)
    {
        Node endNode = new Node();
        endNode.data = data;
        endNode.next = null;

        if(head == null)
        {
            return endNode;
        }
        
        Node movingNode = head;

        while (movingNode.next != null) 
        {
            movingNode = movingNode.next;
        }

        movingNode.next = endNode;
        return head;


    }
    
    
}
