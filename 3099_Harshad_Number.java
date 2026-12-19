class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        
        int n=x;
        int n1, sum=0;

        while(n!=0){
            n1=n%10;
            sum=sum+n1;
            n=n/10;
        }

        if(x%sum==0)
        return sum;

        else
        return -1;
          
    }
}
