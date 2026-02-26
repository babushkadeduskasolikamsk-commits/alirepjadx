package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: androidx.core.view.x */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnPreDrawListenerC1710x implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f6435a;

    /* renamed from: b */
    public ViewTreeObserver f6436b;

    /* renamed from: c */
    public final Runnable f6437c;

    public ViewTreeObserverOnPreDrawListenerC1710x(View view, Runnable runnable) {
        this.f6435a = view;
        this.f6436b = view.getViewTreeObserver();
        this.f6437c = runnable;
    }

    /* renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC1710x m7729a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC1710x viewTreeObserverOnPreDrawListenerC1710x = new ViewTreeObserverOnPreDrawListenerC1710x(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1710x);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1710x);
        return viewTreeObserverOnPreDrawListenerC1710x;
    }

    /* renamed from: b */
    public void m7730b() {
        if (this.f6436b.isAlive()) {
            this.f6436b.removeOnPreDrawListener(this);
        } else {
            this.f6435a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f6435a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m7730b();
        this.f6437c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f6436b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m7730b();
    }
}
