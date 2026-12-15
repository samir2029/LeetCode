class Solution {
    public int missingNumber(int[] nums) {

        int len=nums.length;
        int []n = new int[len+1];
        int j=0, out=0;

        for(int i=0; i<=len; i++){
            n[i]=len+5;
        }

        for(int i=0; i<len; i++){

            j=nums[i];
            n[j]=j;
        }

        for(int i=0; i<=len; i++){

            if(n[i]==len+5){
            out=i;
            break;
            }

        }

        return out;
        
    }
}
