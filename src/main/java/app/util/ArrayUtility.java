package app.util;

import app.annotation.*;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ArrayUtility {
    @MethodInfo(name = "mergeSort", returnType = "void", description = "Сортує масив за допомогою алгоритму злиття")
    @Author(firstName = "Aaa", lastName = "Bbb")
    public void mergeSort(int[] array) {
        if (array == null || array.length < 2) return;

        int mid = array.length / 2;

        int[] left = new int[mid];
        int[] right = new int[array.length - mid];

        System.arraycopy(array, 0, left, 0, mid);
        System.arraycopy(array, mid, right, 0, array.length - mid);

        mergeSort(left);
        mergeSort(right);

        merge(array, left, right);
    }

    private void merge(int[] array, int[] left, int[] right) {
        int leftIndex = 0;
        int rightIndex = 0;
        int resultIndex = 0;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (left[leftIndex] <= right[rightIndex]) {
                array[resultIndex++] = left[leftIndex++];
            } else {
                array[resultIndex++] = right[rightIndex++];
            }
        }

        while (leftIndex < left.length) array[resultIndex++] = left[leftIndex++];
        while (rightIndex < right.length) array[resultIndex++] = right[rightIndex++];
    }

    @MethodInfo(name = "binarySearch", returnType = "int", description = "Виконує бінарний пошук у відсортованому масиві")
    @Author(firstName = "Bbb", lastName = "Aaa")
    public int binarySearch(int[] array, int target) {
        int left = 0, right = array.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (array[mid] == target) {
                return mid;
            } else if (array[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return -1;
    }
}
