class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int a=0,b=0,sum=0,n=grid.length;

        HashSet<Integer> s=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
               sum+=grid[i][j];
               if(s.contains(grid[i][j])){
                a=grid[i][j];
               }else{
                s.add(grid[i][j]);
               }

            }
        }

        int expectedout=((n*n)*((n*n)+1))/2;

        b=expectedout+a-sum;

        return new int[]{a,b};
    }
}