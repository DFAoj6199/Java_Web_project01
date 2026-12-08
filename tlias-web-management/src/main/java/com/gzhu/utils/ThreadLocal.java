package com.gzhu.utils;

public class ThreadLocal {
    private final static java.lang.ThreadLocal<Integer> local = new java.lang.ThreadLocal<>();

    public static void setCurrentId(Integer id) {
        local.set(id);
    }

    public static Integer getCurrentId() {
        return local.get();
    }

    public static void remove() {
        local.remove();
    }
}
