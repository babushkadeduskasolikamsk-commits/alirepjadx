package p434nm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import mm.AbstractC19195b;
import mm.AbstractC19196c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nm.d */
/* loaded from: classes4.dex */
public final class C19486d implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57145a;

    /* renamed from: b */
    public final SwitchCompat f57146b;

    /* renamed from: c */
    public final AppCompatTextView f57147c;

    /* renamed from: d */
    public final AppCompatTextView f57148d;

    public C19486d(ConstraintLayout constraintLayout, SwitchCompat switchCompat, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        this.f57145a = constraintLayout;
        this.f57146b = switchCompat;
        this.f57147c = appCompatTextView;
        this.f57148d = appCompatTextView2;
    }

    /* renamed from: a */
    public static C19486d m62443a(View view) {
        int i11 = AbstractC19195b.f55992l;
        SwitchCompat switchCompat = (SwitchCompat) AbstractC17430b.m56959a(view, i11);
        if (switchCompat != null) {
            i11 = AbstractC19195b.f55993m;
            AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
            if (appCompatTextView != null) {
                i11 = AbstractC19195b.f55994n;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView2 != null) {
                    return new C19486d((ConstraintLayout) view, switchCompat, appCompatTextView, appCompatTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19486d m62444c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19196c.f56000d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62443a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57145a;
    }
}
