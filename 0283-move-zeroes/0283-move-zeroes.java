class Solution {
    public void moveZeroes(int[] nums) {
    int i = 0 ; 
    int j = 0;
    while(i < nums.length && j < nums.length)
    {
        if(nums[i] !=0 )
        {
            if(i == j)
            {
                j++;
            }
            i++;
        }
        else
        {
            while(nums[j] == 0 && j<nums.length-1)
            {
                j++;
            }
            nums[i] = nums[j];
            nums[j] = 0;
            i++;
        }
    }
    for(int k = 0 ; k<nums.length ; k++)
    {
        System.out.print(nums[k]+" ");
    }
}
}