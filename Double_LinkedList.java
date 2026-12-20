class Node{
    int data;
    Node link;
    Node prev;
    Node(int val){
        this.data=val;
        this.link=null;
        this.prev=null;
    }
}  class train{
    Node head=null;
    void addend(int val){
       Node n1= new Node(val);
        if(head==null){
            head=n1;
        }
        else{
         Node tc=head;
            while(tc.link!=null){
                tc=tc.link;
            }
            tc.link=n1;
            n1.prev=tc;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("Data not found");
        }
        else{
          Node tc=head;
            while(tc!=null){
                System.out.print(tc.data+"->");
                tc=tc.link;
            }
            System.out.println("End");
        }
    }
    void addbegin(int val){
        Node n1=new Node(val);
        if(head==null){
            head=n1;
        }
        else{
            n1.link=head;
            head.prev=n1;
            head=n1;
        }
    }
    void deleteend(){
        if(head==null){
            System.out.println("No nodes");
        }
        else if(head.link==null){
            head=null;
        }
        else{ 
            Node tc=head;
            while(tc.link.link!=null){
                tc=tc.link;
            }
            tc.link=null;
            tc.prev.link=null;
        }
    }
    void deletebegin(){
        if(head==null){
            System.out.println("No nodes");
        }
        else if(head.link==null){
            head=null;
        }
        else{
            head=head.link;
            head.prev.link=null;
            head.prev=null;
            
        }
    }
}
class Main{
    public static void main(String[] args){
        train asraexp=new train();
        asraexp.addend(10);
        asraexp.addend(20);
        asraexp.addend(30);
        asraexp.printdata();
        asraexp.addbegin(50);
        asraexp.printdata();
        asraexp.deleteend();
        asraexp.printdata();
        asraexp.deletebegin();
        asraexp.printdata();
    }
}
