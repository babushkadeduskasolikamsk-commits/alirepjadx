package com.google.common.util.concurrent;

import android.support.v4.media.AbstractC0272a;
import com.google.common.base.AbstractC11267o;
import com.google.common.util.concurrent.CombinedFuture.CombinedFutureInterruptibleTask;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes5.dex */
public abstract class CombinedFuture extends AggregateFuture {

    public final class AsyncCallableInterruptibleTask extends CombinedFutureInterruptibleTask<InterfaceFutureC11769o> {
        private final InterfaceC11758d callable;
        final /* synthetic */ CombinedFuture this$0;

        public AsyncCallableInterruptibleTask(CombinedFuture combinedFuture, InterfaceC11758d interfaceC11758d, Executor executor) {
            super(combinedFuture, executor);
            AbstractC0272a.m854a(AbstractC11267o.m40615p(interfaceC11758d));
        }

        public String toPendingString() {
            throw null;
        }

        /* renamed from: runInterruptibly, reason: merged with bridge method [inline-methods] */
        public InterfaceFutureC11769o m74283runInterruptibly() throws Exception {
            throw null;
        }

        public void setValue(InterfaceFutureC11769o interfaceFutureC11769o) {
            throw null;
        }
    }

    public final class CallableInterruptibleTask extends CombinedFutureInterruptibleTask<Object> {
        private final Callable<Object> callable;
        final /* synthetic */ CombinedFuture this$0;

        public CallableInterruptibleTask(CombinedFuture combinedFuture, Callable<Object> callable, Executor executor) {
            super(combinedFuture, executor);
            this.callable = (Callable) AbstractC11267o.m40615p(callable);
        }

        @ParametricNullness
        public Object runInterruptibly() throws Exception {
            return this.callable.call();
        }

        public void setValue(@ParametricNullness Object obj) {
            throw null;
        }

        public String toPendingString() {
            return this.callable.toString();
        }
    }

    public abstract class CombinedFutureInterruptibleTask<T> extends InterruptibleTask<T> {
        private final Executor listenerExecutor;
        final /* synthetic */ CombinedFuture this$0;

        public CombinedFutureInterruptibleTask(CombinedFuture combinedFuture, Executor executor) {
            this.listenerExecutor = (Executor) AbstractC11267o.m40615p(executor);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final void afterRanInterruptiblyFailure(Throwable th2) {
            CombinedFuture.m41898H(null, null);
            if (th2 instanceof ExecutionException) {
                ((ExecutionException) th2).getCause();
                throw null;
            }
            if (!(th2 instanceof CancellationException)) {
                throw null;
            }
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final void afterRanInterruptiblySuccess(@ParametricNullness T t11) {
            CombinedFuture.m41898H(null, null);
            setValue(t11);
        }

        public final void execute() {
            try {
                this.listenerExecutor.execute(this);
            } catch (RejectedExecutionException unused) {
                throw null;
            }
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            throw null;
        }

        public abstract void setValue(@ParametricNullness T t11);
    }

    /* renamed from: H */
    public static /* synthetic */ CombinedFutureInterruptibleTask m41898H(CombinedFuture combinedFuture, CombinedFutureInterruptibleTask combinedFutureInterruptibleTask) {
        throw null;
    }
}
