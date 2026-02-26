package com.aliexpress.aer.kernel.design.banner;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p557rj.C20833i;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001\fB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\"\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/banner/GoldenItemBannerOptionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "a", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lrj/i;", "Lrj/i;", "getBinding", "()Lrj/i;", "binding", "value", "b", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", ShareConstants.SHARE_TITLE, "", "c", "Ljava/lang/String;", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "imageUrl", "d", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nGoldenItemBannerOptionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GoldenItemBannerOptionView.kt\ncom/aliexpress/aer/kernel/design/banner/GoldenItemBannerOptionView\n+ 2 CharSequence.kt\nandroidx/core/text/CharSequenceKt\n*L\n1#1,59:1\n28#2:60\n*S KotlinDebug\n*F\n+ 1 GoldenItemBannerOptionView.kt\ncom/aliexpress/aer/kernel/design/banner/GoldenItemBannerOptionView\n*L\n40#1:60\n*E\n"})
/* loaded from: classes4.dex */
public final class GoldenItemBannerOptionView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C20833i binding;

    /* renamed from: b, reason: from kotlin metadata */
    public CharSequence title;

    /* renamed from: c, reason: from kotlin metadata */
    public String imageUrl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GoldenItemBannerOptionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: a */
    public final CharSequence m22431a(CharSequence charSequence) {
        int iLastIndexOf$default = StringsKt.lastIndexOf$default(charSequence, ' ', 0, false, 6, (Object) null);
        String str = (String) CollectionsKt.last(StringsKt.split$default(charSequence, new char[]{' '}, false, 0, 6, (Object) null));
        if (str.length() != 1 || !TextUtils.isDigitsOnly(str) || iLastIndexOf$default == -1) {
            return charSequence;
        }
        String str2 = StringsKt.substring(charSequence, new IntRange(0, iLastIndexOf$default - 1)) + " " + StringsKt.substring(charSequence, new IntRange(iLastIndexOf$default + 1, StringsKt.getLastIndex(charSequence)));
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    @NotNull
    public final C20833i getBinding() {
        return this.binding;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.binding.f61645c.getText();
    }

    public final void setImageUrl(@Nullable String str) {
        this.imageUrl = str;
        this.binding.f61644b.m17335j(str);
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        CharSequence charSequenceM22431a = charSequence != null ? m22431a(charSequence) : null;
        this.title = charSequenceM22431a;
        this.binding.f61645c.setText(charSequenceM22431a);
    }

    public /* synthetic */ GoldenItemBannerOptionView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldenItemBannerOptionView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C20833i c20833iM66704c = C20833i.m66704c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c20833iM66704c, "inflate(...)");
        this.binding = c20833iM66704c;
    }
}
