package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.input.AerInput;
import com.google.android.flexbox.FlexboxLayout;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.f */
/* loaded from: classes4.dex */
public final class C20830f implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61628a;

    /* renamed from: b */
    public final AerInput f61629b;

    /* renamed from: c */
    public final AerInput f61630c;

    /* renamed from: d */
    public final TextView f61631d;

    /* renamed from: e */
    public final FlexboxLayout f61632e;

    /* renamed from: f */
    public final TextView f61633f;

    public C20830f(View view, AerInput aerInput, AerInput aerInput2, TextView textView, FlexboxLayout flexboxLayout, TextView textView2) {
        this.f61628a = view;
        this.f61629b = aerInput;
        this.f61630c = aerInput2;
        this.f61631d = textView;
        this.f61632e = flexboxLayout;
        this.f61633f = textView2;
    }

    /* renamed from: a */
    public static C20830f m66697a(View view) {
        int i11 = AbstractC17782f.f52869J;
        AerInput aerInput = (AerInput) AbstractC17430b.m56959a(view, i11);
        if (aerInput != null) {
            i11 = AbstractC17782f.f52871K;
            AerInput aerInput2 = (AerInput) AbstractC17430b.m56959a(view, i11);
            if (aerInput2 != null) {
                i11 = AbstractC17782f.f52873L;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC17782f.f52875M;
                    FlexboxLayout flexboxLayout = (FlexboxLayout) AbstractC17430b.m56959a(view, i11);
                    if (flexboxLayout != null) {
                        i11 = AbstractC17782f.f52877N;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C20830f(view, aerInput, aerInput2, textView, flexboxLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20830f m66698b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52961n, viewGroup);
        return m66697a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61628a;
    }
}
