package com.aliexpress.aer.kernel.design.filters;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.aliexpress.aer.kernel.design.filters.FilterAreaLayout;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p557rj.C20831g;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR*\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010*\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/filters/FilterSectionLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Landroid/view/View;", "views", "", "setFilterViews", "(Ljava/util/List;)V", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$d;", "changer", "setOnVisibleButtonsCountChangeListener", "(Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$d;)V", "Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$c;", "renderer", "setMoreButtonTextRenderer", "(Lcom/aliexpress/aer/kernel/design/filters/FilterAreaLayout$c;)V", "Lrj/g;", "a", "Lrj/g;", "getBinding", "()Lrj/g;", "binding", "", "value", "b", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", ShareConstants.SHARE_TITLE, "", "c", "Z", "isTitleVisible", "()Z", "setTitleVisible", "(Z)V", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class FilterSectionLayout extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C20831g binding;

    /* renamed from: b, reason: from kotlin metadata */
    public String title;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isTitleVisible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FilterSectionLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20831g c20831gM66700b = C20831g.m66700b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20831gM66700b, "inflate(...)");
        this.binding = c20831gM66700b;
        this.title = "";
        this.isTitleVisible = true;
        setOrientation(1);
    }

    @NotNull
    public final C20831g getBinding() {
        return this.binding;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setFilterViews(@NotNull List<? extends View> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.binding.f61635b.setFilterViews(views);
    }

    public final void setMoreButtonTextRenderer(@NotNull FilterAreaLayout.InterfaceC5596c renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.binding.f61635b.setMoreButtonTextRenderer(renderer);
    }

    public final void setOnVisibleButtonsCountChangeListener(@NotNull FilterAreaLayout.InterfaceC5597d changer) {
        Intrinsics.checkNotNullParameter(changer, "changer");
        this.binding.f61635b.setOnVisibleButtonsCountChangeListener(changer);
    }

    public final void setTitle(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.title = value;
        this.binding.f61636c.setText(value);
    }

    public final void setTitleVisible(boolean z11) {
        this.isTitleVisible = z11;
        this.binding.f61636c.setVisibility(z11 ? 0 : 8);
    }
}
