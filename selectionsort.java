

public class selectionsort{
    static void selectionsort(int[] arr){
        int n=arr.length;
        for (int i = 0; i < n-1; i++) {
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
            
        }
    }
    public static void main(String[] args) {
        int[] arr={45,23,45,63,11,2,6,4,78,100,98,10000,55,63};
        selectionsort(arr);
        for(int num:arr){
            System.out.println(num);

        }
    }
}