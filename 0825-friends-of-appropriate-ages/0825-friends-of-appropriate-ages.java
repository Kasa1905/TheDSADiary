class Solution {
    public int numFriendRequests(int[] ages) {
        int requestCount = 0;
        Arrays.sort(ages);
        for (int i = 0; i < ages.length; i++) {
            int minAge = ages[i] / 2 + 7;
            if (minAge < ages[i]) {
                int leftIdx = binarySearch(ages, 0, ages.length, minAge);
                int rightIdx = binarySearch(ages, 0, ages.length, ages[i]) - 1;
                requestCount += rightIdx - leftIdx;
            }
        }
        return requestCount;
    }

    private int binarySearch(int[] ages, int l, int r, int target) {
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (ages[mid] > target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }
}