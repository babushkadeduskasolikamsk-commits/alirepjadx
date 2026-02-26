package com.google.android.gms.internal.appset;

import n00.C19275i;

/* renamed from: com.google.android.gms.internal.appset.j */
/* loaded from: classes.dex */
public final class RunnableC8965j implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C8966k f28564a;

    public /* synthetic */ RunnableC8965j(C8966k c8966k, AbstractC8964i abstractC8964i) {
        this.f28564a = c8966k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jM34353a = this.f28564a.m34353a();
        if (jM34353a == -1 || C19275i.m61918b().currentTimeMillis() <= jM34353a) {
            return;
        }
        C8966k.m34350e(this.f28564a.f28566a);
    }
}
