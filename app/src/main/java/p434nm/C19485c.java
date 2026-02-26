package p434nm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import mm.AbstractC19195b;
import mm.AbstractC19196c;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;

/* renamed from: nm.c */
/* loaded from: classes4.dex */
public final class C19485c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f57141a;

    /* renamed from: b */
    public final AppCompatTextView f57142b;

    /* renamed from: c */
    public final AerButton f57143c;

    /* renamed from: d */
    public final AppCompatTextView f57144d;

    public C19485c(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AerButton aerButton, AppCompatTextView appCompatTextView2) {
        this.f57141a = constraintLayout;
        this.f57142b = appCompatTextView;
        this.f57143c = aerButton;
        this.f57144d = appCompatTextView2;
    }

    /* renamed from: a */
    public static C19485c m62440a(View view) {
        int i11 = AbstractC19195b.f55986f;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
        if (appCompatTextView != null) {
            i11 = AbstractC19195b.f55987g;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC19195b.f55988h;
                AppCompatTextView appCompatTextView2 = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
                if (appCompatTextView2 != null) {
                    return new C19485c((ConstraintLayout) view, appCompatTextView, aerButton, appCompatTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C19485c m62441c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC19196c.f55999c, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m62440a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f57141a;
    }
}
