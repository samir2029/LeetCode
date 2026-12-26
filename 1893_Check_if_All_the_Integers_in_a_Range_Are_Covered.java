class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {

        int length=ranges.length;
        int i=0;
        int rang=ranges[0][1];
        int index=ranges[0][0];
        int []arr = new int[50+1];

        for(int l=0; l<=50; l++){
            arr[l]=0;
        }

        for(int m=index; m<=rang; m++){

            arr[m]=1;

            if(m==rang){

                i++;

                if(i==length){ 
                break;
                }

                m=(ranges[i][0])-1;
                rang=ranges[i][1];

            }

            if(i==length){ 
                break;
                }

        }

        for(int l=left; l<=right; l++){

            if(arr[l]==0){ 
            return false;
            }
        }

        return true;

    }
}