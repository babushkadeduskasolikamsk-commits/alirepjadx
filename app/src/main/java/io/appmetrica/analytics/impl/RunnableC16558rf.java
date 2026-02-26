package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.rf */
/* loaded from: classes6.dex */
public final class RunnableC16558rf implements Runnable {

    /* renamed from: a */
    public final File f48497a;

    /* renamed from: b */
    public final Consumer f48498b;

    /* renamed from: c */
    public final C15958T9 f48499c;

    public RunnableC16558rf(File file, C15611F1 c15611f1, C15958T9 c15958t9) {
        this.f48497a = file;
        this.f48498b = c15611f1;
        this.f48499c = c15958t9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File[] fileArrListFiles;
        if (this.f48497a.exists() && this.f48497a.isDirectory() && (fileArrListFiles = this.f48497a.listFiles()) != null) {
            for (File file : fileArrListFiles) {
                C16602t9 c16602t9M54286a = this.f48499c.m54286a(file.getName());
                try {
                    c16602t9M54286a.f48615a.lock();
                    c16602t9M54286a.f48616b.m54224a();
                    this.f48498b.consume(file);
                    c16602t9M54286a.m55426c();
                } catch (Throwable unused) {
                    c16602t9M54286a.m55426c();
                }
            }
        }
    }
}
