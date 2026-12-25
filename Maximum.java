import java.util.Scanner;
class Maximum{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr= new int[5];
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        for(int i=1;i<5;i++){
           if(max<=arr[i]){
               max=arr[i];
           }
           else{
               max=max;
           }
        }
        System.out.println(max);
    }
}
