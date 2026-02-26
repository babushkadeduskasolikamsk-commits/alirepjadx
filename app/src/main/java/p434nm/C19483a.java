package p434nm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import mm.AbstractC19196c;
import p321j4.InterfaceC17429a;

/* renamed from: nm.a */
/* loaded from: classes4.dex */
public final class C19483a implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57130a;

    /* renamed from: b */
    public final ConstraintLayout f57131b;

    public C19483a(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f57130a = constraintLayout;
        this.f57131b = constraintLayout2;
    }

    /* renamed from: a */
    public static C19483a m62434a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new C19483a(constraintLayout, constraintLayout);
    }

    /* renamed from: c */
    public static C19483a m62435c(LayoutInflater layoutInflater) {
        return m62436d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C19483a m62436d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19196c.f55997a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62434a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57130a;
    }
}
