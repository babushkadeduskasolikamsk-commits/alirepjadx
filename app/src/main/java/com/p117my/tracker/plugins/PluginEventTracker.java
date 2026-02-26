package com.p117my.tracker.plugins;

import com.p117my.tracker.obfuscated.C12691m;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes5.dex */
public final class PluginEventTracker {

    /* renamed from: b */
    private static final Executor f38462b = Executors.newSingleThreadExecutor();

    /* renamed from: a */
    private final C12691m f38463a;

    private PluginEventTracker(C12691m c12691m) {
        this.f38463a = c12691m;
    }

    public static PluginEventTracker newTracker(C12691m c12691m) {
        return new PluginEventTracker(c12691m);
    }

    public static void onBackground(Runnable runnable) {
        f38462b.execute(runnable);
    }

    public void trackPluginEvent(int i11, byte[] bArr, boolean z11, boolean z12, Runnable runnable) {
        this.f38463a.m46204a(i11, bArr, z11, z12, runnable);
    }
}
