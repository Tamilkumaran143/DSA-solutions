class Solution {
     List<List<Integer>>list=new ArrayList<>();
     public void fun(int[]nums,int x,int n)
     {
        int st=nums[x];
        int l=x+1;
        int r=n-1;

        while(l<r)
        {
            int sum=st+nums[l]+nums[r];
            if(sum>0)  
            {
                r--;
            }   
            else if(sum<0)
            {
                l++;
            }   
            else
            {
                list.add(Arrays.asList(st,nums[l],nums[r]));
                l++;
                r--;
                while(l<r&&nums[l]==nums[l-1]) l++;
                while(l<r&&nums[r]==nums[r+1]) r--;

            }
        }
     }
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            if(i==0||nums[i]!=nums[i-1])
            {
                fun(nums,i,n);
            }
        }
        return list;
    }
}