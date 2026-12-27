class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;
        // finding the pivot element
        for(int i = n-2; i>=0; i--)
        {
            if(nums[i] < nums[i+1])
            {
                ind = i;
                break;
            }
        }
        // rerversing the whole array if all are sorted
        if(ind == -1) 
        {
            reverse(nums, 0, n-1);
            return;
        }

        // to swap the the first largest number of the ind
        for(int i = n-1; i >= 0; i--)
        {
            if(nums[i] > nums[ind])
            {
                int temp = nums[i];
                nums[i] = nums[ind];
                nums[ind] = temp;
                break;

            }
        }
 // to reverse the rest of the array
        reverse(nums, ind+1 ,n-1);
        return;
    }
        public void reverse(int[] nums, int start, int end) {
        while(start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }
}