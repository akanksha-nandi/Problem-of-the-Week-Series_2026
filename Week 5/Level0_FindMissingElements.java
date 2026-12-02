class Level0_FindMissingElements {
    public List<Integer> findMissingElements(int[] nums) {
        HashSet<Integer> present = new HashSet<>();
        int max = nums[0], min = nums[0];

        for (int num: nums) {
            present.add(num);
            max = Math.max(max, num);
            min = Math.min(min, num);
        }

        List<Integer> missing = new ArrayList<>();

        for (int i = min; i <= max; i++) 
            if (!present.contains(i)) missing.add(i);

        return missing;
    }
}
