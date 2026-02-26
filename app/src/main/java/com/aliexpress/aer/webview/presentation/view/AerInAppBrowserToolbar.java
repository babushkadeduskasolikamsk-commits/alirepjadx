package com.aliexpress.aer.webview.presentation.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bo.C3437b;
import com.aliexpress.aer.webview.presentation.view.AerInAppBrowserToolbar;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R*\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010+\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R*\u0010.\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R\u0011\u00103\u001a\u0002008F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/view/AerInAppBrowserToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "", "setBackgroundColor", "(I)V", "Lbo/b;", "x", "Lbo/b;", "binding", "Lkotlin/Function0;", "y", "Lkotlin/jvm/functions/Function0;", "getOnBackNavigationButtonClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnBackNavigationButtonClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onBackNavigationButtonClickListener", "z", "getOnShareNavigationButtonClickListener", "setOnShareNavigationButtonClickListener", "onShareNavigationButtonClickListener", "A", "getOnCloseNavigationButtonClickListener", "setOnCloseNavigationButtonClickListener", "onCloseNavigationButtonClickListener", "", "value", "B", "Z", "isBackButtonVisible", "()Z", "setBackButtonVisible", "(Z)V", "C", "isShareButtonVisible", "setShareButtonVisible", "D", "isCloseButtonVisible", "setCloseButtonVisible", "Landroid/widget/TextView;", "getTitle", "()Landroid/widget/TextView;", ShareConstants.SHARE_TITLE, "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAerInAppBrowserToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AerInAppBrowserToolbar.kt\ncom/aliexpress/aer/webview/presentation/view/AerInAppBrowserToolbar\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,84:1\n262#2,2:85\n262#2,2:87\n262#2,2:89\n262#2,2:91\n262#2,2:93\n262#2,2:95\n*S KotlinDebug\n*F\n+ 1 AerInAppBrowserToolbar.kt\ncom/aliexpress/aer/webview/presentation/view/AerInAppBrowserToolbar\n*L\n35#1:85,2\n41#1:87,2\n47#1:89,2\n77#1:91,2\n78#1:93,2\n79#1:95,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AerInAppBrowserToolbar extends ConstraintLayout {

    /* renamed from: A, reason: from kotlin metadata */
    public Function0 onCloseNavigationButtonClickListener;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean isBackButtonVisible;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean isShareButtonVisible;

    /* renamed from: D, reason: from kotlin metadata */
    public boolean isCloseButtonVisible;

    /* renamed from: x, reason: from kotlin metadata */
    public final C3437b binding;

    /* renamed from: y, reason: from kotlin metadata */
    public Function0 onBackNavigationButtonClickListener;

    /* renamed from: z, reason: from kotlin metadata */
    public Function0 onShareNavigationButtonClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerInAppBrowserToolbar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: A */
    public static void m28913A(AerInAppBrowserToolbar aerInAppBrowserToolbar, View view) {
        Function0 function0 = aerInAppBrowserToolbar.onBackNavigationButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: B */
    public static void m28914B(AerInAppBrowserToolbar aerInAppBrowserToolbar, View view) {
        Function0 function0 = aerInAppBrowserToolbar.onCloseNavigationButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: C */
    public static void m28915C(AerInAppBrowserToolbar aerInAppBrowserToolbar, View view) {
        Function0 function0 = aerInAppBrowserToolbar.onShareNavigationButtonClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Nullable
    public final Function0<Unit> getOnBackNavigationButtonClickListener() {
        return this.onBackNavigationButtonClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnCloseNavigationButtonClickListener() {
        return this.onCloseNavigationButtonClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnShareNavigationButtonClickListener() {
        return this.onShareNavigationButtonClickListener;
    }

    @NotNull
    public final TextView getTitle() {
        TextView aerInAppBrowserToolbarTitle = this.binding.f12032g;
        Intrinsics.checkNotNullExpressionValue(aerInAppBrowserToolbarTitle, "aerInAppBrowserToolbarTitle");
        return aerInAppBrowserToolbarTitle;
    }

    public final void setBackButtonVisible(boolean z11) {
        this.isBackButtonVisible = z11;
        AppCompatImageView aerInAppBrowserToolbarBackNavigationButton = this.binding.f12027b;
        Intrinsics.checkNotNullExpressionValue(aerInAppBrowserToolbarBackNavigationButton, "aerInAppBrowserToolbarBackNavigationButton");
        aerInAppBrowserToolbarBackNavigationButton.setVisibility(z11 ? 0 : 8);
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.binding.f12030e.setBackgroundColor(color);
    }

    public final void setCloseButtonVisible(boolean z11) {
        this.isCloseButtonVisible = z11;
        AppCompatImageView aerInAppBrowserToolbarCloseNavigationButton = this.binding.f12028c;
        Intrinsics.checkNotNullExpressionValue(aerInAppBrowserToolbarCloseNavigationButton, "aerInAppBrowserToolbarCloseNavigationButton");
        aerInAppBrowserToolbarCloseNavigationButton.setVisibility(z11 ? 0 : 8);
    }

    public final void setOnBackNavigationButtonClickListener(@Nullable Function0<Unit> function0) {
        this.onBackNavigationButtonClickListener = function0;
    }

    public final void setOnCloseNavigationButtonClickListener(@Nullable Function0<Unit> function0) {
        this.onCloseNavigationButtonClickListener = function0;
    }

    public final void setOnShareNavigationButtonClickListener(@Nullable Function0<Unit> function0) {
        this.onShareNavigationButtonClickListener = function0;
    }

    public final void setShareButtonVisible(boolean z11) {
        this.isShareButtonVisible = z11;
        AppCompatImageView aerInAppBrowserToolbarShareNavigationButton = this.binding.f12031f;
        Intrinsics.checkNotNullExpressionValue(aerInAppBrowserToolbarShareNavigationButton, "aerInAppBrowserToolbarShareNavigationButton");
        aerInAppBrowserToolbarShareNavigationButton.setVisibility(z11 ? 0 : 8);
    }

    public /* synthetic */ AerInAppBrowserToolbar(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerInAppBrowserToolbar(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        C3437b c3437bM15311c = C3437b.m15311c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c3437bM15311c, "inflate(...)");
        this.binding = c3437bM15311c;
        this.isBackButtonVisible = true;
        this.isShareButtonVisible = true;
        this.isCloseButtonVisible = true;
        c3437bM15311c.f12027b.setOnClickListener(new View.OnClickListener() { // from class: po.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerInAppBrowserToolbar.m28913A(this.f59567a, view);
            }
        });
        c3437bM15311c.f12031f.setOnClickListener(new View.OnClickListener() { // from class: po.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerInAppBrowserToolbar.m28915C(this.f59568a, view);
            }
        });
        c3437bM15311c.f12028c.setOnClickListener(new View.OnClickListener() { // from class: po.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AerInAppBrowserToolbar.m28914B(this.f59569a, view);
            }
        });
    }
}
