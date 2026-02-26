package com.taobao.android.job.core;

import com.taobao.android.job.core.graph.DependencyAware;

/* loaded from: classes.dex */
public class DAGTaskChain<T> {
    private final DependencyAware<T> source;

    public static class Begin<T> {
        private final DependencyAware<T> source;
        private final T task;

        public Begin(DependencyAware<T> dependencyAware, T t11) {
            this.source = dependencyAware;
            this.task = t11;
        }

        public static <T> Begin<T> begin(DependencyAware<T> dependencyAware, T t11) {
            return new Begin<>(dependencyAware, t11);
        }

        @SafeVarargs
        public final void then(T t11, T... tArr) {
            Then.from(this.source, this.task).then(t11, tArr);
        }
    }

    /* loaded from: classes5.dex */
    public static class Ending<T> {
        private final DependencyAware<T> source;

        public Ending(DependencyAware<T> dependencyAware, T t11) {
            dependencyAware.addAsDependentOnAllLeafNodes(t11);
            this.source = dependencyAware;
        }

        public static <T> Ending<T> endWith(DependencyAware<T> dependencyAware, T t11) {
            return new Ending<>(dependencyAware, t11);
        }

        public Starting<T> startWith(T t11) {
            return new Starting<>(this.source, t11);
        }
    }

    /* loaded from: classes5.dex */
    public static class Starting<T> {
        private final DependencyAware<T> source;

        public Starting(DependencyAware<T> dependencyAware, T t11) {
            this.source = dependencyAware;
            dependencyAware.addAsDependencyToAllInitialNodes(t11);
        }

        public static <T> Starting<T> startWith(DependencyAware<T> dependencyAware, T t11) {
            return new Starting<>(dependencyAware, t11);
        }

        public Ending<T> endWith(T t11) {
            return new Ending<>(this.source, t11);
        }
    }

    public static class Then<T> {
        private final DependencyAware<T> source;
        private final T task;

        public Then(DependencyAware<T> dependencyAware, T t11) {
            this.source = dependencyAware;
            this.task = t11;
        }

        public static <T> Then<T> from(DependencyAware<T> dependencyAware, T t11) {
            return new Then<>(dependencyAware, t11);
        }

        @SafeVarargs
        public final void then(T t11, T... tArr) {
            this.source.addDependency(this.task, t11);
            for (T t12 : tArr) {
                this.source.addDependency(this.task, t12);
            }
        }
    }

    private DAGTaskChain(DependencyAware<T> dependencyAware) {
        this.source = dependencyAware;
    }

    public static <T, R> DAGTaskChain<T> from(DAGStage<T, R> dAGStage) {
        return new DAGTaskChain<>(dAGStage.asGraph());
    }

    public Begin<T> beginWith(T t11) {
        return Begin.begin(this.source, t11);
    }

    public Then<T> createInitialTask(T t11) {
        this.source.addIndependent(t11);
        return new Then<>(this.source, t11);
    }

    public void createTaskPair(T t11, T t12) {
        this.source.addDependency(t11, t12);
    }

    public Ending<T> endWith(T t11) {
        return Ending.endWith(this.source, t11);
    }

    public Starting<T> startWith(T t11) {
        return Starting.startWith(this.source, t11);
    }
}
