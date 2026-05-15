
import java.util.Scanner;

public class selectionsort {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int temp=0;
        sc.nextLine();
        String s=sc.nextLine();
        String[] sr=s.split(",");

        int[] arr=new int[size];
        for (int i = 0; i < size; i++){
            arr[i]=Integer.parseInt(sr[i]);
        }
        for (int i = 0; i < size; i++) {
            int minIndex=0;
            for (int j = i; j < size-1; j++) {
                
                if(arr[j]>arr[j+1]){
                    minIndex=i+1;
                }
            }
            temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;
            
        }
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }
    
}
