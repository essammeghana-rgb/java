class scll{
    public static void main(String[]args){
        SCLL s =new SCLL();
    s.addend(10);
        s.addend(20);
        s.addbegin(30);
         s.addend(40);
         s.addbegin(50);
        s.printdata();
    }
}
class node{
     int data;
     node link;
     node(int val){
         this.data =val;
         this.link =null;
     }
 }
class SCLL{
    node head =null;
    void addend(int val){
        node n1 =new node(val);
        if(head ==null){
            head = n1;
            n1.link =head;
        }
        else{
            node tc =head;
            while(tc.link!=head){
                tc  =tc.link;
            }
            tc.link =n1;
            n1.link =head;
        }
    }
    void printdata(){
        if(head ==null){
            System.out.println("data empty");
        }
        else{
            node tc =head;
            while(tc.link!=head){
                System.out.print(tc.data + "->");
                tc =tc.link;
            }
            System.out.println(tc.data + "-> connected to head");
                }
        }
     void addbegin(int val){
                node n1 =new node(val);
                if(head == null){
                    head =n1;
                    n1.link =head;
                }
         else{
             node tc =head;
             while(tc.link!= head){
                 tc = tc.link;
             }
             tc.link =n1;
             n1.link =head;
             head =n1;
         }
     }    
}
