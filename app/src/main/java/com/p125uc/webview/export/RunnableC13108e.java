package com.p125uc.webview.export;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.SDKFactory;
import java.lang.reflect.Constructor;

/* renamed from: com.uc.webview.export.e */
/* loaded from: classes5.dex */
final class RunnableC13108e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Class f38959a;

    /* renamed from: b */
    final /* synthetic */ Class[] f38960b;

    /* renamed from: c */
    final /* synthetic */ Object[] f38961c;

    /* renamed from: d */
    final /* synthetic */ ValueCallback f38962d;

    public RunnableC13108e(Class cls, Class[] clsArr, Object[] objArr, ValueCallback valueCallback) {
        this.f38959a = cls;
        this.f38960b = clsArr;
        this.f38961c = objArr;
        this.f38962d = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Constructor declaredConstructor = this.f38959a.getDeclaredConstructor(this.f38960b);
            declaredConstructor.setAccessible(true);
            Handler handler = new Handler(Looper.getMainLooper());
            RunnableC13111f runnableC13111f = new RunnableC13111f(this, declaredConstructor);
            if (SDKFactory.m46922a().booleanValue() && WebView.getCoreType() == 0) {
                throw new RuntimeException("coreType is not valid. init maybe failed.");
            }
            handler.postAtFrontOfQueue(runnableC13111f);
        } catch (Throwable th2) {
            this.f38962d.onReceiveValue(new Pair(null, th2));
        }
    }
}
