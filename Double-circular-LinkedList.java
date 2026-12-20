class Node{
    int data;
    Node link;
    Node prev;
    Node(int val){
        this.data=val;
        this.link=null;
        this.prev=null;
    }
}
class DCLL{
    Node head=null;
    void addend(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.link=n1;
            n1.prev=n1;
        }
        else{
            Node tc=head;
            while(tc.link!=head){
                tc=tc.link;
            }
            tc.link=n1;
            n1.link=head;
            n1.prev=tc;
            head.prev=n1;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("No nodes");
        }
        else{
            Node tc=head;
            while(tc.link!=head){
                System.out.print(tc.data+"<->");
                tc=tc.link;
            }
            System.out.println(tc.data+"->connected to head");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
            n1.link=n1;
            n1.prev=n1;
        }
        else{
            Node tc=head;
            while(tc.link!=head){
                tc=tc.link;
            }
            tc.link=n1;
            n1.link=head;
            n1.prev=tc;
            head=n1;
        }
    }
}  
class Main{
    public static void main(String[] args){
        DCLL s=new DCLL();
        s.addend(10);
        s.addend(20);
        s.addend(30);
        s.printdata();
        s.addbegin(40);
        s.addbegin(50);
        s.printdata();
        
    }
}
