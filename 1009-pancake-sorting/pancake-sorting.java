class Solution {
    public List<Integer> pancakeSort(int[] arr) {
        ArrayList<Integer> a = new ArrayList<>();
        int max = arr[0];
        int ind = 0;
        int t = arr.length;
        while(t>1){
            max = 0;
            ind = 0;
            for(int i = 0;i<t;i++){
                if(arr[i]>max){
                    max = arr[i];
                    ind = i;
                }
            }
            if(ind==t-1){
                t--;
                continue;
            }
            a.add(ind+1);
            a.add(t);
            arr = f(arr,ind);
            arr = f(arr,t-1);
            t--;
        }
        return a;
    }
    public int[] f(int arr[],int k){
        int a[] = new int[arr.length];
        for(int i = 0;i<arr.length;i++){
            if(k>=0){
                a[i] = arr[k];
                k--;
            }
            else 
                a[i] = arr[i];
        }
        return a;
    }
}