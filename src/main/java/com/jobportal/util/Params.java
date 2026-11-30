package com.jobportal.util;

public class Params {
    public static int toInt(String s, int def) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return def; }
    }
    public static String clean(String s) {
        return s == null ? "" : s.trim();
    }
}
