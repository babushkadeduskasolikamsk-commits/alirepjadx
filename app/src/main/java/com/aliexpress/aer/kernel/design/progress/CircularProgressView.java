package com.aliexpress.aer.kernel.design.progress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.swiperefreshlayout.widget.CircularProgressDrawable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17778b;
import p365kj.AbstractC17786j;
import p649uj.AbstractC22253e;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/progress/CircularProgressView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "I", "progressSidePadding", "", "b", "F", "radius", "c", "strokeWidth", "d", "circleBackgroundColor", "e", "circleColor", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class CircularProgressView extends FrameLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final int progressSidePadding;

    /* renamed from: b, reason: from kotlin metadata */
    public final float radius;

    /* renamed from: c, reason: from kotlin metadata */
    public final float strokeWidth;

    /* renamed from: d, reason: from kotlin metadata */
    public int circleBackgroundColor;

    /* renamed from: e, reason: from kotlin metadata */
    public int circleColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CircularProgressView(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircularProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        int iM70898d = AbstractC22253e.m70898d(1);
        this.progressSidePadding = iM70898d;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52781c, typedValue, true);
        this.circleBackgroundColor = typedValue.data;
        TypedValue typedValue2 = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC17778b.f52782d, typedValue2, true);
        this.circleColor = typedValue2.data;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17786j.f53042W, i11, 0);
        this.circleColor = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53044Y, this.circleColor);
        this.circleBackgroundColor = typedArrayObtainStyledAttributes.getColor(AbstractC17786j.f53043X, this.circleBackgroundColor);
        float dimension = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53045Z, AbstractC22253e.m70898d(6));
        this.radius = dimension;
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53047a0, AbstractC22253e.m70898d(5));
        this.strokeWidth = dimension2;
        typedArrayObtainStyledAttributes.recycle();
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(context);
        circularProgressDrawable.setCenterRadius(dimension);
        circularProgressDrawable.setStrokeWidth(dimension2);
        circularProgressDrawable.setStrokeCap(Paint.Cap.ROUND);
        circularProgressDrawable.setColorSchemeColors(this.circleColor);
        circularProgressDrawable.start();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setStroke((int) dimension2, this.circleBackgroundColor);
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, circularProgressDrawable});
        layerDrawable.setLayerInset(0, iM70898d, iM70898d, iM70898d, iM70898d);
        setBackground(layerDrawable);
    }
}
