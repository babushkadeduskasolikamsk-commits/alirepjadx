package com.aliexpress.aer.kernel.design.flow;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p365kj.AbstractC17786j;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0015\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001cR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001cR\u0014\u0010&\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/flow/AerFlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "(Landroid/util/AttributeSet;I)V", "childCount", "a", "(I)I", "I", "verticalInterval", "horizontalInterval", "c", "maxLines", "d", "childHeight", "", "e", "F", "defaultInterval", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public class AerFlowLayout extends ViewGroup {

    /* renamed from: a, reason: from kotlin metadata */
    public int verticalInterval;

    /* renamed from: b, reason: from kotlin metadata */
    public int horizontalInterval;

    /* renamed from: c, reason: from kotlin metadata */
    public int maxLines;

    /* renamed from: d, reason: from kotlin metadata */
    public int childHeight;

    /* renamed from: e, reason: from kotlin metadata */
    public final float defaultInterval;

    public AerFlowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m22552b(attributeSet, 0);
    }

    /* renamed from: a */
    public final int m22551a(int childCount) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i11 = 1;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            int measuredWidth2 = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (i13 != 0) {
                measuredHeight = Math.max(this.childHeight, measuredHeight);
            }
            this.childHeight = measuredHeight;
            i12 += measuredWidth2;
            if (i12 - this.horizontalInterval > measuredWidth) {
                i11++;
                i12 = measuredWidth2;
            }
        }
        int i14 = this.maxLines;
        return i14 <= 0 ? i11 : i14;
    }

    /* renamed from: b */
    public final void m22552b(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, AbstractC17786j.f53070m, defStyleAttr, 0);
        this.verticalInterval = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53076p, AbstractC4096a.m17281a(getContext(), this.defaultInterval));
        this.horizontalInterval = (int) typedArrayObtainStyledAttributes.getDimension(AbstractC17786j.f53074o, AbstractC4096a.m17281a(getContext(), this.defaultInterval));
        this.maxLines = typedArrayObtainStyledAttributes.getInt(AbstractC17786j.f53072n, this.maxLines);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (getChildCount() <= 0) {
            return;
        }
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (childAt.getVisibility() != 8) {
                if ((childAt.getMeasuredWidth() + paddingLeft) - getPaddingLeft() > measuredWidth) {
                    paddingLeft = getPaddingLeft();
                    paddingTop += this.childHeight + this.verticalInterval;
                }
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, this.childHeight + paddingTop);
                paddingLeft += childAt.getMeasuredWidth() + this.horizontalInterval;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        measureChildren(widthMeasureSpec, heightMeasureSpec);
        int iM22551a = getChildCount() == 0 ? 0 : m22551a(getChildCount());
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (getChildCount() == 0) {
            setMeasuredDimension(0, 0);
        } else if (mode != Integer.MIN_VALUE && mode != 0) {
            setMeasuredDimension(size, size2);
        } else {
            int i11 = this.verticalInterval;
            setMeasuredDimension(size, (((this.childHeight + i11) * iM22551a) - i11) + getPaddingTop() + getPaddingBottom());
        }
    }

    public AerFlowLayout(@Nullable Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22552b(attributeSet, i11);
    }
}
