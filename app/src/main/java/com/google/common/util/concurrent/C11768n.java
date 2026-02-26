package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.common.util.concurrent.n */
/* loaded from: classes5.dex */
public class C11768n implements InterfaceFutureC11769o {

    /* renamed from: b */
    public static final InterfaceFutureC11769o f35754b = new C11768n(null);

    /* renamed from: c */
    public static final Logger f35755c = Logger.getLogger(C11768n.class.getName());

    /* renamed from: a */
    public final Object f35756a;

    /* renamed from: com.google.common.util.concurrent.n$a */
    public static final class a extends AbstractFuture.AbstractC11738i {
        public a(Throwable th2) {
            mo41869E(th2);
        }
    }

    public C11768n(Object obj) {
        this.f35756a = obj;
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        AbstractC11267o.m40616q(runnable, "Runnable was null.");
        AbstractC11267o.m40616q(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            Logger logger = f35755c;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            logger.log(level, sb2.toString(), (Throwable) e11);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f35756a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f35756a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 27 + strValueOf.length());
        sb2.append(string);
        sb2.append("[status=SUCCESS, result=[");
        sb2.append(strValueOf);
        sb2.append("]]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        AbstractC11267o.m40615p(timeUnit);
        return get();
    }
}
