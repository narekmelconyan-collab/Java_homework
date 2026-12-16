/**
 * Utility methods for working with arrays and matrices.
 */

public class ArrayUtil{
    /**
     * 1. Prints the positive elements of the array.
     *
     * @param n the source array, not null
     */
    public static void printPositive(int[] n) {
        for (int i = 0; i < n.length; i++) {
            if (n[i] > 0) {
                System.out.println(n[i]);
            }
        }
    }

    /**
     * 2. Prints the elements of the array in reverse order.
     *
     * @param s the source array, not null
     */
    public static void printReversed(short[] s) {
        for (int i = s.length - 1; i >= 0; i--) {
            System.out.println(s[i]);
        }
    }

    /**
     * 3. Finds and prints the largest element of the array.
     *
     * @param l the source array, not null and not empty
     */
    public static void printMax(long[] l) {
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }

    /**
     * 4. Finds and prints the smallest element of the array.
     *
     * @param f the source array, not null and not empty
     */
    public static void printMin(float[] f) {
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }

    /**
     * 5. Copies the elements of the first array into the second one.
     *
     * @param n the source array, not null
     * @param m the target array, not null, m.length must be at least n.length
     */
    public static void copy(int[] n, int[] m) {
        for (int i = 0; i < n.length; i++) {
            m[i] = n[i];
        }
    }

