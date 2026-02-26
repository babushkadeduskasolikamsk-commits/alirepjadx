package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import com.p125uc.webview.export.cyclone.UCElapseTime;

/* renamed from: com.uc.webview.export.internal.setup.bq */
/* loaded from: classes5.dex */
public final class C13191bq {

    /* renamed from: a */
    private Pair<Integer, Object> f39285a = new Pair<>(-1, null);

    /* renamed from: b */
    private boolean f39286b = false;

    /* renamed from: a */
    public final void m47074a(int i11, Object obj) {
        synchronized (this) {
            this.f39285a = new Pair<>(Integer.valueOf(i11), obj);
            try {
                notify();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public final Pair<Integer, Object> m47073a(long j11) {
        UCElapseTime uCElapseTime = new UCElapseTime();
        synchronized (this) {
            try {
                if (((Integer) this.f39285a.first).intValue() != -1) {
                    return this.f39285a;
                }
                long j12 = 0;
                if (j11 > 0) {
                    j12 = 100;
                }
                this.f39286b = true;
                while (true) {
                    if (uCElapseTime.getMilis() >= j11 && j11 > 0) {
                        this.f39286b = false;
                        return new Pair<>(1, null);
                    }
                    try {
                        wait(Math.max(j12, j11 - uCElapseTime.getMilis()));
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                    if (((Integer) this.f39285a.first).intValue() != -1) {
                        this.f39286b = false;
                        return this.f39285a;
                    }
                    continue;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final synchronized boolean m47075a() {
        return this.f39286b;
    }
}
