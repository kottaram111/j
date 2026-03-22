import java.util.Scanner;

public class InsertionSortSteps {
    
    static void printArr(int arr[], int n){
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
            if(i!=n-1) System.out.print(" ");
        } 
        System.out.print("\n");
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        int key = arr[n-1];
        int j=n-2;
        while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                printArr(arr, n);
                j-=1;
        }
        arr[j+1]=key;
        printArr(arr, n);
        
    }
}
