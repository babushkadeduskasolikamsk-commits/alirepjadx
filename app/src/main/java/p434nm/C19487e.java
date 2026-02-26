package p434nm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import mm.AbstractC19195b;
import mm.AbstractC19196c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nm.e */
/* loaded from: classes4.dex */
public final class C19487e implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57149a;

    /* renamed from: b */
    public final AppCompatTextView f57150b;

    public C19487e(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        this.f57149a = constraintLayout;
        this.f57150b = appCompatTextView;
    }

    /* renamed from: a */
    public static C19487e m62446a(View view) {
        int i11 = AbstractC19195b.f55981a;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
        if (appCompatTextView != null) {
            return new C19487e((ConstraintLayout) view, appCompatTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19487e m62447c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19196c.f56001e, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62446a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57149a;
    }
}
