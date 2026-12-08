class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min_avg = Integer.MAX_VALUE ;
        int min_idx = 0 ;
        long total = 0 ;
        int count = 0 ;
        long diff = 0;
        long  firstHalf = 0;

        for(int i = 0 ; i < nums.length ; i++ ){
            total += nums[i];
        }

        for( int i = 0 ; i < nums.length; i++ ){
            count++ ;
            
            firstHalf += nums[i] ;

            long secondHalf = total - firstHalf ;
            int firstCount = i + 1 ;
            int secondCount = nums.length - count;
            
            


            if(count<nums.length){
                long a=firstHalf/firstCount;
                long b=secondHalf/secondCount;
                // System.out.println("a"+a);
                // System.out.println("b"+b);
                diff = Math.abs(a-b) ;
                // System.out.println(diff);
                // System.out.println(count);
            }
            else{
                diff = total/nums.length ;
                // System.out.println(diff);
            }
            

            if(diff<min_avg){
                min_idx = i ;
            }
            min_avg = Math.min(min_avg,diff);
        }

        return min_idx ;
    }
}