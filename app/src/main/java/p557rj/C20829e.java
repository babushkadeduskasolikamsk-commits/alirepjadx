package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.e */
/* loaded from: classes4.dex */
public final class C20829e implements InterfaceC17429a {

    /* renamed from: a */
    public final FrameLayout f61625a;

    /* renamed from: b */
    public final TextView f61626b;

    /* renamed from: c */
    public final ImageView f61627c;

    public C20829e(FrameLayout frameLayout, TextView textView, ImageView imageView) {
        this.f61625a = frameLayout;
        this.f61626b = textView;
        this.f61627c = imageView;
    }

    /* renamed from: a */
    public static C20829e m66694a(View view) {
        int i11 = AbstractC17782f.f52933v;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC17782f.f52867I;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                return new C20829e((FrameLayout) view, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: c */
    public static C20829e m66695c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z11) {
        View viewInflate = layoutInflater.inflate(AbstractC17783g.f52960m, viewGroup, false);
        if (z11) {
            viewGroup.addView(viewInflate);
        }
        return m66694a(viewInflate);
    }

    @Override // p321j4.InterfaceC17429a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f61625a;
    }
}
