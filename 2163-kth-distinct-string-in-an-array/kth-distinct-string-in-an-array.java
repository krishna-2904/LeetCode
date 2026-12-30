class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i = 0;i<arr.length;i++)
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        HashSet<String> set = new HashSet<>();
        for(String ch:map.keySet())
            if(map.get(ch)==1)
                set.add(ch);
        int a = 0;
        for(int i = 0;i<arr.length;i++){
            if(set.contains(arr[i]))
                a++;
            if(a==k)
                return arr[i];
        }
        return "";
    }
}