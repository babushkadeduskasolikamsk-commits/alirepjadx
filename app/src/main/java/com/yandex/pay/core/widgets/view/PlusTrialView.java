package com.yandex.pay.core.widgets.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.annotation.AttrRes;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t70.C21804q;

@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m57991d2 = {"Lcom/yandex/pay/core/widgets/view/PlusTrialView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "enabled", "", "setEnabled", "(Z)V", "points", "setPoints", "(I)V", "editable", "setTrialEditable", "getTrialStatus", "()Ljava/lang/Boolean;", "a", "Z", "trialEditable", "Lt70/q;", "b", "Lt70/q;", "binding", "core-widgets_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nPlusTrialView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlusTrialView.kt\ncom/yandex/pay/core/widgets/view/PlusTrialView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
/* loaded from: classes4.dex */
public final class PlusTrialView extends LinearLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean trialEditable;

    /* renamed from: b, reason: from kotlin metadata */
    public final C21804q binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlusTrialView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final Boolean getTrialStatus() {
        Boolean boolValueOf = Boolean.valueOf(this.binding.f64325b.isChecked());
        if (this.trialEditable) {
            return boolValueOf;
        }
        return null;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.binding.f64325b.setEnabled(enabled);
        getRootView().setEnabled(enabled);
    }

    public final void setPoints(int points) {
        this.binding.f64328e.setText(getResources().getString(AbstractC19585b.f57501i, String.valueOf(points)));
    }

    public final void setTrialEditable(boolean editable) {
        this.trialEditable = editable;
    }

    public /* synthetic */ PlusTrialView(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlusTrialView(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        Intrinsics.checkNotNullParameter(context, "context");
        C21804q c21804qM69706c = C21804q.m69706c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(c21804qM69706c, "inflate(...)");
        this.binding = c21804qM69706c;
    }
}
