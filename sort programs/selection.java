class selection{
    public static void main (String[] args){    
        int arr[] = {5, 2, 8, 7, 1};
        int n = arr.length;
        int minIndex = -1;

        for(int num : arr){
            System.out.print(num);
        }

        for(int i = 0; i < n-1; i++){
            minIndex = i;

            for(int j = i+1; j < n; j++){
                if(arr[minIndex] > arr[j]){
                    minIndex = j ;
                }
            }

            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.println();

        for(int num : arr){
            System.out.print(num);
        }

    }
}