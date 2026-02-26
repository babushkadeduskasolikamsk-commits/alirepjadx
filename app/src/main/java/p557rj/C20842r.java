package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.r */
/* loaded from: classes4.dex */
public final class C20842r implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61695a;

    /* renamed from: b */
    public final TextView f61696b;

    /* renamed from: c */
    public final C20840p f61697c;

    /* renamed from: d */
    public final TextView f61698d;

    public C20842r(View view, TextView textView, C20840p c20840p, TextView textView2) {
        this.f61695a = view;
        this.f61696b = textView;
        this.f61697c = c20840p;
        this.f61698d = textView2;
    }

    /* renamed from: a */
    public static C20842r m66725a(View view) {
        View viewM56959a;
        int i11 = AbstractC17782f.f52917n;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC17782f.f52939y))) != null) {
            C20840p c20840pM66720a = C20840p.m66720a(viewM56959a);
            int i12 = AbstractC17782f.f52861F;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i12);
            if (textView2 != null) {
                return new C20842r(view, textView, c20840pM66720a, textView2);
            }
            i11 = i12;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20842r m66726b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52945C, viewGroup);
        return m66725a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61695a;
    }
}
