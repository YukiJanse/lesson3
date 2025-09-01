package se.jensen.yuki.array;

import java.util.ArrayList;

public class ArrayExercises {
    public static void main(String[] args) {
        ArrayList<Integer> myList = new ArrayList<Integer>();
        for(int i = 0; i < 10; i++){
            myList.add(i);
        }
        myList.replaceAll(x -> x + 2);
    }
}
