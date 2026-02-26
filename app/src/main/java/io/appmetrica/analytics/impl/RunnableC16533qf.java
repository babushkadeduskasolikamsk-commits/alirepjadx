package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.qf */
/* loaded from: classes6.dex */
public final class RunnableC16533qf implements Runnable {

    /* renamed from: a */
    public final File f48400a;

    /* renamed from: b */
    public final Function f48401b;

    /* renamed from: c */
    public final Consumer f48402c;

    /* renamed from: d */
    public final Consumer f48403d;

    public RunnableC16533qf(File file, Function function, Consumer consumer, Consumer consumer2) {
        this.f48400a = file;
        this.f48401b = function;
        this.f48402c = consumer;
        this.f48403d = consumer2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f48400a.exists()) {
            try {
                Object objApply = this.f48401b.apply(this.f48400a);
                if (objApply != null) {
                    this.f48403d.consume(objApply);
                }
            } catch (Throwable unused) {
            }
            this.f48402c.consume(this.f48400a);
        }
    }
}
