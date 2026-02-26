package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p557rj.C20837m;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductWaterfallCard;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sizeInPixels", "", "setPhotoViewSizeInPixels", "(I)V", "Lrj/m;", "a", "Lrj/m;", "binding", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductWaterfallPhotoView;", "getProductPhotoView", "()Lcom/aliexpress/aer/kernel/design/constructor/product/ProductWaterfallPhotoView;", "productPhotoView", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductDescriptionView;", "getProductDescriptionView", "()Lcom/aliexpress/aer/kernel/design/constructor/product/ProductDescriptionView;", "productDescriptionView", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProductWaterfallCard extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C20837m binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductWaterfallCard(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20837m c20837mM66715b = C20837m.m66715b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20837mM66715b, "inflate(...)");
        this.binding = c20837mM66715b;
        setOrientation(1);
    }

    @NotNull
    public final ProductDescriptionView getProductDescriptionView() {
        ProductDescriptionView productDescription = this.binding.f61667b;
        Intrinsics.checkNotNullExpressionValue(productDescription, "productDescription");
        return productDescription;
    }

    @NotNull
    public final ProductWaterfallPhotoView getProductPhotoView() {
        ProductWaterfallPhotoView productPhoto = this.binding.f61668c;
        Intrinsics.checkNotNullExpressionValue(productPhoto, "productPhoto");
        return productPhoto;
    }

    public final void setPhotoViewSizeInPixels(int sizeInPixels) {
        getProductPhotoView().getImageContainer().getLayoutParams().width = sizeInPixels;
        getProductPhotoView().getImageContainer().getLayoutParams().height = sizeInPixels;
        requestLayout();
    }
}
