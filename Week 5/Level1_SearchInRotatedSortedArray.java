class Level1_SearchInRotatedSortedArray {
    public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1;

        while (low < high) {
            int mid = (low + high) / 2;

            if (nums[mid] > nums[high]) low = mid + 1;
            else high = mid;
        }

        int minIndex = low;

        if (target >= nums[minIndex] && target <= nums[nums.length - 1]) 
            high = nums.length - 1;
        else {
            low = 0;
            high = minIndex - 1;
        }

        while (low <= high) {
            int mid = (low + high) / 2;

            if (nums[mid] == target) return mid;
            else if (nums[mid] > target) high = mid - 1;
            else low = mid + 1;
        }

        return -1;
    }
}
