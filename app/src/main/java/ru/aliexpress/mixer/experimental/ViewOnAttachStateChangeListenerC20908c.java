package ru.aliexpress.mixer.experimental;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import p598s2.C21374c;
import va0.AbstractC22454i;
import zd0.C23396b;

/* renamed from: ru.aliexpress.mixer.experimental.c */
/* loaded from: classes3.dex */
public final class ViewOnAttachStateChangeListenerC20908c implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final MixerView f62001a;

    /* renamed from: b */
    public final float f62002b;

    /* renamed from: c */
    public boolean f62003c;

    /* renamed from: d */
    public final a f62004d;

    /* renamed from: ru.aliexpress.mixer.experimental.c$a */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public int f62005a;

        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ViewOnAttachStateChangeListenerC20908c.this.m66959e() != this.f62005a) {
                ViewOnAttachStateChangeListenerC20908c viewOnAttachStateChangeListenerC20908c = ViewOnAttachStateChangeListenerC20908c.this;
                viewOnAttachStateChangeListenerC20908c.m66957c(viewOnAttachStateChangeListenerC20908c.m66959e());
                this.f62005a = ViewOnAttachStateChangeListenerC20908c.this.m66959e();
            }
        }
    }

    public ViewOnAttachStateChangeListenerC20908c(MixerView mixerView) {
        Intrinsics.checkNotNullParameter(mixerView, "mixerView");
        this.f62001a = mixerView;
        this.f62002b = Resources.getSystem().getDisplayMetrics().density;
        this.f62004d = new a();
    }

    /* renamed from: c */
    public final void m66957c(int i11) {
        C23396b.m74045g(m66958d(), "mixer.keyboardHeight", AbstractC22454i.m71699b(Integer.valueOf(i11)), null, 4, null);
    }

    /* renamed from: d */
    public final C23396b m66958d() {
        return this.f62001a.getViewModel().m67121z0();
    }

    /* renamed from: e */
    public final int m66959e() {
        C21374c c21374cM7460f;
        WindowInsetsCompat windowInsetsCompatM7225P = ViewCompat.m7225P(this.f62001a);
        return MathKt.roundToInt(((windowInsetsCompatM7225P == null || (c21374cM7460f = windowInsetsCompatM7225P.m7460f(WindowInsetsCompat.Type.m7478b())) == null) ? 0 : c21374cM7460f.f63319d) / this.f62002b);
    }

    /* renamed from: f */
    public final void m66960f() {
        if (!this.f62001a.getViewTreeObserver().isAlive() || this.f62003c) {
            return;
        }
        this.f62001a.getViewTreeObserver().addOnGlobalLayoutListener(this.f62004d);
        this.f62003c = true;
    }

    /* renamed from: g */
    public final void m66961g() {
        this.f62001a.getViewTreeObserver().removeOnGlobalLayoutListener(this.f62004d);
        this.f62003c = false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v11) {
        Intrinsics.checkNotNullParameter(v11, "v");
        m66960f();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v11) {
        Intrinsics.checkNotNullParameter(v11, "v");
        m66961g();
    }
}
