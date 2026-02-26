package com.aliexpress.aer.kernel.design.toast;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17782f;
import p365kj.AbstractC17783g;
import p365kj.AbstractC17785i;
import p503q0.C20334d;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/toast/AerToastView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "text", "", "setText", "(Ljava/lang/CharSequence;)V", "resId", "(I)V", "onAttachedToWindow", "()V", "Lkotlin/Function0;", "a", "Lkotlin/jvm/functions/Function0;", "getOnAttachedToWindowListener$core_design_release", "()Lkotlin/jvm/functions/Function0;", "setOnAttachedToWindowListener$core_design_release", "(Lkotlin/jvm/functions/Function0;)V", "onAttachedToWindowListener", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "errorTextView", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AerToastView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public Function0 onAttachedToWindowListener;

    /* renamed from: b, reason: from kotlin metadata */
    public final TextView errorTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AerToastView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Function0<Unit> getOnAttachedToWindowListener$core_design_release() {
        return this.onAttachedToWindowListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Function0 function0 = this.onAttachedToWindowListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setOnAttachedToWindowListener$core_design_release(@Nullable Function0<Unit> function0) {
        this.onAttachedToWindowListener = function0;
    }

    public final void setText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.errorTextView.setText(text);
    }

    public /* synthetic */ AerToastView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    public final void setText(@StringRes int resId) {
        this.errorTextView.setText(resId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerToastView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(new C20334d(context, AbstractC17785i.f53010k), AbstractC17783g.f52955h, this);
        View viewFindViewById = findViewById(AbstractC17782f.f52861F);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.errorTextView = (TextView) viewFindViewById;
    }
}
