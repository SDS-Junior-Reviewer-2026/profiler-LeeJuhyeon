package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // TODO : Profiler 실행해보기
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(5,2,1,3,1,2,6,9));

        Profiler profiler = new Profiler();
        profiler.setDate(arr);
        profiler.setLib(new SelectionSort());
        profiler.runLib();
        profiler.showResult();
        System.out.println("--------------");

        arr = new ArrayList<>(Arrays.asList(5,2,1,3,1,2,6,9));
        profiler.setDate(arr);
        profiler.setLib(new BubbleSort());
        profiler.runLib();
        profiler.showResult();



    }

}