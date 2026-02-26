package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.o */
/* loaded from: classes4.dex */
public final class C20839o implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61676a;

    /* renamed from: b */
    public final ImageView f61677b;

    /* renamed from: c */
    public final View f61678c;

    /* renamed from: d */
    public final TextView f61679d;

    /* renamed from: e */
    public final ImageView f61680e;

    /* renamed from: f */
    public final TextView f61681f;

    /* renamed from: g */
    public final ImageView f61682g;

    /* renamed from: h */
    public final ImageView f61683h;

    /* renamed from: i */
    public final EditText f61684i;

    public C20839o(View view, ImageView imageView, View view2, TextView textView, ImageView imageView2, TextView textView2, ImageView imageView3, ImageView imageView4, EditText editText) {
        this.f61676a = view;
        this.f61677b = imageView;
        this.f61678c = view2;
        this.f61679d = textView;
        this.f61680e = imageView2;
        this.f61681f = textView2;
        this.f61682g = imageView3;
        this.f61683h = imageView4;
        this.f61684i = editText;
    }

    /* renamed from: a */
    public static C20839o m66718a(View view) {
        View viewM56959a;
        int i11 = AbstractC17782f.f52931u;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC17782f.f52889Y))) != null) {
            i11 = AbstractC17782f.f52890Z;
            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
            if (textView != null) {
                i11 = AbstractC17782f.f52892a0;
                ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                if (imageView2 != null) {
                    i11 = AbstractC17782f.f52930t0;
                    TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView2 != null) {
                        i11 = AbstractC17782f.f52934v0;
                        ImageView imageView3 = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView3 != null) {
                            i11 = AbstractC17782f.f52940y0;
                            ImageView imageView4 = (ImageView) AbstractC17430b.m56959a(view, i11);
                            if (imageView4 != null) {
                                i11 = AbstractC17782f.f52942z0;
                                EditText editText = (EditText) AbstractC17430b.m56959a(view, i11);
                                if (editText != null) {
                                    return new C20839o(view, imageView, viewM56959a, textView, imageView2, textView2, imageView3, imageView4, editText);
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
    public static C20839o m66719b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52943A, viewGroup);
        return m66718a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61676a;
    }
}
