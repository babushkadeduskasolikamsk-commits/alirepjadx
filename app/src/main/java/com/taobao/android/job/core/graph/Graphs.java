package com.taobao.android.job.core.graph;

/* loaded from: classes.dex */
public class Graphs {
    private Graphs() {
    }

    public static <T, R> DependencyGraph<T, R> create() {
        return new DependencyGraphImpl();
    }

    public static <T, R> void detectCycle(DependencyGraph<T, R> dependencyGraph) throws GraphCycleDetectedException {
        new CyclicCheckerImpl().detect(dependencyGraph);
    }
}
