package sorting;

public class MergeSort {

    public void mergeSort(int[] arr, int low, int high){
        if(low >= high){
            return;
        }

        int mid = low + (high - low) / 2;

        mergeSort(arr,low,mid);
        mergeSort(arr,mid + 1, high);

        merge(arr,low,mid,high);

    }

    public void merge(int[] arr,int low, int mid, int high){
        int i = low;
        int j = mid;
        int k = mid + 1;
        int l = high;
        int[] temp = new int[l - i + 1];
        int m = 0;

        while(i <= j && k <= l){
            if(arr[i] <= arr[k]){
                temp[m] = arr[i];
                i++;
            }else{
                temp[m] = arr[k];
                k++;
            }
            m++;
        }

        while(i <= j){
            temp[m] = arr[i];
            m++;
            i++;
        }

        while(k <= l){
            temp[m] = arr[k];
            m++;
            k++;
        }

        for(int n = 0; n < temp.length; n++){
            arr[low + n] = temp[n];

        }

    }

    public void main(String[] args){
        int[] arr = {5,2,6,1,4,9,0};
        mergeSort(arr,0,arr.length - 1);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
