class Solution {

        public int pred(int[] nums, int M, int x) {
                if (nums[M] > x)
                            return 0;
                                    else
                                                return 1;
                                                    }

                                                        public int findMin(int[] nums) {

                                                                int n = nums.length;
                                                                        int x = nums[n - 1];

                                                                                int L = -1, R = n;

                                                                                        while (R - L > 1) {

                                                                                                    int M = L + (R - L) / 2;

                                                                                                                if (pred(nums, M, x) == 0)
                                                                                                                                L = M;
                                                                                                                                            else
                                                                                                                                                            R = M;
                                                                                                                                                                    }

                                                                                                                                                                            return nums[R];
                                                                                                                                                                                }
                                                                                                                                                                                }

