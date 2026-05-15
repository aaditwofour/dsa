
import java.util.Scanner;

public class insertionsort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        sc.nextLine();
        String s=sc.nextLine();
        String[] sr=s.split(",");
        int[] arr=new int[size];
        for (int i = 0; i < size; i++) {
            arr[i]=Integer.parseInt(sr[i]);
        }

        for(int i=1;i<size;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        } 
        for (int nums : arr) {
            System.out.print(nums+" ");
        }
    }
}
