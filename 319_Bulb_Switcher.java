class Solution {
    public int bulbSwitch(int n) {
        
        int i=1,p=0;

        while(i!=(n+1)){

            if((i*i)>n)
            break;

            else{
                p++;
            }

            i++;
        }

        return p;
        
    }
}
