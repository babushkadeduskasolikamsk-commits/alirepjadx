package androidx.appcompat.widget;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC1675e0;
import androidx.core.view.ViewCompat;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: androidx.appcompat.widget.w0 */
/* loaded from: classes3.dex */
public class ViewOnLongClickListenerC0679w0 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* renamed from: k */
    public static ViewOnLongClickListenerC0679w0 f2495k;

    /* renamed from: l */
    public static ViewOnLongClickListenerC0679w0 f2496l;

    /* renamed from: a */
    public final View f2497a;

    /* renamed from: b */
    public final CharSequence f2498b;

    /* renamed from: c */
    public final int f2499c;

    /* renamed from: d */
    public final Runnable f2500d = new Runnable() { // from class: androidx.appcompat.widget.u0
        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            this.f2493a.m2487h(false);
        }
    };

    /* renamed from: e */
    public final Runnable f2501e = new Runnable() { // from class: androidx.appcompat.widget.v0
        @Override // java.lang.Runnable
        public final void run() {
            this.f2494a.m2485d();
        }
    };

    /* renamed from: f */
    public int f2502f;

    /* renamed from: g */
    public int f2503g;

    /* renamed from: h */
    public C0681x0 f2504h;

    /* renamed from: i */
    public boolean f2505i;

    /* renamed from: j */
    public boolean f2506j;

    public ViewOnLongClickListenerC0679w0(View view, CharSequence charSequence) {
        this.f2497a = view;
        this.f2498b = charSequence;
        this.f2499c = AbstractC1675e0.m7575d(ViewConfiguration.get(view.getContext()));
        m2484c();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    /* renamed from: f */
    public static void m2481f(ViewOnLongClickListenerC0679w0 viewOnLongClickListenerC0679w0) {
        ViewOnLongClickListenerC0679w0 viewOnLongClickListenerC0679w02 = f2495k;
        if (viewOnLongClickListenerC0679w02 != null) {
            viewOnLongClickListenerC0679w02.m2483b();
        }
        f2495k = viewOnLongClickListenerC0679w0;
        if (viewOnLongClickListenerC0679w0 != null) {
            viewOnLongClickListenerC0679w0.m2486e();
        }
    }

    /* renamed from: g */
    public static void m2482g(View view, CharSequence charSequence) {
        ViewOnLongClickListenerC0679w0 viewOnLongClickListenerC0679w0 = f2495k;
        if (viewOnLongClickListenerC0679w0 != null && viewOnLongClickListenerC0679w0.f2497a == view) {
            m2481f(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC0679w0(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC0679w0 viewOnLongClickListenerC0679w02 = f2496l;
        if (viewOnLongClickListenerC0679w02 != null && viewOnLongClickListenerC0679w02.f2497a == view) {
            viewOnLongClickListenerC0679w02.m2485d();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: b */
    public final void m2483b() {
        this.f2497a.removeCallbacks(this.f2500d);
    }

    /* renamed from: c */
    public final void m2484c() {
        this.f2506j = true;
    }

    /* renamed from: d */
    public void m2485d() {
        if (f2496l == this) {
            f2496l = null;
            C0681x0 c0681x0 = this.f2504h;
            if (c0681x0 != null) {
                c0681x0.m2492c();
                this.f2504h = null;
                m2484c();
                this.f2497a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f2495k == this) {
            m2481f(null);
        }
        this.f2497a.removeCallbacks(this.f2501e);
    }

    /* renamed from: e */
    public final void m2486e() {
        this.f2497a.postDelayed(this.f2500d, ViewConfiguration.getLongPressTimeout());
    }

    /* renamed from: h */
    public void m2487h(boolean z11) throws Resources.NotFoundException {
        long longPressTimeout;
        long j11;
        long j12;
        if (this.f2497a.isAttachedToWindow()) {
            m2481f(null);
            ViewOnLongClickListenerC0679w0 viewOnLongClickListenerC0679w0 = f2496l;
            if (viewOnLongClickListenerC0679w0 != null) {
                viewOnLongClickListenerC0679w0.m2485d();
            }
            f2496l = this;
            this.f2505i = z11;
            C0681x0 c0681x0 = new C0681x0(this.f2497a.getContext());
            this.f2504h = c0681x0;
            c0681x0.m2494e(this.f2497a, this.f2502f, this.f2503g, this.f2505i, this.f2498b);
            this.f2497a.addOnAttachStateChangeListener(this);
            if (this.f2505i) {
                j12 = 2500;
            } else {
                if ((ViewCompat.m7235U(this.f2497a) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j11 = DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j11 = 15000;
                }
                j12 = j11 - longPressTimeout;
            }
            this.f2497a.removeCallbacks(this.f2501e);
            this.f2497a.postDelayed(this.f2501e, j12);
        }
    }

    /* renamed from: i */
    public final boolean m2488i(MotionEvent motionEvent) {
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        if (!this.f2506j && Math.abs(x11 - this.f2502f) <= this.f2499c && Math.abs(y11 - this.f2503g) <= this.f2499c) {
            return false;
        }
        this.f2502f = x11;
        this.f2503g = y11;
        this.f2506j = false;
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f2504h != null && this.f2505i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f2497a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                m2484c();
                m2485d();
            }
        } else if (this.f2497a.isEnabled() && this.f2504h == null && m2488i(motionEvent)) {
            m2481f(this);
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        this.f2502f = view.getWidth() / 2;
        this.f2503g = view.getHeight() / 2;
        m2487h(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        m2485d();
    }
}
