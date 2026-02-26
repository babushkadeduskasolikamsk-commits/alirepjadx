package t70;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import s70.AbstractC21460b;
import s70.AbstractC21461c;

/* renamed from: t70.r */
/* loaded from: classes4.dex */
public final class C21805r implements InterfaceC17429a {

    /* renamed from: a */
    public final LinearLayout f64329a;

    /* renamed from: b */
    public final AppCompatTextView f64330b;

    /* renamed from: c */
    public final LinearLayout f64331c;

    /* renamed from: d */
    public final ImageView f64332d;

    /* renamed from: e */
    public final ImageView f64333e;

    public C21805r(LinearLayout linearLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2) {
        this.f64329a = linearLayout;
        this.f64330b = appCompatTextView;
        this.f64331c = linearLayout2;
        this.f64332d = imageView;
        this.f64333e = imageView2;
    }

    /* renamed from: a */
    public static C21805r m69708a(View view) {
        int i11 = AbstractC21460b.f63591W;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AbstractC17430b.m56959a(view, i11);
        if (appCompatTextView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i11 = AbstractC21460b.f63592X;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC21460b.f63593Y;
                ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView2 != null) {
                    return new C21805r(linearLayout, appCompatTextView, linearLayout, imageView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C21805r m69709c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC21461c.f63659r, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m69708a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.f64329a;
    }
}
