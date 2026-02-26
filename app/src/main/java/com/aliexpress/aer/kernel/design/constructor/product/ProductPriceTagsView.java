package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.aliexpress.aer.kernel.design.badge.BadgeView;
import com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17781e;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductPriceTagsView;", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductTagsView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "tagTitle", "", "setBigSaleTagState", "(Ljava/lang/String;)V", "setSubsidyInfo", "a", "b", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProductPriceTagsView extends ProductTagsView {

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductPriceTagsView$a */
    public final class C5586a implements ProductTagsView.InterfaceC5591a {

        /* renamed from: a */
        public final String f19091a;

        /* renamed from: b */
        public final /* synthetic */ ProductPriceTagsView f19092b;

        public C5586a(ProductPriceTagsView productPriceTagsView, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f19092b = productPriceTagsView;
            this.f19091a = text;
        }

        @Override // com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView.InterfaceC5591a
        /* renamed from: a */
        public View mo22478a() {
            Context context = this.f19092b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BadgeView badgeView = new BadgeView(context, null, 0, 0, 14, null);
            ProductPriceTagsView productPriceTagsView = this.f19092b;
            badgeView.m22426j();
            badgeView.setBackgroundResource(AbstractC17781e.f52830f);
            badgeView.setTextColor(-1);
            badgeView.setBackgroundColor(productPriceTagsView.getDefaultRedColor());
            BadgeView.m22419g(badgeView, null, this.f19091a, null, 5, null);
            return badgeView;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductPriceTagsView$b */
    public final class C5587b implements ProductTagsView.InterfaceC5591a {

        /* renamed from: a */
        public final String f19093a;

        /* renamed from: b */
        public final /* synthetic */ ProductPriceTagsView f19094b;

        public C5587b(ProductPriceTagsView productPriceTagsView, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f19094b = productPriceTagsView;
            this.f19093a = text;
        }

        @Override // com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView.InterfaceC5591a
        /* renamed from: a */
        public View mo22478a() {
            Context context = this.f19094b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BadgeView badgeView = new BadgeView(context, null, 0, 0, 14, null);
            ProductPriceTagsView productPriceTagsView = this.f19094b;
            badgeView.m22426j();
            badgeView.setBackgroundResource(AbstractC17781e.f52830f);
            badgeView.setTextColor(-1);
            badgeView.setBackgroundColor(productPriceTagsView.getDefaultRedColor());
            BadgeView.m22419g(badgeView, null, this.f19093a, null, 5, null);
            return badgeView;
        }
    }

    public ProductPriceTagsView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void setBigSaleTagState(@NotNull String tagTitle) {
        Intrinsics.checkNotNullParameter(tagTitle, "tagTitle");
        m22479c(new C5586a(this, tagTitle));
    }

    public final void setSubsidyInfo(@NotNull String tagTitle) {
        Intrinsics.checkNotNullParameter(tagTitle, "tagTitle");
        m22479c(new C5587b(this, tagTitle));
    }

    public ProductPriceTagsView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
