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

/* renamed from: t70.a */
/* loaded from: classes4.dex */
public final class C21788a implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f64226a;

    /* renamed from: b */
    public final ImageView f64227b;

    /* renamed from: c */
    public final LinearLayout f64228c;

    /* renamed from: d */
    public final TextView f64229d;

    public C21788a(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView) {
        this.f64226a = linearLayout;
        this.f64227b = imageView;
        this.f64228c = linearLayout2;
        this.f64229d = textView;
    }

    /* renamed from: a */
    public static C21788a m69662a(View view) {
        int i11 = AbstractC21460b.f63600c0;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i12 = AbstractC21460b.f63602d0;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i12);
            if (textView != null) {
                return new C21788a(linearLayout, imageView, linearLayout, textView);
            }
            i11 = i12;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21788a m69663c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63642a, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69662a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f64226a;
    }
}
