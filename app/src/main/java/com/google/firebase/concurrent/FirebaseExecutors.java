package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class FirebaseExecutors {

    public enum DirectExecutor implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* renamed from: a */
    public static Executor m43086a() {
        return DirectExecutor.INSTANCE;
    }

    /* renamed from: b */
    public static Executor m43087b(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
