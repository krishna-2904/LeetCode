class Solution {
    public boolean canFinish(int numCourses, int[][] p) {
        int v[] = new int[numCourses];
        ArrayList<HashSet<Integer>> arr = new ArrayList<>();
        for(int i = 0;i<v.length;i++){
            arr.add(new HashSet<>());
        }
        for(int i = 0;i<p.length;i++){
            arr.get(p[i][0]).add(p[i][1]);
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<v.length;i++){
            if(arr.get(i).size()==0){
                v[i] = 1;
                q.offer(i);
            }
        }
        while(!q.isEmpty()){
            int t = q.poll();
            for(int i = 0;i<arr.size();i++){
                if(arr.get(i).contains(t)){
                    arr.get(i).remove(t);
                    if(arr.get(i).size()==0){
                        q.offer(i);
                        v[i] = 1;
                    }
                }
            }
        }
        for(int i = 0;i<v.length;i++)
            if(v[i]==0)
                return false;
        return true;
    }
}