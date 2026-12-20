class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {

        int i=0, j=0, m=0, p=-1;
        int n1=nums1.length;
        int n2=nums2.length;

        int [] ans = new int[n1];


        while(i!=n1){
            
            if(nums1[i] == nums2[j]){
                
                for(int k=j+1; k<n2; k++){
                    
                    if(nums1[i]<nums2[k]){
                        p=k;
                        break;
                        }
                        }
                        
                        if(p>=0){
                            ans[m]=nums2[p];
                            m++;
                            p=-1;
                            i++;
                            j=-1;
                            
                            }
                            
                            else{
                                ans[m]=-1;
                                p=-1;
                                m++;
                                i++;
                                j=-1;

                                }
                                }
                                
                                j++;
                                
                                }
                                
                                return ans;
                                
                                }
                                
                                }
