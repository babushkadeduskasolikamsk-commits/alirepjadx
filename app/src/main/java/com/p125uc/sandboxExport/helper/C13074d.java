package com.p125uc.sandboxExport.helper;

import android.os.StrictMode;
import java.io.Closeable;

/* renamed from: com.uc.sandboxExport.helper.d */
/* loaded from: classes5.dex */
final class C13074d implements Closeable {

    /* renamed from: a */
    private final StrictMode.ThreadPolicy f38777a;

    /* renamed from: b */
    private final StrictMode.VmPolicy f38778b;

    private C13074d(StrictMode.ThreadPolicy threadPolicy) {
        this.f38777a = threadPolicy;
        this.f38778b = null;
    }

    /* renamed from: a */
    public static C13074d m46839a() {
        return new C13074d(StrictMode.allowThreadDiskReads(), (byte) 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        StrictMode.ThreadPolicy threadPolicy = this.f38777a;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        StrictMode.VmPolicy vmPolicy = this.f38778b;
        if (vmPolicy != null) {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    private C13074d(StrictMode.ThreadPolicy threadPolicy, byte b11) {
        this(threadPolicy);
    }
}
