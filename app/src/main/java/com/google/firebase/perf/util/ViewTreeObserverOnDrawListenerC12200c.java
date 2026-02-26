package com.google.firebase.perf.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.firebase.perf.util.c */
/* loaded from: classes5.dex */
public class ViewTreeObserverOnDrawListenerC12200c implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a */
    public final Handler f36698a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final AtomicReference f36699b;

    /* renamed from: c */
    public final Runnable f36700c;

    /* renamed from: com.google.firebase.perf.util.c$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnDrawListener(ViewTreeObserverOnDrawListenerC12200c.this);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewTreeObserverOnDrawListenerC12200c(View view, Runnable runnable) {
        this.f36699b = new AtomicReference(view);
        this.f36700c = runnable;
    }

    /* renamed from: a */
    public static /* synthetic */ void m43868a(ViewTreeObserverOnDrawListenerC12200c viewTreeObserverOnDrawListenerC12200c, View view) {
        viewTreeObserverOnDrawListenerC12200c.getClass();
        view.getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC12200c);
    }

    /* renamed from: b */
    public static boolean m43869b(View view) {
        return view.getViewTreeObserver().isAlive() && m43870c(view);
    }

    /* renamed from: c */
    public static boolean m43870c(View view) {
        return view.isAttachedToWindow();
    }

    /* renamed from: d */
    public static void m43871d(View view, Runnable runnable) {
        ViewTreeObserverOnDrawListenerC12200c viewTreeObserverOnDrawListenerC12200c = new ViewTreeObserverOnDrawListenerC12200c(view, runnable);
        if (Build.VERSION.SDK_INT >= 26 || m43869b(view)) {
            view.getViewTreeObserver().addOnDrawListener(viewTreeObserverOnDrawListenerC12200c);
        } else {
            view.addOnAttachStateChangeListener(viewTreeObserverOnDrawListenerC12200c.new a());
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View view = (View) this.f36699b.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.firebase.perf.util.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserverOnDrawListenerC12200c.m43868a(this.f36696a, view);
            }
        });
        this.f36698a.postAtFrontOfQueue(this.f36700c);
    }
}
