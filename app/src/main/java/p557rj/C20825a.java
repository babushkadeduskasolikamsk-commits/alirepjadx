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

/* renamed from: rj.a */
/* loaded from: classes4.dex */
public final class C20825a implements InterfaceC17429a {

    /* renamed from: a */
    public final FlexboxLayout f61603a;

    /* renamed from: b */
    public final TextView f61604b;

    /* renamed from: c */
    public final TextView f61605c;

    /* renamed from: d */
    public final TextView f61606d;

    public C20825a(FlexboxLayout flexboxLayout, TextView textView, TextView textView2, TextView textView3) {
        this.f61603a = flexboxLayout;
        this.f61604b = textView;
        this.f61605c = textView2;
        this.f61606d = textView3;
    }

    /* renamed from: a */
    public static C20825a m66684a(View view) {
        int i11 = AbstractC17782f.f52906h0;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC17782f.f52910j0;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC17782f.f52914l0;
                TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView3 != null) {
                    return new C20825a((FlexboxLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20825a m66685c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52952e, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66684a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FlexboxLayout getRoot() {
        return this.f61603a;
    }
}
