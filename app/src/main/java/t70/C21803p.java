package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.p */
/* loaded from: classes4.dex */
public final class C21803p implements InterfaceC17429a {

    /* renamed from: a */
    public final View f64321a;

    /* renamed from: b */
    public final ImageView f64322b;

    /* renamed from: c */
    public final TextView f64323c;

    public C21803p(View view, ImageView imageView, TextView textView) {
        this.f64321a = view;
        this.f64322b = imageView;
        this.f64323c = textView;
    }

    /* renamed from: a */
    public static C21803p m69703a(View view) {
        int i11 = AbstractC21460b.f63596a0;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC21460b.f63598b0;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                return new C21803p(view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C21803p m69704b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21461c.f63657p, viewGroup);
        return m69703a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f64321a;
    }
}
