class Solution {
    int c;
    public void fun(int[]nums,int x,int n,int tar)
    {
        int st=nums[x];
        int l=x+1;
        int r=n-1;
        
        
        while(l<r)
        {
            int sum=st+nums[l]+nums[r];
            if(Math.abs(tar-c)>Math.abs(tar-sum))
            {
                c=sum;
            }
            if(sum>tar)
            {
                r--;

            }
            else if(sum<tar)
            {
                l++;
            }
            else
            {
                
             c=tar;
             return;
                
            }
        }
    }
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        c = nums[0] + nums[1] + nums[2];
        for(int i=0;i<n;i++)
        {
            if(i==0 || nums[i]!=nums[i-1])
            {
                fun(nums,i,n,target);
                if(c==target)
                {
                    break;
                }
            }
        }
        return c;
    }
}