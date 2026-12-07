class Solution {
    public List<List<Integer>> combinationSum2(int[] c, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        Arrays.sort(c);
        solve(0,c,target,temp,ans);
        return ans;
    }
    public void solve(int index,int[] c,int target,List<Integer> temp,List<List<Integer>> ans)
    {
        if(target==0)
        {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=index;i<c.length;i++)
        {
            if(i>index && c[i]==c[i-1])
            {
                continue;
            }
            if(c[i]<=target)
            {
                temp.add(c[i]);
                solve(i+1,c,target-c[i],temp,ans);
                temp.remove(temp.size()-1);
            }
        }
    }
}