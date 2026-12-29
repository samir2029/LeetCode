class Solution {
    public String trafficSignal(int timer) {

        String s1="Green", s2="Orange", s3="Red", s4="Invalid";

        if(timer==0)
        return s1;

        else if(timer==30)
        return s2;

        else if(timer>30 && timer<=90)
        return s3;

        else
        return s4;    
    }
}