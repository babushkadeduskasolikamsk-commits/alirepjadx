package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

/* renamed from: com.google.firebase.crashlytics.internal.common.d */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC11989d implements Runnable {
    /* renamed from: a */
    public abstract void mo43181a();

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        mo43181a();
    }
}
