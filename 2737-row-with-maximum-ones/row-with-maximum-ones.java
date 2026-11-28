class Solution {
    public int[] rowAndMaximumOnes(int[][] arr) {
        int maxcount=0;
        int maxRow=0;
         for (int i = 0; i < arr.length; i++) {
            int count=0;
            for (int j = 0; j < arr[0].length ; j++) {
                if(arr[i][j]==1) count++;

            }
             if (count > maxcount) {
                maxcount = count;
                maxRow = i;
            }

        }
        int []ans= new int[2];
        ans[0]=maxRow;
        ans[1]=maxcount;
        return ans;
        
    }
}