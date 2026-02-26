package com.google.firebase.perf.util;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.firebase.perf.util.f */
/* loaded from: classes5.dex */
public class ViewTreeObserverOnPreDrawListenerC12203f implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public final Handler f36705a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final AtomicReference f36706b;

    /* renamed from: c */
    public final Runnable f36707c;

    /* renamed from: d */
    public final Runnable f36708d;

    public ViewTreeObserverOnPreDrawListenerC12203f(View view, Runnable runnable, Runnable runnable2) {
        this.f36706b = new AtomicReference(view);
        this.f36707c = runnable;
        this.f36708d = runnable2;
    }

    /* renamed from: a */
    public static void m43882a(View view, Runnable runnable, Runnable runnable2) {
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC12203f(view, runnable, runnable2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View view = (View) this.f36706b.getAndSet(null);
        if (view == null) {
            return true;
        }
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f36705a.post(this.f36707c);
        this.f36705a.postAtFrontOfQueue(this.f36708d);
        return true;
    }
}
