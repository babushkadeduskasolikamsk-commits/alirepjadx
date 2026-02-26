package com.aliexpress.aer.kernel.design.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.FrameLayout;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p557rj.C20834j;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/banner/GoldenItemNoticeBannerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lrj/j;", "a", "Lrj/j;", "binding", "", "value", "b", "Ljava/lang/CharSequence;", "getTitle", "()Ljava/lang/CharSequence;", "setTitle", "(Ljava/lang/CharSequence;)V", ShareConstants.SHARE_TITLE, "Landroid/widget/Button;", "getButton", "()Landroid/widget/Button;", "button", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class GoldenItemNoticeBannerView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C20834j binding;

    /* renamed from: b, reason: from kotlin metadata */
    public CharSequence title;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GoldenItemNoticeBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final Button getButton() {
        AerButton bannerConfirmButton = this.binding.f61647b;
        Intrinsics.checkNotNullExpressionValue(bannerConfirmButton, "bannerConfirmButton");
        return bannerConfirmButton;
    }

    @Nullable
    public final CharSequence getTitle() {
        return this.binding.f61649d.getText();
    }

    public final void setTitle(@Nullable CharSequence charSequence) {
        this.title = charSequence;
        this.binding.f61649d.setText(charSequence);
    }

    public /* synthetic */ GoldenItemNoticeBannerView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldenItemNoticeBannerView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C20834j c20834jM66707c = C20834j.m66707c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c20834jM66707c, "inflate(...)");
        this.binding = c20834jM66707c;
        this.title = "";
    }
}
