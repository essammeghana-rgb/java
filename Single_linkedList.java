class Node{
    int pass;
    comp link;
    comp(int data){
        this.pass=data;
        this.link=null;
    }
}  class train{
    Node head=null;
    void addNode(int data){
       Node n1= new Node(data);
        if(head==null){
            head=n1;
        }
        else{
         Node tc=head;
            while(tc.link!=null){
                tc=tc.link;
            }
            tc.link=n1;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("Data not found");
        }
        else{
          Node tc=head;
            while(tc!=null){
                System.out.print(tc.pass+"->");
                tc=tc.link;
            }
            System.out.println("End");
        }
    }
    void addbegin(int data){
        Node n1=new Node(data);
        if(head==null){
            head=n1;
        }
        else{
            n1.link=head;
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
            comp tc=head;
            while(tc.link.link!=null){
                tc=tc.link;
            }
            tc.link=null;
        }
    }
}
class Main{
    public static void main(String[] args){
        train asraexp=new train();
        asraexp.addNode(10);
        asraexp.addNode(20);
        asraexp.addNode(30);
        asraexp.printdata();
        asraexp.addbegin(50);
        asraexp.printdata();
        asraexp.deleteend();
    }
}
