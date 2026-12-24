class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int e1 = Integer.MIN_VALUE;
        int e2 = Integer.MIN_VALUE;
        int c1 = 0;
        int c2 = 0;
        int n = nums.length;
        int mini = (n/3)+1;
        List<Integer> ls = new ArrayList<>();
        for(int i = 0; i < nums.length;i++)
        {
            if(c1 == 0 && e2 != nums[i])
            {
                c1 = 1;
                e1 = nums[i];
            }
            else if (c2 == 0 && e1 != nums[i])
            {
                c2 = 1; 
                e2 = nums[i];
            }
            else if (nums[i] == e1) c1++;
            else if (nums[i] == e2) c2++;
            else {
                c1--;
                c2--;
            }

        }
        int cnt1 = 0;
        int cnt2 = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == e1) cnt1++;
            if(nums[i] == e2) cnt2++;
        }
        if(cnt1 >= mini) ls.add(e1);
        if(cnt2 >= mini) ls.add(e2);
        return ls;
    }
}