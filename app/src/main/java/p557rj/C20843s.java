package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.s */
/* loaded from: classes4.dex */
public final class C20843s implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61699a;

    /* renamed from: b */
    public final TextView f61700b;

    /* renamed from: c */
    public final FlexboxLayout f61701c;

    /* renamed from: d */
    public final TextView f61702d;

    public C20843s(View view, TextView textView, FlexboxLayout flexboxLayout, TextView textView2) {
        this.f61699a = view;
        this.f61700b = textView;
        this.f61701c = flexboxLayout;
        this.f61702d = textView2;
    }

    /* renamed from: a */
    public static C20843s m66727a(View view) {
        int i11 = AbstractC17782f.f52858D0;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC17782f.f52862F0;
            FlexboxLayout flexboxLayout = (FlexboxLayout) AbstractC17430b.m56959a(view, i11);
            if (flexboxLayout != null) {
                i11 = AbstractC17782f.f52874L0;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    return new C20843s(view, textView, flexboxLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20843s m66728b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52947E, viewGroup);
        return m66727a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61699a;
    }
}
