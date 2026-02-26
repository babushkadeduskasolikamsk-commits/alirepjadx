package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.m */
/* loaded from: classes4.dex */
public final class C21800m implements InterfaceC17429a {

    /* renamed from: a */
    public final View f64297a;

    /* renamed from: b */
    public final ImageView f64298b;

    /* renamed from: c */
    public final LinearLayout f64299c;

    /* renamed from: d */
    public final TextView f64300d;

    /* renamed from: e */
    public final TextView f64301e;

    public C21800m(View view, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.f64297a = view;
        this.f64298b = imageView;
        this.f64299c = linearLayout;
        this.f64300d = textView;
        this.f64301e = textView2;
    }

    /* renamed from: a */
    public static C21800m m69695a(View view) {
        int i11 = AbstractC21460b.f63597b;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC21460b.f63612i0;
            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
            if (linearLayout != null) {
                i11 = AbstractC21460b.f63634t0;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC21460b.f63636u0;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        return new C21800m(view, imageView, linearLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C21800m m69696b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21461c.f63654m, viewGroup);
        return m69695a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f64297a;
    }
}
