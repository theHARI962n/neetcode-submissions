class Solution {
        public void rotate(int[][] matrix) {

                int n = matrix.length;

                        // Process each layer
                                for (int layer = 0; layer < n / 2; layer++) {

                                            // Process each element in the top side
                                                        for (int i = layer; i < n - 1 - layer; i++) {

                                                                        // Save top-left/top-side value
                                                                                        int temp = matrix[layer][i];

                                                                                                        // Left -> Top
                                                                                                                        matrix[layer][i] =
                                                                                                                                                matrix[n - 1 - i][layer];

                                                                                                                                                                // Bottom -> Left
                                                                                                                                                                                matrix[n - 1 - i][layer] =
                                                                                                                                                                                                        matrix[n - 1 - layer][n - 1 - i];

                                                                                                                                                                                                                        // Right -> Bottom
                                                                                                                                                                                                                                        matrix[n - 1 - layer][n - 1 - i] =
                                                                                                                                                                                                                                                                matrix[i][n - 1 - layer];

                                                                                                                                                                                                                                                                                // Top -> Right
                                                                                                                                                                                                                                                                                                matrix[i][n - 1 - layer] =
                                                                                                                                                                                                                                                                                                                        temp;
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                }
