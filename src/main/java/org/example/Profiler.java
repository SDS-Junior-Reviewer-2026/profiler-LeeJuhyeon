package org.example;

import java.util.ArrayList;

public class Profiler {
    // TODO : Profiler 구현
    private SortServiceLib lib;
    private ArrayList<Integer> arr;

    public void setDate(ArrayList<Integer> input){
        this.arr = input;
    }
    public void setLib(SortServiceLib lib){
        this.lib = lib;
    }

    public void runLib(){
        if(lib == null){
            throw new NullPointerException("lib is null");
        }
        lib.sort(arr);
    }

    public void showResult(){
        if(lib == null){
            throw new NullPointerException("lib is null");
        }
        if(arr == null){
            throw new IllegalArgumentException("arr is null");
        }
        //Sort결과와, Swap 횟수를출력
        System.out.println(lib.getSortType() + " 테스트");
        System.out.println("정렬 결과 : " + arr);
        System.out.println("Swap 횟수 : " + lib.getChangeCnt());
    }
}
