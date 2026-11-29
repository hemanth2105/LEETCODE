class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n=arr.length;
        int  tsum=0;
        for(int i=0;i<n;i++)
        {
            
            for(int j=i+1;j<=n;j++)
            {
                int sum=0;
                for(int k=i;k<j;k++)
                {
                    sum+=arr[k];
                }
                int count = j - i;
                if(count%2!=0)
                {
                    tsum+=sum;
                }
                
            }
        }
        return tsum;
    }
}