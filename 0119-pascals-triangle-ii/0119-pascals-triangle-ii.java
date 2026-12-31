class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        long anss=1;
        for(int i = 1 ; i <=rowIndex;i++)
        {
            anss=anss*(rowIndex+1-i);
            anss=anss/i;
            ans.add((int)anss);
        }
        return ans;
    }
}