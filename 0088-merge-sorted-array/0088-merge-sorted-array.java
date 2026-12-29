class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[m+n];
        int right = 0;
        int left = 0;
        int index = 0;
        while(right < n && left < m)
        {
            if(nums1[left] <= nums2[right])
            {
                arr[index]= nums1[left];
                left++;
                index++;
            }
            else{
                arr[index] = nums2[right];
                right++;
                index++;
            }

        }
        while(left < m)
        {
            arr[index] = nums1[left];
            left++;
            index++;
        }
        while(right < n)
        {
            arr[index] = nums2[right];
            right++;
            index++;
        }
        for(int i = 0; i < m+n; i++)
        {
            nums1[i] = arr[i];
            
        }
    }
}