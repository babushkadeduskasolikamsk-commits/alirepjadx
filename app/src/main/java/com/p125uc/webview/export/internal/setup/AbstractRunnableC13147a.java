package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.a */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC13147a implements Runnable {

    /* renamed from: e */
    private ValueCallback<AbstractRunnableC13147a> f39097e;

    /* renamed from: c */
    private int f39095c = 0;

    /* renamed from: d */
    private Throwable f39096d = null;

    /* renamed from: a */
    protected String f39093a = AbstractRunnableC13147a.class.getSimpleName();

    /* renamed from: b */
    protected Pair<Integer, Integer> f39094b = null;

    public AbstractRunnableC13147a() {
        this.f39097e = null;
        this.f39097e = null;
    }

    /* renamed from: a */
    private void m47000a(int i11) {
        Log.m47245i(this.f39093a, "notifyStatusChange status:" + i11);
        this.f39095c = i11;
        ValueCallback<AbstractRunnableC13147a> valueCallback = this.f39097e;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(this);
        }
    }

    /* renamed from: a */
    public abstract void mo47001a();

    @Override // java.lang.Runnable
    public void run() {
        long jM47174d = C13233b.m47174d();
        m47000a(1);
        Pair<Integer, Integer> pair = this.f39094b;
        if (pair != null) {
            C13233b.m47169a(((Integer) pair.first).intValue());
        }
        mo47001a();
        m47000a(2);
        Pair<Integer, Integer> pair2 = this.f39094b;
        if (pair2 != null) {
            C13233b.m47169a(((Integer) pair2.second).intValue());
        }
        Log.m47245i(this.f39093a, "execute cost:" + (C13233b.m47174d() - jM47174d));
    }
}
