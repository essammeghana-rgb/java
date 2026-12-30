import java.util.Scanner;
class Target_sum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr= new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        int tar=sc.nextInt();
        for(int i=0;i<size-1;i++){
            for(int j=1;j<size;j++){
           if(tar==arr[i]+arr[j]){
               System.out.println(arr[i]+"+"+arr[j]+"="+tar);
           }
           }
        }
    }
}
