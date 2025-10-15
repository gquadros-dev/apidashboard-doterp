package com.doterp.mastertenant.config;

public class DBContextHolder {

    private static final InheritableThreadLocal<String> contextHolder = new InheritableThreadLocal<>();

    public static void setCurrentDb(String dbType) {
        contextHolder.set(dbType);
    }

    public static String getCurrentDb() {
        return contextHolder.get();
    }

    public static void clear() {
        contextHolder.remove();
    }
}
