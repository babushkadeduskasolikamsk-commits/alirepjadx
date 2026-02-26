package com.google.mlkit.vision.common.internal;

import androidx.view.InterfaceC2176u;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import com.google.android.gms.common.annotation.KeepForSdk;
import d00.C13892g;
import i10.C15254b;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

@KeepForSdk
/* loaded from: classes5.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, InterfaceC2176u {

    /* renamed from: c */
    public static final C13892g f37467c = new C13892g("MobileVisionBase", "");

    /* renamed from: a */
    public final AtomicBoolean f37468a;

    /* renamed from: b */
    public final C15254b f37469b;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @KeepForSdk
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (!this.f37468a.getAndSet(true)) {
            this.f37469b.m53159a();
            throw null;
        }
    }
}
