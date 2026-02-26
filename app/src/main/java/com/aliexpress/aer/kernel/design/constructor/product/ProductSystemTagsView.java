package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aliexpress.aer.kernel.design.badge.BadgeView;
import com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17781e;
import p365kj.AbstractC17785i;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductSystemTagsView;", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductTagsView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "enabled", "", "setPlusTagState", "(Z)V", "", "text", "setShippingTagState", "(Ljava/lang/String;)V", "setTextTagState", "a", "b", "c", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ProductSystemTagsView extends ProductTagsView {

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductSystemTagsView$a */
    public final class C5588a implements ProductTagsView.InterfaceC5591a {
        public C5588a() {
        }

        @Override // com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView.InterfaceC5591a
        /* renamed from: a */
        public View mo22478a() {
            ImageView imageView = new ImageView(ProductSystemTagsView.this.getContext());
            imageView.setLayoutParams(new ViewGroup.LayoutParams(AbstractC22253e.m70898d(32), AbstractC22253e.m70898d(16)));
            imageView.setImageResource(AbstractC17781e.f52820H);
            return imageView;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductSystemTagsView$b */
    public final class C5589b implements ProductTagsView.InterfaceC5591a {

        /* renamed from: a */
        public final String f19096a;

        /* renamed from: b */
        public final /* synthetic */ ProductSystemTagsView f19097b;

        public C5589b(ProductSystemTagsView productSystemTagsView, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f19097b = productSystemTagsView;
            this.f19096a = text;
        }

        @Override // com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView.InterfaceC5591a
        /* renamed from: a */
        public View mo22478a() {
            TextView textView = new TextView(this.f19097b.getContext());
            textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            textView.setTextAppearance(this.f19097b.getContext(), AbstractC17785i.f53007h);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            textView.setText(this.f19096a);
            return textView;
        }
    }

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductSystemTagsView$c */
    public final class C5590c implements ProductTagsView.InterfaceC5591a {

        /* renamed from: a */
        public final String f19098a;

        /* renamed from: b */
        public final /* synthetic */ ProductSystemTagsView f19099b;

        public C5590c(ProductSystemTagsView productSystemTagsView, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.f19099b = productSystemTagsView;
            this.f19098a = text;
        }

        @Override // com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView.InterfaceC5591a
        /* renamed from: a */
        public View mo22478a() {
            Context context = this.f19099b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BadgeView badgeView = new BadgeView(context, null, 0, 0, 14, null);
            ProductSystemTagsView productSystemTagsView = this.f19099b;
            badgeView.m22426j();
            badgeView.setBackgroundResource(AbstractC17781e.f52830f);
            badgeView.setTextColor(-1);
            badgeView.setBackgroundColor(productSystemTagsView.getDefaultRedColor());
            BadgeView.m22419g(badgeView, null, this.f19098a, null, 5, null);
            return badgeView;
        }
    }

    public ProductSystemTagsView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    public final void setPlusTagState(boolean enabled) {
        m22479c(new C5588a());
    }

    public final void setShippingTagState(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        m22479c(new C5589b(this, text));
    }

    public final void setTextTagState(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        m22479c(new C5590c(this, text));
    }
}
