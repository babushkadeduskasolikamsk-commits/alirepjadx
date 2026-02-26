package t90;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import fusion.p228ds.structure.atoms.ShimmerShape;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: t90.c */
/* loaded from: classes3.dex */
public final class ViewOnLayoutChangeListenerC21822c implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final View f64834a;

    /* renamed from: b */
    public final Rect f64835b;

    /* renamed from: c */
    public final C21821b f64836c;

    public ViewOnLayoutChangeListenerC21822c(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f64834a = view;
        this.f64835b = new Rect();
        this.f64836c = new C21821b();
        view.addOnLayoutChangeListener(this);
        if (view.isLaidOut()) {
            m69736e();
        }
    }

    /* renamed from: a */
    public final void m69732a(Rect rect) {
        rect.set(0, 0, 0, 0);
        View view = this.f64834a;
        View view2 = null;
        while (view != null) {
            rect.offset(-view.getLeft(), -view.getTop());
            Object parent = view.getParent();
            View view3 = parent instanceof View ? (View) parent : null;
            view2 = view;
            view = view3;
        }
        if (view2 != null) {
            rect.right = rect.left + view2.getWidth();
            rect.bottom = rect.top + view2.getHeight();
        }
    }

    /* renamed from: b */
    public final C21821b m69733b() {
        return this.f64836c;
    }

    /* renamed from: c */
    public final void m69734c(int i11) {
        this.f64836c.setColor(i11);
    }

    /* renamed from: d */
    public final void m69735d(ShimmerShape value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f64836c.setShape(value);
    }

    /* renamed from: e */
    public final void m69736e() {
        m69732a(this.f64835b);
        C21821b c21821b = this.f64836c;
        Context context = this.f64834a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c21821b.m69724e(context, this.f64835b);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View v11, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        Intrinsics.checkNotNullParameter(v11, "v");
        m69736e();
    }
}
