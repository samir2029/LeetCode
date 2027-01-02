class Solution {
    public int secondHighest(String s) {

        int n=s.length();
        int temp=0;
        int num, m=0;
        HashSet<Integer> set = new HashSet<>();

       
        for(int i=0; i<n; i++){

            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
            num=s.charAt(i) - '0';
            set.add(num);
            }
        }

        m=set.size();
        int [] arr = new int[m];
        int i=0;

        for(int nums : set){
            arr[i]= nums;
            i++;
        }

        Arrays.sort(arr);


        if(m==1 || m==0)
        return -1;

        return arr[m-2];
        
    }
}
