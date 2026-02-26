package eg;

import ag.AbstractC0215g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import p321j4.InterfaceC17429a;

/* renamed from: eg.a */
/* loaded from: classes4.dex */
public final class C14237a implements InterfaceC17429a {

    /* renamed from: a */
    public final FragmentContainerView f42057a;

    /* renamed from: b */
    public final FragmentContainerView f42058b;

    public C14237a(FragmentContainerView fragmentContainerView, FragmentContainerView fragmentContainerView2) {
        this.f42057a = fragmentContainerView;
        this.f42058b = fragmentContainerView2;
    }

    /* renamed from: a */
    public static C14237a m50296a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        FragmentContainerView fragmentContainerView = (FragmentContainerView) view;
        return new C14237a(fragmentContainerView, fragmentContainerView);
    }

    /* renamed from: c */
    public static C14237a m50297c(LayoutInflater layoutInflater) {
        return m50298d(layoutInflater, null, false);
    }

    /* renamed from: d */
    public static C14237a m50298d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC0215g.f519a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m50296a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FragmentContainerView getRoot() {
        return this.f42057a;
    }
}
