class Solution {
    public int[] replaceElements(int[] arr) {
        //int max = -1;
        for(int i = 0; i < arr.length; i++){
            int j = i + 1;
           // int max = arr[i]; // bug
            int max = -1;
            while(j < arr.length){
                if(arr[j] > max){
                    max = arr[j]; 
                }
                j++;
            }
            arr[i] = max;
            if( i == arr.length -1){
                arr[i] = -1;
            }
        }
        return arr;
    }
}