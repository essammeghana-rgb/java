import java.util.Scanner;
class prefixsum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size =sc.nextInt();
        int [] arr =new int[size];
        int [] pre = new int[size];
        int sum =0;
        for(int i =0;i<size;i++)
        {
            arr[i] =sc.nextInt();
            sum =sum +arr[i];
       pre[i] = sum;
        }
        int st =sc.nextInt();
        int end =sc.nextInt();
        System.out.println(pre[end]-pre[st-1]);
    } 
}
