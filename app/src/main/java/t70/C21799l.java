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

/* renamed from: t70.l */
/* loaded from: classes4.dex */
public final class C21799l implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f64291a;

    /* renamed from: b */
    public final ImageView f64292b;

    /* renamed from: c */
    public final ImageView f64293c;

    /* renamed from: d */
    public final TextView f64294d;

    /* renamed from: e */
    public final TextView f64295e;

    /* renamed from: f */
    public final TextView f64296f;

    public C21799l(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f64291a = linearLayout;
        this.f64292b = imageView;
        this.f64293c = imageView2;
        this.f64294d = textView;
        this.f64295e = textView2;
        this.f64296f = textView3;
    }

    /* renamed from: a */
    public static C21799l m69692a(View view) {
        int i11 = AbstractC21460b.f63614j0;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC21460b.f63616k0;
            ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView2 != null) {
                i11 = AbstractC21460b.f63626p0;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    i11 = AbstractC21460b.f63628q0;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        i11 = AbstractC21460b.f63632s0;
                        TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView3 != null) {
                            return new C21799l((LinearLayout) view, imageView, imageView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21799l m69693c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63653l, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69692a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f64291a;
    }
}
