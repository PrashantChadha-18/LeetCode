class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        Arrays.sort(nums);
        boolean[] visited=new boolean[nums.length];
        solve(nums,visited,temp,ans);
        return ans;
    }
    public void solve(int[] nums,boolean[] visited,List<Integer> temp,List<List<Integer>> ans)
    {
        if(temp.size()==nums.length)
        {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1])
            {
                continue;
            }
            if(!visited[i])
            {
                temp.add(nums[i]);
                visited[i]=true;
                solve(nums,visited,temp,ans);
                temp.remove(temp.size()-1);
                visited[i]=false;
            }
        }
    }
}