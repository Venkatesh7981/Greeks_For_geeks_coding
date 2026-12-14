class Solution {
    public void quickSort(int[] arr, int low, int high) {
        // code here
        if(low<high){
            int x=partition(arr,low,high);
            quickSort(arr,low,x-1);
            quickSort(arr,x+1,high);
        }
        
    }

    private int partition(int[] arr, int l, int r) {
        // code here
        int i=l-1;
        int j=l;
        while(j<=r){
        if(arr[j]<arr[r]){
            i++;
           int temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
        }
        j++;
    }
    i++;
    j--;
          int temp=arr[i];
           arr[i]=arr[j];
           arr[j]=temp;
              return i;
    }
}