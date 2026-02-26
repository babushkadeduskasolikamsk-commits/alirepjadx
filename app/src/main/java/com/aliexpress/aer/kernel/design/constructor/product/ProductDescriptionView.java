package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.aliexpress.aer.kernel.design.constructor.product.ProductDescriptionView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p557rj.C20836l;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010%\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b$\u0010\u001aR\u0011\u0010'\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b&\u0010\u001aR\u0011\u0010)\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b(\u0010\u001aR\u0011\u0010-\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0011\u00101\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b2\u0010\u001a¨\u00064"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductDescriptionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "D", "()V", "Landroidx/constraintlayout/widget/a;", "constraintSet", "id", "C", "(Landroidx/constraintlayout/widget/a;I)V", "Lrj/l;", "x", "Lrj/l;", "getBinding", "()Lrj/l;", "binding", "Landroid/widget/TextView;", "getTitleTextView", "()Landroid/widget/TextView;", "titleTextView", "Lcom/aliexpress/aer/kernel/design/constructor/product/AerPriceView;", "getProductPriceView", "()Lcom/aliexpress/aer/kernel/design/constructor/product/AerPriceView;", "productPriceView", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductPriceTagsView;", "getPriceTagsView", "()Lcom/aliexpress/aer/kernel/design/constructor/product/ProductPriceTagsView;", "priceTagsView", "getDeliveryTextView", "deliveryTextView", "getRatingTextView", "ratingTextView", "getSellingPointTextView", "sellingPointTextView", "Landroid/widget/ImageView;", "getMenuImageView", "()Landroid/widget/ImageView;", "menuImageView", "Landroidx/constraintlayout/widget/Group;", "getProductTitleGroup", "()Landroidx/constraintlayout/widget/Group;", "productTitleGroup", "getShipmentTextView", "shipmentTextView", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProductDescriptionView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C20836l binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductDescriptionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: B */
    public static final void m22475B(ProductDescriptionView productDescriptionView) {
        productDescriptionView.m22477D();
    }

    /* renamed from: C */
    public final void m22476C(C1496a constraintSet, int id2) {
        constraintSet.m6447l(getMenuImageView().getId(), 3, id2, 3);
        constraintSet.m6447l(getMenuImageView().getId(), 4, id2, 4);
    }

    /* renamed from: D */
    public final void m22477D() {
        C1496a c1496a = new C1496a();
        c1496a.m6445j(this);
        C20836l c20836l = this.binding;
        CharSequence text = getShipmentTextView().getText();
        if (text == null || StringsKt.isBlank(text)) {
            CharSequence text2 = c20836l.f61660g.getText();
            if (text2 == null || StringsKt.isBlank(text2)) {
                CharSequence text3 = c20836l.f61655b.getText();
                if (text3 != null && !StringsKt.isBlank(text3)) {
                    m22476C(c1496a, c20836l.f61655b.getId());
                } else if (c20836l.f61657d.getChildCount() > 0) {
                    m22476C(c1496a, c20836l.f61657d.getId());
                } else {
                    m22476C(c1496a, c20836l.f61658e.getId());
                }
            } else {
                m22476C(c1496a, c20836l.f61660g.getId());
            }
        } else {
            m22476C(c1496a, getShipmentTextView().getId());
        }
        c1496a.m6439d(this);
    }

    @NotNull
    public final C20836l getBinding() {
        return this.binding;
    }

    @NotNull
    public final TextView getDeliveryTextView() {
        TextView deliveryText = this.binding.f61655b;
        Intrinsics.checkNotNullExpressionValue(deliveryText, "deliveryText");
        return deliveryText;
    }

    @NotNull
    public final ImageView getMenuImageView() {
        ImageView menuIcon = this.binding.f61656c;
        Intrinsics.checkNotNullExpressionValue(menuIcon, "menuIcon");
        return menuIcon;
    }

    @NotNull
    public final ProductPriceTagsView getPriceTagsView() {
        ProductPriceTagsView priceTagContainer = this.binding.f61657d;
        Intrinsics.checkNotNullExpressionValue(priceTagContainer, "priceTagContainer");
        return priceTagContainer;
    }

    @NotNull
    public final AerPriceView getProductPriceView() {
        AerPriceView priceView = this.binding.f61658e;
        Intrinsics.checkNotNullExpressionValue(priceView, "priceView");
        return priceView;
    }

    @NotNull
    public final Group getProductTitleGroup() {
        Group titleGroup = this.binding.f61664k;
        Intrinsics.checkNotNullExpressionValue(titleGroup, "titleGroup");
        return titleGroup;
    }

    @NotNull
    public final TextView getRatingTextView() {
        TextView ratingText = this.binding.f61659f;
        Intrinsics.checkNotNullExpressionValue(ratingText, "ratingText");
        return ratingText;
    }

    @NotNull
    public final TextView getSellingPointTextView() {
        TextView sellingPointText = this.binding.f61660g;
        Intrinsics.checkNotNullExpressionValue(sellingPointText, "sellingPointText");
        return sellingPointText;
    }

    @NotNull
    public final TextView getShipmentTextView() {
        TextView shipmentText = this.binding.f61661h;
        Intrinsics.checkNotNullExpressionValue(shipmentText, "shipmentText");
        return shipmentText;
    }

    @NotNull
    public final TextView getTitleTextView() {
        TextView titleText = this.binding.f61665l;
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
        return titleText;
    }

    public /* synthetic */ ProductDescriptionView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductDescriptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20836l c20836lM66713b = C20836l.m66713b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20836lM66713b, "inflate(...)");
        this.binding = c20836lM66713b;
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: pj.a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ProductDescriptionView.m22475B(this.f59510a);
            }
        });
    }
}
