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

/* renamed from: t70.j */
/* loaded from: classes4.dex */
public final class C21797j implements InterfaceC17429a {

    /* renamed from: a */
    public final View f64278a;

    /* renamed from: b */
    public final LinearLayout f64279b;

    /* renamed from: c */
    public final TextView f64280c;

    /* renamed from: d */
    public final TextView f64281d;

    /* renamed from: e */
    public final LinearLayout f64282e;

    /* renamed from: f */
    public final LinearLayout f64283f;

    /* renamed from: g */
    public final LinearLayout f64284g;

    /* renamed from: h */
    public final View f64285h;

    /* renamed from: i */
    public final TextView f64286i;

    public C21797j(View view, LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, View view2, TextView textView3) {
        this.f64278a = view;
        this.f64279b = linearLayout;
        this.f64280c = textView;
        this.f64281d = textView2;
        this.f64282e = linearLayout2;
        this.f64283f = linearLayout3;
        this.f64284g = linearLayout4;
        this.f64285h = view2;
        this.f64286i = textView3;
    }

    /* renamed from: a */
    public static C21797j m69688a(View view) {
        View viewM56959a;
        int i11 = AbstractC21460b.f63595a;
        LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
        if (linearLayout != null) {
            i11 = AbstractC21460b.f63603e;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC21460b.f63605f;
                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView2 != null) {
                    i11 = AbstractC21460b.f63607g;
                    LinearLayout linearLayout2 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                    if (linearLayout2 != null) {
                        i11 = AbstractC21460b.f63609h;
                        LinearLayout linearLayout3 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                        if (linearLayout3 != null) {
                            i11 = AbstractC21460b.f63611i;
                            LinearLayout linearLayout4 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                            if (linearLayout4 != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC21460b.f63613j))) != null) {
                                i11 = AbstractC21460b.f63615k;
                                TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView3 != null) {
                                    return new C21797j(view, linearLayout, textView, textView2, linearLayout2, linearLayout3, linearLayout4, viewM56959a, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C21797j m69689b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21461c.f63651j, viewGroup);
        return m69688a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f64278a;
    }
}
