package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.core.os.AbstractC1590h;
import androidx.work.InterfaceC3001s;

/* renamed from: androidx.work.impl.d */
/* loaded from: classes.dex */
public class C2946d implements InterfaceC3001s {

    /* renamed from: a */
    public final Handler f10690a = AbstractC1590h.m7078a(Looper.getMainLooper());

    @Override // androidx.work.InterfaceC3001s
    /* renamed from: a */
    public void mo13889a(Runnable runnable) {
        this.f10690a.removeCallbacks(runnable);
    }

    @Override // androidx.work.InterfaceC3001s
    /* renamed from: b */
    public void mo13890b(long j11, Runnable runnable) {
        this.f10690a.postDelayed(runnable, j11);
    }
}