    /**
     * 6. Adds the corresponding elements of two arrays.
     *
     * @param a the first array, not null
     * @param b the second array, not null, same length as a
     * @return a new array with the sums
     */
    public static int[] sum(int[] a, int[] b) {
        int[] result = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = a[i] + b[i];
        }
        return result;
    }

    /**
     * 7. Counts how many times k occurs in the array.
     *
     * @param array the source array, not null
     * @param k     the number to count
     * @return the number of occurrences of k
     */
    public static int count(int[] array, int k) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == k) {
                count++;
            }
        }
        return count;
    }

    /**
     * 8. Prints all distinct triples of the array elements.
     * The order of numbers inside a triple does not matter.
     * The source array is not changed.
     *
     * @param array the source array, not null
     */
    public static void printTriples(int[] array) {
        int[] a = new int[array.length];
        copy(array, a);
        sortDescending(a);

        for (int i = 0; i < a.length - 2; i++) {
            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < a.length - 1; j++) {
                if (j > i + 1 && a[j] == a[j - 1]) {
                    continue;
                }
                for (int k = j + 1; k < a.length; k++) {
                    if (k > j + 1 && a[k] == a[k - 1]) {
                        continue;
                    }
                    System.out.println("{" + a[i] + ", " + a[j] + ", " + a[k] + "}");
                }
            }
        }
    }

    /**
     * 9. Sorts the array in descending order (bubble sort).
     *
     * @param array the array to sort, not null
     */
    public static void sortDescending(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /**
     * 10. Moves the odd numbers to the end, keeping the original order.
     *
     * @param array the source array, not null
     * @return a new array with even numbers first and odd numbers last
     */
    public static int[] moveOddsToEnd(int[] array) {
        int[] result = new int[array.length];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                result[index++] = array[i];
            }
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 != 0) {
                result[index++] = array[i];
            }
        }
        return result;
    }

    /**
     * 11. Removes all zeros from a sequence of real numbers.
     *
     * @param array the source array, not null
     * @return a new array without zeros
     */
    public static double[] removeZeros(double[] array) {
        int size = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                size++;
            }
        }
        double[] result = new double[size];
        int index = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0) {
                result[index++] = array[i];
            }
        }
        return result;
    }

    /**
     * 12. Prints the longest contiguous non-decreasing part of the array.
     * If there are several of the same length, the first one is printed.
     *
     * @param array the source array, not null
     */
    public static void printLongestIncreasing(int[] array) {
        int bestStart = 0;
        int bestLength = 0;
        int start = 0;
        for (int i = 0; i < array.length; i++) {
            if (i > 0 && array[i] < array[i - 1]) {
                start = i;
            }
            if (i - start + 1 > bestLength) {
                bestStart = start;
                bestLength = i - start + 1;
            }
        }
        for (int i = bestStart; i < bestStart + bestLength; i++) {
            System.out.println(array[i]);
        }
    }

    /**
     * 13. Converts a binary number to decimal.
     *
     * @param bits array of 0s and 1s, most significant bit first, at most 63 elements
     * @return the decimal value
     */
    public static long binaryToDecimal(int[] bits) {
        long result = 0;
        for (int i = 0; i < bits.length; i++) {
            result = result * 2 + bits[i];
        }
        return result;
    }

    /**
     * 14. Prints all elements above the main diagonal.
     *
     * @param matrix the source matrix, not null
     */
    public static void printAboveDiagonal(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j]);
            }
        }
    }

    /**
     * 15. Transposes a square matrix (flips it over the main diagonal).
     *
     * @param matrix a square matrix, not null
     */
    public static void transpose(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    /**
     * 16. Prints YES if the sum of every row is even, otherwise NO.
     *
     * @param matrix the source matrix, not null
     */
    public static void printAllRowSumsEven(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            long sum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
            }
            if (sum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    /**
     * Runs examples for all methods.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        System.out.println("Arjadranq 1");
        printPositive(new int[]{-3, 5, 0, 8});

        System.out.println("\nArjadranq 2");
        printReversed(new short[]{2, 5, 7});

        System.out.println("\nArjadranq 3");
        printMax(new long[]{4L, 90L, -2L});

        System.out.println("\nArjadranq 4");
        printMin(new float[]{4.5f, -1.2f, 3f});

        System.out.println("\nArjadranq 5");
        int[] source = {1, 2, 3};
        int[] target = new int[source.length];
        copy(source, target);
        for (int i = 0; i < target.length; i++) {
            System.out.println(target[i]);
        }

        System.out.println("\nArjadranq 6");
        int[] sums = sum(new int[]{1, 5, 6, 4, 7}, new int[]{7, 4, 2, 3, 5});
        for (int i = 0; i < sums.length; i++) {
            System.out.println(sums[i]);
        }

        System.out.println("\nArjadranq 7");
        System.out.println(count(new int[]{1, 5, 6, 4, 5}, 5));

        System.out.println("\nArjadranq 8");
        printTriples(new int[]{1, 5, 6, 4});

        System.out.println("\nArjadranq 9");
        int[] unsorted = {3, 1, 9, 4};
        sortDescending(unsorted);
        for (int i = 0; i < unsorted.length; i++) {
            System.out.println(unsorted[i]);
        }

        System.out.println("\nArjadranq 10");
        int[] moved = moveOddsToEnd(new int[]{1, 5, 6, 4, 9, 7, 1});
        for (int i = 0; i < moved.length; i++) {
            System.out.println(moved[i]);
        }

        System.out.println("\nArjadranq 11");
        double[] noZeros = removeZeros(new double[]{1, 0, 6, 4, 9, 0, 0});
        for (int i = 0; i < noZeros.length; i++) {
            System.out.println(noZeros[i]);
        }

        System.out.println("\nArjadranq 12");
        printLongestIncreasing(new int[]{1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1});

        System.out.println("\nArjadranq 13");
        System.out.println(binaryToDecimal(new int[]{1, 1, 0, 0, 1, 1}));

        int[][] matrix = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        System.out.println("\nArjadranq 14");
        printAboveDiagonal(matrix);

        System.out.println("\nArjadranq 15");
        transpose(matrix);
        for (int i = 0; i < matrix.length; i++) {
            System.out.println(matrix[i][0] + " " + matrix[i][1] + " " + matrix[i][2]);
        }

        System.out.println("\nArjadranq 16");
        printAllRowSumsEven(new int[][]{{1, -1, 0, 0}, {2, -2, 1, -1}, {9, 7, 1, -17}});
        printAllRowSumsEven(new int[][]{{1, 2, 0, 0}, {2, -2, 1, -1}, {9, 7, 1, -17}});
    }
}