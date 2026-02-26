package com.fusion.engine.atom.linear;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rw.InterfaceC21309a;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006\u001c"}, m57991d2 = {"Lcom/fusion/engine/atom/linear/LinearView;", "Landroid/widget/LinearLayout;", "Lrw/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "value", "a", "I", "getMaximumWidth", "()I", "setMaximumWidth", "(I)V", "maximumWidth", "b", "getMaximumHeight", "setMaximumHeight", "maximumHeight", "fusion-engine_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public class LinearView extends LinearLayout implements InterfaceC21309a {

    /* renamed from: a, reason: from kotlin metadata */
    public int maximumWidth;

    /* renamed from: b, reason: from kotlin metadata */
    public int maximumHeight;

    public /* synthetic */ LinearView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public int getMaximumHeight() {
        return this.maximumHeight;
    }

    public int getMaximumWidth() {
        return this.maximumWidth;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        boolean z11 = false;
        boolean z12 = measuredWidth > getMaximumWidth() && mode != 1073741824;
        if (measuredHeight > getMaximumHeight() && mode2 != 1073741824) {
            z11 = true;
        }
        if (z12) {
            measuredWidth = getMaximumWidth();
        }
        if (z11) {
            measuredHeight = getMaximumHeight();
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // rw.InterfaceC21309a
    public void setMaximumHeight(int i11) {
        if (i11 == this.maximumHeight) {
            return;
        }
        this.maximumHeight = i11;
        requestLayout();
    }

    @Override // rw.InterfaceC21309a
    public void setMaximumWidth(int i11) {
        if (i11 == this.maximumWidth) {
            return;
        }
        this.maximumWidth = i11;
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LinearView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.maximumWidth = Integer.MAX_VALUE;
        this.maximumHeight = Integer.MAX_VALUE;
    }
}
