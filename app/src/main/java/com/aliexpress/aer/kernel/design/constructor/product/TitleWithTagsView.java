package com.aliexpress.aer.kernel.design.constructor.product;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.flexbox.FlexboxLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17783g;
import p557rj.C20843s;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u001d\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/constructor/product/TitleWithTagsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "tags", "", "a", "(Ljava/util/List;)V", "setTags", "Lrj/s;", "Lrj/s;", "binding", "Landroid/widget/TextView;", "getTitleView", "()Landroid/widget/TextView;", "titleView", "getSubTitleView", "subTitleView", "Lcom/google/android/flexbox/FlexboxLayout;", "getTagsContainer", "()Lcom/google/android/flexbox/FlexboxLayout;", "tagsContainer", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nTitleWithTagsView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TitleWithTagsView.kt\ncom/aliexpress/aer/kernel/design/constructor/product/TitleWithTagsView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1869#2,2:55\n*S KotlinDebug\n*F\n+ 1 TitleWithTagsView.kt\ncom/aliexpress/aer/kernel/design/constructor/product/TitleWithTagsView\n*L\n36#1:55,2\n*E\n"})
/* loaded from: classes4.dex */
public final class TitleWithTagsView extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C20843s binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TitleWithTagsView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C20843s c20843sM66728b = C20843s.m66728b(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(c20843sM66728b, "inflate(...)");
        this.binding = c20843sM66728b;
        setOrientation(1);
        LayoutInflater.from(context).inflate(AbstractC17783g.f52947E, (ViewGroup) this, true);
    }

    /* renamed from: a */
    public final void m22480a(List tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = (CharSequence) it.next();
            View viewInflate = layoutInflaterFrom.inflate(AbstractC17783g.f52946D, (ViewGroup) getTagsContainer(), false);
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, AbstractC22253e.m70898d(4), AbstractC22253e.m70898d(4));
            viewInflate.setLayoutParams(layoutParams);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewInflate).setText(charSequence);
            getTagsContainer().addView(viewInflate);
        }
    }

    @NotNull
    public final TextView getSubTitleView() {
        TextView subTitleText = this.binding.f61700b;
        Intrinsics.checkNotNullExpressionValue(subTitleText, "subTitleText");
        return subTitleText;
    }

    @NotNull
    public final FlexboxLayout getTagsContainer() {
        FlexboxLayout tagsFlexboxContainer = this.binding.f61701c;
        Intrinsics.checkNotNullExpressionValue(tagsFlexboxContainer, "tagsFlexboxContainer");
        return tagsFlexboxContainer;
    }

    @NotNull
    public final TextView getTitleView() {
        TextView titleText = this.binding.f61702d;
        Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
        return titleText;
    }

    public final void setTags(@NotNull List<? extends CharSequence> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        getTagsContainer().removeAllViews();
        m22480a(tags);
    }
}
