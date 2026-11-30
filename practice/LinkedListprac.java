
public class LinkedListprac{
    class Node{
        String data;
        Node next;
    

     Node(String data){
        this.data=data;
        this.next=null;

    }
}

   Node head;

    public void addFirst(String data){
     Node newNode=new Node(data);
     if(head==null){
        head=newNode;
        return;
     }
     newNode.next=head;
     head=newNode;

    }

    public void addLast(String data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            return;
        }

        Node currNode=head;
        while(currNode.next!=null){
            currNode=currNode.next;
        }
        currNode.next=newNode;
    }

    public void printNode(){
       
        if(head==null){
            System.out.println("The Node is Empty..");
            return;
        }

        Node currNode=head;
        while(currNode!=null){
            System.out.print(currNode.data+" ");
            currNode=currNode.next;

        }
    }

    public static void main(String args[]){
        LinkedListprac list=new LinkedListprac();
        list.addFirst("My");
        list.addLast("Name");
        list.addLast("is");
        list.addLast("Ayush");
        list.printNode();
    }

}