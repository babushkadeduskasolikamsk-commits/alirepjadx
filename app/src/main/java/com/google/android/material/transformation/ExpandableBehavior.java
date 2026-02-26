package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import java.util.List;
import x10.InterfaceC22875a;

@Deprecated
/* loaded from: classes5.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC1500c {

    /* renamed from: a */
    public int f34739a;

    /* renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    public class ViewTreeObserverOnPreDrawListenerC11119a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        public final /* synthetic */ View f34740a;

        /* renamed from: b */
        public final /* synthetic */ int f34741b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC22875a f34742c;

        public ViewTreeObserverOnPreDrawListenerC11119a(View view, int i11, InterfaceC22875a interfaceC22875a) {
            this.f34740a = view;
            this.f34741b = i11;
            this.f34742c = interfaceC22875a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f34740a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f34739a == this.f34741b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC22875a interfaceC22875a = this.f34742c;
                expandableBehavior.mo40362L((View) interfaceC22875a, this.f34740a, interfaceC22875a.mo38836a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f34739a = 0;
    }

    /* renamed from: J */
    public final boolean m40360J(boolean z11) {
        if (!z11) {
            return this.f34739a == 1;
        }
        int i11 = this.f34739a;
        return i11 == 0 || i11 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: K */
    public InterfaceC22875a m40361K(CoordinatorLayout coordinatorLayout, View view) {
        List listM6513r = coordinatorLayout.m6513r(view);
        int size = listM6513r.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) listM6513r.get(i11);
            if (mo6537i(coordinatorLayout, view, view2)) {
                return (InterfaceC22875a) view2;
            }
        }
        return null;
    }

    /* renamed from: L */
    public abstract boolean mo40362L(View view, View view2, boolean z11, boolean z12);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: i */
    public abstract boolean mo6537i(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: l */
    public boolean mo6540l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC22875a interfaceC22875a = (InterfaceC22875a) view2;
        if (!m40360J(interfaceC22875a.mo38836a())) {
            return false;
        }
        this.f34739a = interfaceC22875a.mo38836a() ? 1 : 2;
        return mo40362L((View) interfaceC22875a, view, interfaceC22875a.mo38836a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
    /* renamed from: p */
    public boolean mo6544p(CoordinatorLayout coordinatorLayout, View view, int i11) {
        InterfaceC22875a interfaceC22875aM40361K;
        if (ViewCompat.m7257d0(view) || (interfaceC22875aM40361K = m40361K(coordinatorLayout, view)) == null || !m40360J(interfaceC22875aM40361K.mo38836a())) {
            return false;
        }
        int i12 = interfaceC22875aM40361K.mo38836a() ? 1 : 2;
        this.f34739a = i12;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC11119a(view, i12, interfaceC22875aM40361K));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34739a = 0;
    }
}
