class Solution {
    public int[][] findFarmland(int[][] land) {
        int t[][] = {{-1,0},{0,1},{1,0},{0,-1}};
        int v[][] = new int[land.length][land[0].length];
        Queue<int[]> q = new LinkedList<>();
        ArrayList<int[]> a = new ArrayList<>();
        int w = 0;
        for(int i = 0;i<land.length;i++){
            for(int j = 0;j<land[0].length;j++){
                if(v[i][j]==0 && land[i][j]==1){
                    v[i][j] = 1;
                    a.add(new int[]{i,j,i,j});
                    q.offer(new int[]{i,j});
                    f(q,v,land,t,a);
                    w++;
                }
            }
        }
        int arr[][] = new int[a.size()][4];
        for(int i = 0;i<a.size();i++){
            arr[i][0] = a.get(i)[0];
            arr[i][1] = a.get(i)[1];
            arr[i][2] = a.get(i)[2];
            arr[i][3] = a.get(i)[3];
        }
        return arr;
    }
    public void f(Queue<int[]> q,int v[][],int arr[][],int t[][],ArrayList<int[]> al){
        int a = q.peek()[0];
        int b = q.poll()[1];
        for(int k = 0;k<4;k++){
            int x = a + t[k][0];
            int y = b + t[k][1];
            if(x<0||y<0||x==v.length||y==v[0].length||v[x][y]==1||arr[x][y]==0)
                continue;
            q.offer(new int[]{x,y});
            v[x][y] = 1;
            int temp[] = al.remove(al.size()-1);
            temp[2] = x;
            temp[3] = y;
            al.add(new int[]{temp[0],temp[1],temp[2],temp[3]});
        }
        if(!q.isEmpty()){
            f(q,v,arr,t,al);
        }
    }
}