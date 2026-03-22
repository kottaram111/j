import java.util.*;
public class BubbleSortStats {
        public static void BubbleSort(int n,int arr[]){
                int count=0;
                for(int i=0;i<n;i++){
                        for(int j=0;j<n-i-1;j++){
                                if(arr[j]>arr[j+1]){
                                        int temp=arr[j];
                                        arr[j]=arr[j+1];
                                        arr[j+1]=temp;
                                        count++;
                                }
                                
                        }
                }
                System.out.println(count);
                System.out.println(arr[0]);
                System.out.println(arr[n-1]);             
        }

        public static void main(String args[]){
                Scanner sc=new Scanner(System.in);
                int n=sc.nextInt();
                int arr[]=new int[n];
                for(int i=0;i<n;i++){
                        arr[i]=sc.nextInt();
                }
                BubbleSort(n,arr);
                
    
        }
}
