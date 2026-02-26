package com.google.android.material.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k20.AbstractC17651a;
import p007a3.C0105y;
import p007a3.InterfaceC0082b0;

/* loaded from: classes5.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: m */
    public static final int f32951m = AbstractC17644l.f51242s;

    /* renamed from: d */
    public final AccessibilityManager f32952d;

    /* renamed from: e */
    public BottomSheetBehavior f32953e;

    /* renamed from: f */
    public boolean f32954f;

    /* renamed from: g */
    public boolean f32955g;

    /* renamed from: h */
    public boolean f32956h;

    /* renamed from: i */
    public final String f32957i;

    /* renamed from: j */
    public final String f32958j;

    /* renamed from: k */
    public final String f32959k;

    /* renamed from: l */
    public final BottomSheetBehavior.AbstractC10821g f32960l;

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$a */
    public class C10823a extends BottomSheetBehavior.AbstractC10821g {
        public C10823a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View view, float f11) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View view, int i11) {
            BottomSheetDragHandleView.this.m38233j(i11);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.BottomSheetDragHandleView$b */
    public class C10824b extends C1665a {
        public C10824b() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: h */
        public void mo7532h(View view, AccessibilityEvent accessibilityEvent) {
            super.mo7532h(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                BottomSheetDragHandleView.this.m38231g();
            }
        }
    }

    public BottomSheetDragHandleView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, f32951m), attributeSet, i11);
        this.f32957i = getResources().getString(AbstractC17643k.f51180b);
        this.f32958j = getResources().getString(AbstractC17643k.f51179a);
        this.f32959k = getResources().getString(AbstractC17643k.f51182d);
        this.f32960l = new C10823a();
        this.f32952d = (AccessibilityManager) getContext().getSystemService("accessibility");
        m38234k();
        ViewCompat.m7196A0(this, new C10824b());
    }

    /* renamed from: i */
    public static View m38229i(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    private void setBottomSheetBehavior(@Nullable BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior bottomSheetBehavior2 = this.f32953e;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.m38161F0(this.f32960l);
            this.f32953e.m38165K0(null);
        }
        this.f32953e = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.m38165K0(this);
            m38233j(this.f32953e.m38212u0());
            this.f32953e.m38184c0(this.f32960l);
        }
        m38234k();
    }

    /* renamed from: f */
    public final void m38230f(String str) {
        if (this.f32952d == null) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
        accessibilityEventObtain.getText().add(str);
        this.f32952d.sendAccessibilityEvent(accessibilityEventObtain);
    }

    /* renamed from: g */
    public final boolean m38231g() {
        boolean z11 = false;
        if (!this.f32955g) {
            return false;
        }
        m38230f(this.f32959k);
        if (!this.f32953e.m38217z0() && !this.f32953e.m38191f1()) {
            z11 = true;
        }
        int iM38212u0 = this.f32953e.m38212u0();
        int i11 = 6;
        if (iM38212u0 == 4) {
            if (!z11) {
                i11 = 3;
            }
        } else if (iM38212u0 != 3) {
            i11 = this.f32956h ? 3 : 4;
        } else if (!z11) {
            i11 = 4;
        }
        this.f32953e.m38180Z0(i11);
        return true;
    }

    /* renamed from: h */
    public final BottomSheetBehavior m38232h() {
        View viewM38229i = this;
        while (true) {
            viewM38229i = m38229i(viewM38229i);
            if (viewM38229i == null) {
                return null;
            }
            ViewGroup.LayoutParams layoutParams = viewM38229i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C1502e) {
                CoordinatorLayout.AbstractC1500c abstractC1500cM6560f = ((CoordinatorLayout.C1502e) layoutParams).m6560f();
                if (abstractC1500cM6560f instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) abstractC1500cM6560f;
                }
            }
        }
    }

    /* renamed from: j */
    public final void m38233j(int i11) {
        if (i11 == 4) {
            this.f32956h = true;
        } else if (i11 == 3) {
            this.f32956h = false;
        }
        ViewCompat.m7294u0(this, C0105y.a.f179i, this.f32956h ? this.f32957i : this.f32958j, new InterfaceC0082b0() { // from class: o10.a
            @Override // p007a3.InterfaceC0082b0
            /* renamed from: a */
            public final boolean mo229a(View view, InterfaceC0082b0.a aVar) {
                return this.f57455a.m38231g();
            }
        });
    }

    /* renamed from: k */
    public final void m38234k() {
        this.f32955g = this.f32954f && this.f32953e != null;
        ViewCompat.m7220M0(this, this.f32953e == null ? 2 : 1);
        setClickable(this.f32955g);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z11) {
        this.f32954f = z11;
        m38234k();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setBottomSheetBehavior(m38232h());
        AccessibilityManager accessibilityManager = this.f32952d;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.f32952d.isEnabled());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.f32952d;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super.onDetachedFromWindow();
    }
}
