
import java.util.*;

public class bubblesort{
    public static void main(String[] args) {
        int temp=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size=sc.nextInt();
        sc.nextLine(); 
        String s=sc.nextLine();
        String[] a=s.split(",");

        int[] arr=new int[size];

        for(int i=0;i<size;i++){
            arr[i]=Integer.parseInt(a[i]);
        }
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        for(int i=0;i<size;i++){
            for(int j=0;j<size-1-i;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
           
        }
        System.out.println();
        for(int i=0;i<size;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
}
