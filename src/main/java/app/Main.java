package app;

import app.annotation.*;
import app.util.ArrayUtility;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int arraySize = 10;
        int[] array = new int[arraySize];

        for (int i = 0; i < arraySize; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.printf("Рандомний масив: %s\n%n", Arrays.toString(array));

        ArrayUtility.mergeSort(array);

        System.out.printf("Відсортований масив: %s\n%n", Arrays.toString(array));

        int target = array[random.nextInt(arraySize)];
        int targetIndex = ArrayUtility.binarySearch(array, target);

        if (targetIndex != -1) {
            System.out.printf("Число %d знайдено на індексі %d%n", target, targetIndex);
        } else {
            System.out.printf("Число %d не знайдено%n", target);
        }

        System.out.println("\nІнформація про методи ArrayUtility:");

        Method[] methods = ArrayUtility.class.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class)) {
                MethodInfo methodInfo = method.getAnnotation(MethodInfo.class);

                System.out.printf("\nМетод: %s%n", methodInfo.name());
                System.out.printf("Повертає: %s%n", methodInfo.returnType());
                System.out.printf("Опис: %s%n", methodInfo.description());
            }

            if (method.isAnnotationPresent(Author.class)) {
                Author author = method.getAnnotation(Author.class);

                System.out.printf("Автор: %s %s%n", author.firstName(), author.lastName());
            }
        }
    }
}
