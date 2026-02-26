package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.common.util.concurrent.f */
/* loaded from: classes5.dex */
public final class C11760f {

    /* renamed from: c */
    public static final Logger f35745c = Logger.getLogger(C11760f.class.getName());

    /* renamed from: a */
    public a f35746a;

    /* renamed from: b */
    public boolean f35747b;

    /* renamed from: com.google.common.util.concurrent.f$a */
    public static final class a {

        /* renamed from: a */
        public final Runnable f35748a;

        /* renamed from: b */
        public final Executor f35749b;

        /* renamed from: c */
        public a f35750c;

        public a(Runnable runnable, Executor executor, a aVar) {
            this.f35748a = runnable;
            this.f35749b = executor;
            this.f35750c = aVar;
        }
    }

    /* renamed from: c */
    public static void m41909c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e11) {
            Logger logger = f35745c;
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

    /* renamed from: a */
    public void m41910a(Runnable runnable, Executor executor) {
        AbstractC11267o.m40616q(runnable, "Runnable was null.");
        AbstractC11267o.m40616q(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.f35747b) {
                    m41909c(runnable, executor);
                } else {
                    this.f35746a = new a(runnable, executor, this.f35746a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m41911b() {
        synchronized (this) {
            try {
                if (this.f35747b) {
                    return;
                }
                this.f35747b = true;
                a aVar = this.f35746a;
                a aVar2 = null;
                this.f35746a = null;
                while (aVar != null) {
                    a aVar3 = aVar.f35750c;
                    aVar.f35750c = aVar2;
                    aVar2 = aVar;
                    aVar = aVar3;
                }
                while (aVar2 != null) {
                    m41909c(aVar2.f35748a, aVar2.f35749b);
                    aVar2 = aVar2.f35750c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
