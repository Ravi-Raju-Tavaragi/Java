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
    
    

    // Insert At Middle
    public Node insertAtMiddle(Node head, int data, int position)
    {
        // Edge Case 1 : Position cannot be less than 1
        if(position < 1)
        {
            System.out.println("Invalid Position");
            return head;
        }

        // Create New Node
        Node newNode = new Node();
        newNode.data = data;

        // Edge Case 2 : Empty List
        if(head == null)
        {
            if(position == 1)
            {
                return newNode;
            }

            System.out.println("Invalid Position");
            return head;
        }

        // Edge Case 3 : Insert at Beginning
        if(position == 1)
        {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        int count = 1;

        // Traverse to (position - 1)th node
        while(count < position - 1 && temp != null)
        {
            temp = temp.next;
            count++;
        }

        // Edge Case 4 : Position is greater than (Length + 1)
        if(temp == null)
        {
            System.out.println("Invalid Position");
            return head;
        }

        // Connect New Node
        newNode.next = temp.next;
        temp.next = newNode;

        // Return Original Head
        return head;
    }

    //============Deletion====================

    // Delete At Start
    public Node deleteAtStart(Node head)
    {
        // Edge Case 1 : Linked List is Empty
        if(head == null)
        {
            System.out.println("Linked List is Empty");
            return head;
        }

        // Store current head temporarily
        Node deletedNode = head;

        // Move head to next node
        head = head.next;

        // Disconnect deleted node
        deletedNode.next = null;

        return head;
    }

    // Delete At End
    public Node deleteAtEnd(Node head)
    {
        // Edge Case 1 : Linked List is Empty
        if(head == null)
        {
            System.out.println("Linked List is Empty");
            return head;
        }

        // Edge Case 2 : Only One Node
        if(head.next == null)
        {
            return null;
        }

        Node movingNode = head;

        // Move to second-last node
        while(movingNode.next.next != null)
        {
            movingNode = movingNode.next;
        }

        // Disconnect last node
        movingNode.next = null;

        return head;
    }

    // Delete At Middle
    public Node deleteAtMiddle(Node head, int position)
    {
        // Edge Case 1 : Position cannot be less than 1
        if(position < 1)
        {
            System.out.println("Invalid Position");
            return head;
        }

        // Edge Case 2 : Linked List is Empty
        if(head == null)
        {
            System.out.println("Linked List is Empty");
            return head;
        }

        // Edge Case 3 : Delete First Node
        if(position == 1)
        {
            Node deletedNode = head;

            head = head.next;

            deletedNode.next = null;

            return head;
        }

        Node movingNode = head;
        int count = 1;

        // Move to (position - 1)th node
        while(count < position - 1 && movingNode != null)
        {
            movingNode = movingNode.next;
            count++;
        }

        // Edge Case 4 : Position is greater than list length
        if(movingNode == null || movingNode.next == null)
        {
            System.out.println("Invalid Position");
            return head;
        }

        // Store node to be deleted
        Node deletedNode = movingNode.next;

        // Skip deleted node
        movingNode.next = deletedNode.next;

        // Disconnect deleted node
        deletedNode.next = null;

        return head;
    }
}
