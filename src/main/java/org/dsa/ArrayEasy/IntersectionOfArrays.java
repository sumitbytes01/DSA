package org.dsa.ArrayEasy;

public class IntersectionOfArrays {
    static void main() {
        // TC - (n2)
        int[] nums1 = {1, 2, 2, 3, 5};
        int[] nums2 = {1, 2, 7};
        int n = nums1.length;
        int m = nums2.length;
        int[] res = new int[m+n-1];
        int[] visited = new int[m];
        for(int i = 0; i<n; i++){
            for(int j = 0; j<m ; j++){
                if(nums1[i] == nums2[j]
                    && visited[j] == 0){
                    visited[j] = 1;
                    res[j] = nums1[i];
                    break;
                }
                if(nums2[j] > nums1[i])
                    break;
            }
        }
        for(int num: res){
            System.out.print(num+" ");
        }

    int[] nums3 = optimalApproad(nums1, nums2);
        for(int num: nums3){
            System.out.print(num+" ");
        }
    }

    private static int[] optimalApproad(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;
        int[] res = new int[m+n-1];
        int i = 0;
        int j = 0;
        while(i<n && j<m){
            if(nums1[i]<nums2[j])
                i++;
            else if(nums1[i]>nums2[j]){
                j++;
            }
            else {
                res[j] = nums1[i];
                i++;
                j++;
            }
        }
    return res;}
}
