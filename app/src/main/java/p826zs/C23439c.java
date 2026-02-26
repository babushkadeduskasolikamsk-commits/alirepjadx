package p826zs;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p756xs.AbstractC23035a;
import p756xs.AbstractC23036b;

/* renamed from: zs.c */
/* loaded from: classes4.dex */
public final class C23439c implements InterfaceC17429a {

    /* renamed from: a */
    public final ConstraintLayout f69863a;

    /* renamed from: b */
    public final LinearLayout f69864b;

    /* renamed from: c */
    public final AerTopNavigationBar f69865c;

    public C23439c(ConstraintLayout constraintLayout, LinearLayout linearLayout, AerTopNavigationBar aerTopNavigationBar) {
        this.f69863a = constraintLayout;
        this.f69864b = linearLayout;
        this.f69865c = aerTopNavigationBar;
    }

    /* renamed from: a */
    public static C23439c m74187a(View view) {
        int i11 = AbstractC23035a.f68386j;
        LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
        if (linearLayout != null) {
            i11 = AbstractC23035a.f68391o;
            AerTopNavigationBar aerTopNavigationBar = (AerTopNavigationBar) AbstractC17430b.m56959a(view, i11);
            if (aerTopNavigationBar != null) {
                return new C23439c((ConstraintLayout) view, linearLayout, aerTopNavigationBar);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C23439c m74188c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC23036b.f68397d, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m74187a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f69863a;
    }
}
