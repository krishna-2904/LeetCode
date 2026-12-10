class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        List<List<Integer>> l = new ArrayList<>();
        int n = grid.length;
        int m = grid[0].length;
        for(int i = 0;i<n;i++)
            l.add(new ArrayList<>());
        int t = n*m;
        k = k%t;
        if(k==0){
            for(int i = 0;i<n;i++){
                for(int j = 0;j<m;j++){
                    l.get(i).add(grid[i][j]);
                }
            }
            return l;
        }
        t -= k;
        int i = t/m;
        int j = t%m;
        int a = 0;
        int b = 0;
        while(true){
            l.get(a).add(grid[i][j]);
            b++;
            if(b==m){
                b=0;
                a++;
            }
            j++;
            if(j==m){
                j=0;
                i++;
            }
            if(i==n)
                break;
        }
        i = 0;
        j = 0;
        System.out.println(l);
        while(true){
            l.get(a).add(grid[i][j]);
            b++;
            if(b==m){
                b=0;
                a++;
            }
            j++;
            if(j==m){
                j=0;
                i++;
            }
            if(a==n)
                break;
        }
        return l;
    }
}