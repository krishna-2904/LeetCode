class Solution {
    public int[][] insert(int[][] in, int[] n) {
        if(in.length==0){
            int arr[][] = new int[1][2];
            arr[0][0] = n[0];
            arr[0][1] = n[1];
            return arr;
        }
        int i = 0;
        ArrayList<int[]> arr = new ArrayList<>();
        // System.out.println("!");
        while(i<in.length){
            if(in[i][0]>n[1]){//curr starting after new ending
                arr.add(new int[]{n[0],n[1]});
                break;
            }
            else if(in[i][1]<n[0]){// current ending before new starting
                arr.add(new int[]{in[i][0],in[i][1]});
                i++;
            }
            else if(in[i][0]>=n[0] && in[i][1]<=n[1]){//curr starting and ending in between new
                arr.add(new int[]{n[0],n[1]});
                i++;
                break;
            }
            else if(in[i][1]<=n[1]){// current ending before new ending
                arr.add(new int[]{in[i][0],n[1]});
                i++;
                break;
            }
            else if(in[i][0]>=n[0]){// current start after new start
                arr.add(new int[]{n[0],in[i][1]});
                i++;
                break;
            }
            else if(in[i][0]<=n[0]&&in[i][1]>=n[1]){
                arr.add(new int[]{in[i][0],in[i][1]});
                i++;
                break;
            }
        }
        // System.out.println("shreya");
        if(i==in.length){
            arr.add(new int[]{n[0],n[1]});
        }
        while(i<in.length)
            arr.add(new int[]{in[i][0],in[i++][1]});

        ArrayList<int[]> a = new ArrayList<>();
        a.add(new int[]{arr.get(0)[0],arr.get(0)[1]});
        for( i = 1;i<arr.size();i++){
            if(a.get(a.size()-1)[1]>=arr.get(i)[0]){
                int temp[] = a.remove(a.size()-1);
                a.add(new int[]{temp[0],Math.max(temp[1],arr.get(i)[1])});
            }
            else{
                a.add(new int[]{arr.get(i)[0],arr.get(i)[1]});
            }
        }
        // System.out.println("g");
        int r[][] = new int[a.size()][2];
        for(i = 0;i<a.size();i++){
            r[i][0] = a.get(i)[0];
            r[i][1] = a.get(i)[1];
        }
        // System.out.println("sd");
        return r;
    }
}