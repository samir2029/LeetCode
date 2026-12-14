class Solution {
    public boolean checkPerfectNumber(int num) {

        int sum=0;

        for(int div=1; div<num; div++){

            if(num%div==0){
                sum=sum+div;
            }    
        }

        if(sum==num)
        return true;

        else
        return false;
        
    }
}
