class Node{
    int data;
    Node next;

    Node(int x){
        data = x;
        next = null;
    }
};

class singlyLL{
    Node head;

    singlyLL(){
        head = null;
    }

    void insertAtBegin(int x){
        Node temp = new Node(x);

        temp.next = head;
        head = temp;
    }

    void traverse(){
        Node temp = head;
        // never use head for traversing the linked list
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    void insertAtEnd(int x){
        if(head==null){
            insertAtBegin(x);
            return;
        }

        Node temp = new Node(x);
        Node t1 = head;

        while(t1.next!=null){
            t1=t1.next;
        }
        t1.next = temp;
    }

    void insertAtPos(int x, int pos){
        if(pos==1){
            insertAtBegin(x);
            return;
        }
        if(pos<1){
            System.out.println("Invalid position to insert new node");
            return;
        }
        Node temp = new Node(x);
        Node t1 = head;

        for(int i=1; i<=pos-2; i++){
            if(t1==null){
                break;
            }
            t1=t1.next;
        }

        if(t1==null){
            System.out.println("Invalid position to insert");
            return;
        }
        temp.next = t1.next;
        t1.next = temp;
    }

    void deleteAtBegin(){
        if(head==null)
            return;
        head = head.next;
    }

    void deleteAtEnd(){
        Node temp = head;

        if(head==null)
            return;

        if(head.next==null){
            deleteAtBegin();
        }

        while(temp.next.next!=null){
            temp = temp.next;
        }
        temp.next = null;
    }

    void deleteAtPos(int pos){
        if(pos==1)
        {
            deleteAtBegin();
            return;
        }
        if(pos<1)
        {
            System.out.println("Invalid position for delete");
            return;
        }
        Node temp = head;

        for(int i=1; i<=pos-2; i++){
            if(temp.next==null){
                break;
            }
            temp = temp.next;
        }
        if(temp.next==null){
            System.out.println("Invalid position to delete");
            return;
        }

        temp.next = temp.next.next;
    }

}
public class SLL {
    public static void main(String[] args) {
        singlyLL l1 = new singlyLL();

        l1.insertAtBegin(10);
        l1.insertAtBegin(20);
        l1.insertAtBegin(30);
        l1.insertAtBegin(40);
        l1.insertAtBegin(50);
        l1.insertAtBegin(60);
        l1.insertAtBegin(70);

        l1.traverse();

        l1.insertAtEnd(100);
        l1.traverse();

        l1.insertAtPos(2000, 6);
        l1.traverse();

        l1.insertAtPos(543,1);
        l1.traverse();

        l1.insertAtPos(543,-1);
        l1.traverse();

        l1.insertAtPos(543,12);
        l1.traverse();

        l1.deleteAtBegin();
        l1.traverse();

        l1.deleteAtEnd();
        l1.traverse();

        l1.deleteAtPos(5);
        l1.traverse();

        l1.deleteAtPos(1);
        l1.traverse();

        l1.deleteAtPos(7);
        l1.traverse();
    }
}
