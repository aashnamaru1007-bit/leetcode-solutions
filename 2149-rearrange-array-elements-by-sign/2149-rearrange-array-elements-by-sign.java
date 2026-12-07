class Solution {
    public int[] rearrangeArray(int[] nums) {
        int [] result=new int[nums.length];
        int l =nums.length;
        int k=0;//index of result array
        int p=0;//pointer for +ve values
        int n=0;//pointer for -ve values
        int i=1;//counter for number of times the loop will run
        while(i<=l/2){
            for(int j=p;j<l;j++){
                if(nums[j]>0){
                    p=j+1;
                    result[k]=nums[j];
                    k++;
                    break;
                 }
            }
            for(int j=n;j<l;j++){
                if(nums[j]<0){
                    n=j+1;
                    result[k]=nums[j];
                    k++;
                    break;
                 }
            }
            i++;

        }
    return result;}
}