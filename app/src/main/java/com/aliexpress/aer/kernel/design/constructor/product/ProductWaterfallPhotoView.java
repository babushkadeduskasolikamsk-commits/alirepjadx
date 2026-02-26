package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.aliexpress.aer.kernel.design.loyalty.LoyaltyBadgeView;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17779c;
import p365kj.AbstractC17783g;
import p557rj.C20838n;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductWaterfallPhotoView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lrj/n;", "x", "Lrj/n;", "binding", "Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "getProductImageView", "()Lcom/alibaba/aliexpress/painter/widget/RemoteImageView;", "productImageView", "Lcom/aliexpress/aer/kernel/design/loyalty/LoyaltyBadgeView;", "getTopRightTagView", "()Lcom/aliexpress/aer/kernel/design/loyalty/LoyaltyBadgeView;", "topRightTagView", "getBottomRightImageView", "bottomRightImageView", "Landroid/widget/TextView;", "getAdBadgeTextView", "()Landroid/widget/TextView;", "adBadgeTextView", "Landroid/widget/FrameLayout;", "getImageContainer", "()Landroid/widget/FrameLayout;", "imageContainer", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProductWaterfallPhotoView extends ConstraintLayout {

    /* renamed from: x, reason: from kotlin metadata */
    public final C20838n binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductWaterfallPhotoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final TextView getAdBadgeTextView() {
        TextView adBadge = this.binding.f61670b;
        Intrinsics.checkNotNullExpressionValue(adBadge, "adBadge");
        return adBadge;
    }

    @NotNull
    public final RemoteImageView getBottomRightImageView() {
        RemoteImageView bottomRightImage = this.binding.f61671c;
        Intrinsics.checkNotNullExpressionValue(bottomRightImage, "bottomRightImage");
        return bottomRightImage;
    }

    @NotNull
    public final FrameLayout getImageContainer() {
        FrameLayout productImageContainer = this.binding.f61673e;
        Intrinsics.checkNotNullExpressionValue(productImageContainer, "productImageContainer");
        return productImageContainer;
    }

    @NotNull
    public final RemoteImageView getProductImageView() {
        RemoteImageView productImage = this.binding.f61672d;
        Intrinsics.checkNotNullExpressionValue(productImage, "productImage");
        return productImage;
    }

    @NotNull
    public final LoyaltyBadgeView getTopRightTagView() {
        LoyaltyBadgeView topRightTag = this.binding.f61675g;
        Intrinsics.checkNotNullExpressionValue(topRightTag, "topRightTag");
        return topRightTag;
    }

    public /* synthetic */ ProductWaterfallPhotoView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ProductWaterfallPhotoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20838n c20838nM66717b = C20838n.m66717b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20838nM66717b, "inflate(...)");
        this.binding = c20838nM66717b;
        LayoutInflater.from(context).inflate(AbstractC17783g.f52973z, (ViewGroup) this, true);
        LoyaltyBadgeView topRightTagView = getTopRightTagView();
        topRightTagView.setTextColor(ContextCompat.m6900d(context, AbstractC17779c.f52798j));
        topRightTagView.setIconVisibility(8);
        getProductImageView().setClipToOutline(true);
    }
}
