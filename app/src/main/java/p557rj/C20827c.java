package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.c */
/* loaded from: classes4.dex */
public final class C20827c implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61612a;

    /* renamed from: b */
    public final ImageView f61613b;

    /* renamed from: c */
    public final AerButton f61614c;

    /* renamed from: d */
    public final AerButton f61615d;

    /* renamed from: e */
    public final TextView f61616e;

    /* renamed from: f */
    public final TextView f61617f;

    public C20827c(View view, ImageView imageView, AerButton aerButton, AerButton aerButton2, TextView textView, TextView textView2) {
        this.f61612a = view;
        this.f61613b = imageView;
        this.f61614c = aerButton;
        this.f61615d = aerButton2;
        this.f61616e = textView;
        this.f61617f = textView2;
    }

    /* renamed from: a */
    public static C20827c m66690a(View view) {
        int i11 = AbstractC17782f.f52853B;
        ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
        if (imageView != null) {
            i11 = AbstractC17782f.f52855C;
            AerButton aerButton = (AerButton) AbstractC17430b.m56959a(view, i11);
            if (aerButton != null) {
                i11 = AbstractC17782f.f52857D;
                AerButton aerButton2 = (AerButton) AbstractC17430b.m56959a(view, i11);
                if (aerButton2 != null) {
                    i11 = AbstractC17782f.f52859E;
                    TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
                    if (textView != null) {
                        i11 = AbstractC17782f.f52863G;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            return new C20827c(view, imageView, aerButton, aerButton2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20827c m66691b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52958k, viewGroup);
        return m66690a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61612a;
    }
}
