class Solution {
    public List<List<Integer>> generate(int numRows) {
        int anss=1;
         List<List<Integer>> ans = new ArrayList<>();
         for(int i = 1;i<=numRows;i++)
         {
            List<Integer> list=new ArrayList<>();
            list.add(1);
            for(int j = 1;j<i;j++)
            {
                anss=anss*(i-j);
                anss=anss/j;
                list.add(anss);
            }
            ans.add(list);
         }
         return ans;
    }
}