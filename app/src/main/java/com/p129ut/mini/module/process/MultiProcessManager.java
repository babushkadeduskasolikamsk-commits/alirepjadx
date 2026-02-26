package com.p129ut.mini.module.process;

/* loaded from: classes.dex */
public class MultiProcessManager {
    private static AbsMultiProcessAdapter multiProcessAdapter;

    public static AbsMultiProcessAdapter getMultiProcessAdapter() {
        return multiProcessAdapter;
    }

    public static void setMultiProcessAdapter(AbsMultiProcessAdapter absMultiProcessAdapter) {
        multiProcessAdapter = absMultiProcessAdapter;
    }
}
