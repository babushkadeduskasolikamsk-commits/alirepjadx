package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.i */
/* loaded from: classes4.dex */
public final class C21796i implements InterfaceC17429a {

    /* renamed from: a */
    public final View f64270a;

    /* renamed from: b */
    public final TextView f64271b;

    /* renamed from: c */
    public final TextView f64272c;

    /* renamed from: d */
    public final TextView f64273d;

    /* renamed from: e */
    public final LinearLayout f64274e;

    /* renamed from: f */
    public final LinearLayout f64275f;

    /* renamed from: g */
    public final LinearLayout f64276g;

    /* renamed from: h */
    public final View f64277h;

    public C21796i(View view, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, View view2) {
        this.f64270a = view;
        this.f64271b = textView;
        this.f64272c = textView2;
        this.f64273d = textView3;
        this.f64274e = linearLayout;
        this.f64275f = linearLayout2;
        this.f64276g = linearLayout3;
        this.f64277h = view2;
    }

    /* renamed from: a */
    public static C21796i m69686a(View view) {
        View viewM56959a;
        int i11 = AbstractC21460b.f63599c;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC21460b.f63603e;
            TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView2 != null) {
                i11 = AbstractC21460b.f63605f;
                TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView3 != null) {
                    i11 = AbstractC21460b.f63607g;
                    LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                    if (linearLayout != null) {
                        i11 = AbstractC21460b.f63609h;
                        LinearLayout linearLayout2 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                        if (linearLayout2 != null) {
                            i11 = AbstractC21460b.f63573E;
                            LinearLayout linearLayout3 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                            if (linearLayout3 != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC21460b.f63588T))) != null) {
                                return new C21796i(view, textView, textView2, textView3, linearLayout, linearLayout2, linearLayout3, viewM56959a);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C21796i m69687b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21461c.f63650i, viewGroup);
        return m69686a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f64270a;
    }
}
