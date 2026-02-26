package a90;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import z80.AbstractC23371d;
import z80.AbstractC23372e;

/* renamed from: a90.a */
/* loaded from: classes4.dex */
public final class C0155a implements InterfaceC17429a {

    /* renamed from: a */
    public final View f332a;

    /* renamed from: b */
    public final FrameLayout f333b;

    /* renamed from: c */
    public final LinearLayout f334c;

    /* renamed from: d */
    public final LinearLayout f335d;

    /* renamed from: e */
    public final ImageView f336e;

    /* renamed from: f */
    public final ImageView f337f;

    /* renamed from: g */
    public final TextView f338g;

    /* renamed from: h */
    public final TextView f339h;

    /* renamed from: i */
    public final TextView f340i;

    public C0155a(View view, FrameLayout frameLayout, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f332a = view;
        this.f333b = frameLayout;
        this.f334c = linearLayout;
        this.f335d = linearLayout2;
        this.f336e = imageView;
        this.f337f = imageView2;
        this.f338g = textView;
        this.f339h = textView2;
        this.f340i = textView3;
    }

    /* renamed from: a */
    public static C0155a m490a(View view) {
        int i11 = AbstractC23371d.f69614a;
        FrameLayout frameLayout = (FrameLayout) AbstractC17430b.m56959a(view, i11);
        if (frameLayout != null) {
            i11 = AbstractC23371d.f69615b;
            LinearLayout linearLayout = (LinearLayout) AbstractC17430b.m56959a(view, i11);
            if (linearLayout != null) {
                i11 = AbstractC23371d.f69616c;
                LinearLayout linearLayout2 = (LinearLayout) AbstractC17430b.m56959a(view, i11);
                if (linearLayout2 != null) {
                    i11 = AbstractC23371d.f69617d;
                    ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
                    if (imageView != null) {
                        i11 = AbstractC23371d.f69618e;
                        ImageView imageView2 = (ImageView) AbstractC17430b.m56959a(view, i11);
                        if (imageView2 != null) {
                            i11 = AbstractC23371d.f69619f;
                            TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView != null) {
                                i11 = AbstractC23371d.f69620g;
                                TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView2 != null) {
                                    i11 = AbstractC23371d.f69621h;
                                    TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                                    if (textView3 != null) {
                                        return new C0155a(view, frameLayout, linearLayout, linearLayout2, imageView, imageView2, textView, textView2, textView3);
                                    }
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
    public static C0155a m491b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC23372e.f69622a, viewGroup);
        return m490a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f332a;
    }
}
