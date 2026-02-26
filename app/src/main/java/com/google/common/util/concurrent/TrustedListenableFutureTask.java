package com.google.common.util.concurrent;

import android.support.v4.media.AbstractC0272a;
import com.google.common.base.AbstractC11267o;
import com.google.common.util.concurrent.AbstractC11762h;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes5.dex */
public abstract class TrustedListenableFutureTask extends AbstractC11762h.a implements RunnableFuture {

    public final class TrustedFutureInterruptibleAsyncTask extends InterruptibleTask<InterfaceFutureC11769o> {
        private final InterfaceC11758d callable;
        final /* synthetic */ TrustedListenableFutureTask this$0;

        public TrustedFutureInterruptibleAsyncTask(TrustedListenableFutureTask trustedListenableFutureTask, InterfaceC11758d interfaceC11758d) {
            AbstractC0272a.m854a(AbstractC11267o.m40615p(interfaceC11758d));
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptiblyFailure(Throwable th2) {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public String toPendingString() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptiblySuccess(InterfaceFutureC11769o interfaceFutureC11769o) {
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.common.util.concurrent.InterruptibleTask
        public InterfaceFutureC11769o runInterruptibly() throws Exception {
            throw null;
        }
    }

    public final class TrustedFutureInterruptibleTask extends InterruptibleTask<Object> {
        private final Callable<Object> callable;
        final /* synthetic */ TrustedListenableFutureTask this$0;

        public TrustedFutureInterruptibleTask(TrustedListenableFutureTask trustedListenableFutureTask, Callable<Object> callable) {
            this.callable = (Callable) AbstractC11267o.m40615p(callable);
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptiblyFailure(Throwable th2) {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public void afterRanInterruptiblySuccess(@ParametricNullness Object obj) {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public final boolean isDone() {
            throw null;
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        @ParametricNullness
        public Object runInterruptibly() throws Exception {
            return this.callable.call();
        }

        @Override // com.google.common.util.concurrent.InterruptibleTask
        public String toPendingString() {
            return this.callable.toString();
        }
    }
}
