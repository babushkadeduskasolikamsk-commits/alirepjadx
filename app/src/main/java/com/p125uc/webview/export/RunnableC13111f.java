package com.p125uc.webview.export;

import android.util.Pair;
import java.lang.reflect.Constructor;

/* renamed from: com.uc.webview.export.f */
/* loaded from: classes5.dex */
final class RunnableC13111f implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Constructor f38969a;

    /* renamed from: b */
    final /* synthetic */ RunnableC13108e f38970b;

    public RunnableC13111f(RunnableC13108e runnableC13108e, Constructor constructor) {
        this.f38970b = runnableC13108e;
        this.f38969a = constructor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f38970b.f38962d.onReceiveValue(new Pair((WebView) this.f38969a.newInstance(this.f38970b.f38961c), null));
        } catch (Throwable th2) {
            this.f38970b.f38962d.onReceiveValue(new Pair(null, th2));
        }
    }
}
