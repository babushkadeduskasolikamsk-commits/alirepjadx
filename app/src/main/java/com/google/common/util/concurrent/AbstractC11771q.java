package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.google.common.util.concurrent.q */
/* loaded from: classes5.dex */
public abstract class AbstractC11771q {

    /* renamed from: com.google.common.util.concurrent.q$a */
    public class a implements Executor {

        /* renamed from: a */
        public final /* synthetic */ Executor f35758a;

        /* renamed from: b */
        public final /* synthetic */ AbstractFuture f35759b;

        public a(Executor executor, AbstractFuture abstractFuture) {
            this.f35758a = executor;
            this.f35759b = abstractFuture;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f35758a.execute(runnable);
            } catch (RejectedExecutionException e11) {
                this.f35759b.mo41869E(e11);
            }
        }
    }

    /* renamed from: a */
    public static Executor m41925a() {
        return DirectExecutor.INSTANCE;
    }

    /* renamed from: b */
    public static Executor m41926b(Executor executor, AbstractFuture abstractFuture) {
        AbstractC11267o.m40615p(executor);
        AbstractC11267o.m40615p(abstractFuture);
        return executor == m41925a() ? executor : new a(executor, abstractFuture);
    }
}
