package com.codegnan.Arrays;

public class frequencycount {

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 2, 1, 4, 3, 5, 1};
        System.out.println(array.length);
        boolean[] processed = new boolean[array.length];

        for (int i = 0; i < array.length; i++) {
            if (processed[i]) {
                continue; // skip already counted elements
            }
            //initiali
            int count = 1;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] == array[i]) {
                    count++;
                    processed[j] = true; // mark as processed
                }
            }
            System.out.println(array[i] + " occurs " + count + " times");
        }
    }
}
