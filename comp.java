class Main{
    public static void main(String[] args){
        train asraexpress=new train();
        asraexpress.addcomp(20);
        asraexpress.addcomp(30);
        asraexpress.addcomp(40);
        asraexpress.addcomp(50);
        asraexpress.printdata();
        asraexpress.deleteend();
        asraexpress.printdata();
        asraexpress.deletebegin();
        asraexpress.printdata();
    }
}
class comp{
    int pass;
    comp link;
    comp(int data){
        this.pass=data;
        this.link=null;
    }
}
class train{
    comp head=null;
    void addcomp(int data){
        comp s1=new comp(data);
        if(head==null){
            head=s1;
        }
        else{
            comp nenu=head;
            while(nenu.link!=null){
                nenu=nenu.link;
            }
            nenu.link=s1;
        }
    }
    void printdata(){
        if(head==null){
            System.out.println("data em ledhu");
        }else{
            comp tc=head;
            while(tc!=null){
                System.out.print(tc.pass+"->");
                tc=tc.link;
            }
            System.out.println("End");
            
        }
    }
            void addbegin(int data){
                comp s1=new comp(data);
                if(head==null){
                    head=s1;
                }
                else{
                    s1.link=head;
                    head=s1;
                }
            }
            void deleteend(){
                if(head==null){
                    System.out.println("empty");
                }
                else if(head.link==null){
                    head=null;
                }
                else{
                    comp tc=head;
                    while(tc.link.link!=null){
                        tc=tc.link;
                    }
                }
            }
                void deletebegin(){
                    if(head==null){
                        System.out.println("can't delete");
                    }
                    else if(head.link==null){
                        head=null;
                    }
                    else{
                         comp tc=head.link;
                        head.link=null;
                        head=tc;
                    }
                }
            }
    
