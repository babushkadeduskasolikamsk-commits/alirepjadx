package com.google.mlkit.common.sdkinternal;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.mlkit.common.sdkinternal.a */
/* loaded from: classes.dex */
public class C12456a {

    /* renamed from: a */
    public final ReferenceQueue f37431a = new ReferenceQueue();

    /* renamed from: b */
    public final Set f37432b = Collections.synchronizedSet(new HashSet());

    /* renamed from: com.google.mlkit.common.sdkinternal.a$a */
    /* loaded from: classes5.dex */
    public interface a {
        void clean();
    }

    /* renamed from: a */
    public static C12456a m44879a() {
        C12456a c12456a = new C12456a();
        c12456a.m44880b(c12456a, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.l
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = c12456a.f37431a;
        final Set set = c12456a.f37432b;
        Thread thread = new Thread(new Runnable() { // from class: com.google.mlkit.common.sdkinternal.k
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                Set set2 = set;
                while (!set2.isEmpty()) {
                    try {
                        ((C12469n) referenceQueue2.remove()).clean();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c12456a;
    }

    /* renamed from: b */
    public a m44880b(Object obj, Runnable runnable) {
        C12469n c12469n = new C12469n(obj, this.f37431a, this.f37432b, runnable, null);
        this.f37432b.add(c12469n);
        return c12469n;
    }
}
