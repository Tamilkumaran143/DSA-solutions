class Solution {
    public int trap(int[] arr) {
        int l=0;
        int r=arr.length-1;
        int w=0;
        int lmax=arr[l];
        int rmax=arr[r];
        while(l<r){
            if(lmax<rmax){
                l++;
                lmax=Math.max(lmax,arr[l]);
                w+=lmax-arr[l];
            }
            else{
                r--;
                rmax=Math.max(rmax,arr[r]);
                w+=rmax-arr[r];
            }

        }
        return w;
    }
}