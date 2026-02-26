package com.google.firebase.crashlytics.internal.concurrency;

import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.C15254b;
import i10.C15270j;
import i10.InterfaceC15256c;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.firebase.crashlytics.internal.concurrency.b */
/* loaded from: classes5.dex */
public abstract class AbstractC12031b {

    /* renamed from: a */
    public static final Executor f36373a = new ExecutorC2452e();

    /* renamed from: a */
    public static /* synthetic */ Task m43390a(C15270j c15270j, AtomicBoolean atomicBoolean, C15254b c15254b, Task task) {
        if (task.mo37733q()) {
            c15270j.m53171e(task.mo37729m());
        } else if (task.mo37728l() != null) {
            c15270j.m53170d(task.mo37728l());
        } else if (atomicBoolean.getAndSet(true)) {
            c15254b.m53159a();
        }
        return AbstractC15274l.m53186e(null);
    }

    /* renamed from: b */
    public static Task m43391b(Task task, Task task2) {
        final C15254b c15254b = new C15254b();
        final C15270j c15270j = new C15270j(c15254b.m53160b());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        InterfaceC15256c interfaceC15256c = new InterfaceC15256c() { // from class: com.google.firebase.crashlytics.internal.concurrency.a
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task3) {
                return AbstractC12031b.m43390a(c15270j, atomicBoolean, c15254b, task3);
            }
        };
        Executor executor = f36373a;
        task.mo37727k(executor, interfaceC15256c);
        task2.mo37727k(executor, interfaceC15256c);
        return c15270j.m53167a();
    }
}
