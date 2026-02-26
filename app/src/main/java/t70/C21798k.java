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

/* renamed from: t70.k */
/* loaded from: classes4.dex */
public final class C21798k implements InterfaceC17429a {

    /* renamed from: a */
    public final View f64287a;

    /* renamed from: b */
    public final ImageView f64288b;

    /* renamed from: c */
    public final LinearLayout f64289c;

    /* renamed from: d */
    public final TextView f64290d;

    public C21798k(View view, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        this.f64287a = view;
        this.f64288b = imageView;
        this.f64289c = linearLayout;
        this.f64290d = textView;
    }

    /* renamed from: a */
    public static C21798k m69690a(View view) {
        int i11 = AbstractC21460b.f63597b;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC21460b.f63611i;
            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
            if (linearLayout != null) {
                i11 = AbstractC21460b.f63615k;
                TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                if (textView != null) {
                    return new C21798k(view, imageView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C21798k m69691b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC21461c.f63652k, viewGroup);
        return m69690a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f64287a;
    }
}
