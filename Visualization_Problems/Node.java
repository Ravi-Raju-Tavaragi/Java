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

    
}
