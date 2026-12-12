package com.javamodules;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {

        List<Integer> list = new ArrayList<>(List.of(1, 2, 3));
        list.remove(1);
        System.out.println(list);

    }
}
