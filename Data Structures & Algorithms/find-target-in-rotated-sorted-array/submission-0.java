
class Solution {

    public int findPivot(int[] nums) {

            int n = nums.length;
                    int x = nums[n - 1];

                            int L = -1, R = n;

                                    while (R - L > 1) {

                                                int M = L + (R - L) / 2;

                                                            if (nums[M] > x)
                                                                            L = M;
                                                                                        else
                                                                                                        R = M;
                                                                                                                }

                                                                                                                        return R;
                                                                                                                            }

                                                                                                                                public int pred(int[] nums, int M, int target) {

                                                                                                                                        if (nums[M] < target)
                                                                                                                                                    return 0;
                                                                                                                                                            else
                                                                                                                                                                        return 1;
                                                                                                                                                                            }

                                                                                                                                                                                public int binarySearch(int[] nums, int target,
                                                                                                                                                                                                            int start, int end) {

                                                                                                                                                                                                                    int L = start - 1;
                                                                                                                                                                                                                            int R = end + 1;

                                                                                                                                                                                                                                    while (R - L > 1) {

                                                                                                                                                                                                                                                int M = L + (R - L) / 2;

                                                                                                                                                                                                                                                            if (pred(nums, M, target) == 0)
                                                                                                                                                                                                                                                                            L = M;
                                                                                                                                                                                                                                                                                        else
                                                                                                                                                                                                                                                                                                        R = M;
                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                        if (R <= end && nums[R] == target)
                                                                                                                                                                                                                                                                                                                                    return R;

                                                                                                                                                                                                                                                                                                                                            return -1;
                                                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                                                    public int search(int[] nums, int target) {

                                                                                                                                                                                                                                                                                                                                                            int n = nums.length;
                                                                                                                                                                                                                                                                                                                                                                    int pivot = findPivot(nums);

                                                                                                                                                                                                                                                                                                                                                                            if (target >= nums[pivot] &&
                                                                                                                                                                                                                                                                                                                                                                                        target <= nums[n - 1]) {

                                                                                                                                                                                                                                                                                                                                                                                                    return binarySearch(nums, target, pivot, n - 1);
                                                                                                                                                                                                                                                                                                                                                                                                            }

                                                                                                                                                                                                                                                                                                                                                                                                                    return binarySearch(nums, target, 0, pivot - 1);
                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                        