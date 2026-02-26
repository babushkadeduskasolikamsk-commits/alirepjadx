package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.kernel.design.flow.AerFlowLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17778b;
import p365kj.AbstractC17783g;
import p649uj.AbstractC22249a;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0014\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/ProductTagsView;", "Lcom/aliexpress/aer/kernel/design/flow/AerFlowLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/aliexpress/aer/kernel/design/constructor/product/ProductTagsView$a;", "tagInfo", "", "c", "(Lcom/aliexpress/aer/kernel/design/constructor/product/ProductTagsView$a;)V", "f", "I", "getDefaultRedColor", "()I", "defaultRedColor", "a", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public class ProductTagsView extends AerFlowLayout {

    /* renamed from: f, reason: from kotlin metadata */
    public final int defaultRedColor;

    /* renamed from: com.aliexpress.aer.kernel.design.constructor.product.ProductTagsView$a */
    public interface InterfaceC5591a {
        /* renamed from: a */
        View mo22478a();
    }

    public ProductTagsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.defaultRedColor = AbstractC22249a.m70890b(context2, AbstractC17778b.f52783e, null, false, 6, null);
        View.inflate(getContext(), AbstractC17783g.f52971x, this);
    }

    /* renamed from: c */
    public final void m22479c(InterfaceC5591a tagInfo) {
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        View viewMo22478a = tagInfo.mo22478a();
        viewMo22478a.setId(View.generateViewId());
        viewMo22478a.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        addView(viewMo22478a);
    }

    public final int getDefaultRedColor() {
        return this.defaultRedColor;
    }

    public ProductTagsView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.defaultRedColor = AbstractC22249a.m70890b(context2, AbstractC17778b.f52783e, null, false, 6, null);
        View.inflate(getContext(), AbstractC17783g.f52971x, this);
    }
}
