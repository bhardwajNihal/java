package java.A2Z_sheet.Recursion.implementationProbs;

public class NextPermutation {
    

    // brute
    // generate all permutations
    // iterate to find current permutation
    // return next one
    // in case of last, return 1st one



    // optimal approach
    //  1. find break point
        // - iterate backwards, and find the point where the increasing graph suddenlly breaks
        // - means ele is smaller than next ele
        // - mark the index
    // 2. again iterate backward and find the smallest element greater than the breakpoint ele
    // 3. swap
    // reverse the subarray from idx+1 till last


    public void nextPermutation(int[] nums) {
        
        int bp = -1;

        for(int i = nums.length-2; i>=0; i--){
            if(nums[i] < nums[i+1]){
                    bp = i;
                    break;
            }
        }

        if(bp == -1){       // means array is in decreasing order and is last permutation, reverse it
            int i =0; 
            int j = nums.length-1;
            while(i<j){
                int temp = nums[i];
                nums[i] = nums[j]; 
                nums[j] = temp;
                i++;j--;
            }
            return;
        }

        // now iterate backwards again and find the ele > bp
        for(int i = nums.length-1; i>=0; i--){
            if(nums[i] > nums[bp]){
                int temp = nums[i];
                nums[i] = nums[bp]; 
                nums[bp] = temp;
                break;
            }
        }


        // reverse the subarray after previosly bp index
        int i = bp +1;
        int j = nums.length-1;
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j]; 
            nums[j] = temp;
            i++;j--;
        }

        

    }
}
