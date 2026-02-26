package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.aliexpress.aer.kernel.design.constructor.product.AerPriceView;
import com.aliexpress.aer.kernel.design.constructor.product.ProductPriceTagsView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.l */
/* loaded from: classes4.dex */
public final class C20836l implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61654a;

    /* renamed from: b */
    public final TextView f61655b;

    /* renamed from: c */
    public final ImageView f61656c;

    /* renamed from: d */
    public final ProductPriceTagsView f61657d;

    /* renamed from: e */
    public final AerPriceView f61658e;

    /* renamed from: f */
    public final TextView f61659f;

    /* renamed from: g */
    public final TextView f61660g;

    /* renamed from: h */
    public final TextView f61661h;

    /* renamed from: i */
    public final View f61662i;

    /* renamed from: j */
    public final View f61663j;

    /* renamed from: k */
    public final Group f61664k;

    /* renamed from: l */
    public final TextView f61665l;

    public C20836l(View view, TextView textView, ImageView imageView, ProductPriceTagsView productPriceTagsView, AerPriceView aerPriceView, TextView textView2, TextView textView3, TextView textView4, View view2, View view3, Group group, TextView textView5) {
        this.f61654a = view;
        this.f61655b = textView;
        this.f61656c = imageView;
        this.f61657d = productPriceTagsView;
        this.f61658e = aerPriceView;
        this.f61659f = textView2;
        this.f61660g = textView3;
        this.f61661h = textView4;
        this.f61662i = view2;
        this.f61663j = view3;
        this.f61664k = group;
        this.f61665l = textView5;
    }

    /* renamed from: a */
    public static C20836l m66712a(View view) {
        View viewM56959a;
        View viewM56959a2;
        int i11 = AbstractC17782f.f52935w;
        TextView textView = (TextView) AbstractC17430b.m56959a(view, i11);
        if (textView != null) {
            i11 = AbstractC17782f.f52904g0;
            ImageView imageView = (ImageView) AbstractC17430b.m56959a(view, i11);
            if (imageView != null) {
                i11 = AbstractC17782f.f52908i0;
                ProductPriceTagsView productPriceTagsView = (ProductPriceTagsView) AbstractC17430b.m56959a(view, i11);
                if (productPriceTagsView != null) {
                    i11 = AbstractC17782f.f52912k0;
                    AerPriceView aerPriceView = (AerPriceView) AbstractC17430b.m56959a(view, i11);
                    if (aerPriceView != null) {
                        i11 = AbstractC17782f.f52928s0;
                        TextView textView2 = (TextView) AbstractC17430b.m56959a(view, i11);
                        if (textView2 != null) {
                            i11 = AbstractC17782f.f52852A0;
                            TextView textView3 = (TextView) AbstractC17430b.m56959a(view, i11);
                            if (textView3 != null) {
                                i11 = AbstractC17782f.f52854B0;
                                TextView textView4 = (TextView) AbstractC17430b.m56959a(view, i11);
                                if (textView4 != null && (viewM56959a = AbstractC17430b.m56959a(view, (i11 = AbstractC17782f.f52868I0))) != null && (viewM56959a2 = AbstractC17430b.m56959a(view, (i11 = AbstractC17782f.f52870J0))) != null) {
                                    i11 = AbstractC17782f.f52872K0;
                                    Group group = (Group) AbstractC17430b.m56959a(view, i11);
                                    if (group != null) {
                                        i11 = AbstractC17782f.f52874L0;
                                        TextView textView5 = (TextView) AbstractC17430b.m56959a(view, i11);
                                        if (textView5 != null) {
                                            return new C20836l(view, textView, imageView, productPriceTagsView, aerPriceView, textView2, textView3, textView4, viewM56959a, viewM56959a2, group, textView5);
                                        }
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
    public static C20836l m66713b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52970w, viewGroup);
        return m66712a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61654a;
    }
}
