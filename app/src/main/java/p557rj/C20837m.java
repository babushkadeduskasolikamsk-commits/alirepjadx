package p557rj;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.kernel.design.constructor.product.ProductDescriptionView;
import com.aliexpress.aer.kernel.design.constructor.product.ProductWaterfallPhotoView;
import p321j4.AbstractC17430b;
import p321j4.InterfaceC17429a;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;

/* renamed from: rj.m */
/* loaded from: classes4.dex */
public final class C20837m implements InterfaceC17429a {

    /* renamed from: a */
    public final View f61666a;

    /* renamed from: b */
    public final ProductDescriptionView f61667b;

    /* renamed from: c */
    public final ProductWaterfallPhotoView f61668c;

    public C20837m(View view, ProductDescriptionView productDescriptionView, ProductWaterfallPhotoView productWaterfallPhotoView) {
        this.f61666a = view;
        this.f61667b = productDescriptionView;
        this.f61668c = productWaterfallPhotoView;
    }

    /* renamed from: a */
    public static C20837m m66714a(View view) {
        int i11 = AbstractC17782f.f52916m0;
        ProductDescriptionView productDescriptionView = (ProductDescriptionView) AbstractC17430b.m56959a(view, i11);
        if (productDescriptionView != null) {
            i11 = AbstractC17782f.f52924q0;
            ProductWaterfallPhotoView productWaterfallPhotoView = (ProductWaterfallPhotoView) AbstractC17430b.m56959a(view, i11);
            if (productWaterfallPhotoView != null) {
                return new C20837m(view, productDescriptionView, productWaterfallPhotoView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i11)));
    }

    /* renamed from: b */
    public static C20837m m66715b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(AbstractC17783g.f52972y, viewGroup);
        return m66714a(viewGroup);
    }

    @Override // p321j4.InterfaceC17429a
    public View getRoot() {
        return this.f61666a;
    }
}
