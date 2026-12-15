public class Sorter {
    public static long comparisonCount = 0;

    private static boolean isGreater(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) > 0;
    }

    public static void selectionSort(Runner[] runners) {
        int n = runners.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (isGreater(runners[minIndex], runners[j])) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Runner temp = runners[i];
                runners[i] = runners[minIndex];
                runners[minIndex] = temp;
            }
        }
    }

    public static void insertionSort(Runner[] runners) {
        int n = runners.length;
        for (int i = 1; i < n; i++) {
            Runner current = runners[i];
            int j = i - 1;
            while (j >= 0 && isGreater(runners[j], current)) {
                runners[j + 1] = runners[j];
                j--;
            }
            runners[j + 1] = current;
        }
    }

    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) {
            return runners.clone();
        }
        int mid = runners.length / 2;
        Runner[] left = new Runner[mid];
        Runner[] right = new Runner[runners.length - mid];

        for (int i = 0; i < mid; i++) {
            left[i] = runners[i];
        }
        for (int i = mid; i < runners.length; i++) {
            right[i - mid] = runners[i];
        }

        Runner[] sortedLeft = mergeSort(left);
        Runner[] sortedRight = mergeSort(right);
        return merge(sortedLeft, sortedRight);
    }

    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] result = new Runner[left.length + right.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            if (isGreater(left[i], right[j])) {
                result[k++] = right[j++];
            } else {
                result[k++] = left[i++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }
}
