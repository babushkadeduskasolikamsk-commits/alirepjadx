package com.aliexpress.aer.search.image.crop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p338jn.C17529a;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 #2\u00020\u0001:\u0001\rB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010 J\u0013\u0010%\u001a\u00020$*\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010+R\u0014\u0010.\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0014\u0010/\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010-R0\u00106\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00108\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010>\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/crop/CropOverlay;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/RectF;", "rect", "", "a", "(Landroid/graphics/RectF;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "c", "d", "e", "f", "(Landroid/view/MotionEvent;)V", "h", "()V", "g", "", "b", "(I)F", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "paint", "Ljn/a;", "Ljn/a;", "cropRegion", "F", "handleWidth", "handleOffsetFromEdge", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnCropCoordinateChanged", "()Lkotlin/jvm/functions/Function1;", "setOnCropCoordinateChanged", "(Lkotlin/jvm/functions/Function1;)V", "onCropCoordinateChanged", "Z", "isInitDefaultCropRegion", "()Z", "setInitDefaultCropRegion", "(Z)V", "getCropCoordinates", "()Landroid/graphics/RectF;", "cropCoordinates", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class CropOverlay extends View {

    /* renamed from: h */
    public static final int f23082h = Color.parseColor("#26ffffff");

    /* renamed from: a, reason: from kotlin metadata */
    public final Paint paint;

    /* renamed from: b, reason: from kotlin metadata */
    public final C17529a cropRegion;

    /* renamed from: c, reason: from kotlin metadata */
    public final float handleWidth;

    /* renamed from: d, reason: from kotlin metadata */
    public final float handleOffsetFromEdge;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1 onCropCoordinateChanged;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isInitDefaultCropRegion;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CropOverlay(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final RectF getCropCoordinates() {
        return new RectF(this.cropRegion.m57265c(), this.cropRegion.m57267e(), this.cropRegion.m57266d(), this.cropRegion.m57264b());
    }

    /* renamed from: a */
    public final void m28205a(RectF rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.cropRegion.m57263a(rect);
        invalidate();
    }

    /* renamed from: b */
    public final float m28206b(int i11) {
        return TypedValue.applyDimension(1, i11, getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public final void m28207c(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth() / 1.0f, this.cropRegion.m57267e(), this.paint);
        canvas.drawRect(0.0f, this.cropRegion.m57267e(), this.cropRegion.m57265c(), this.cropRegion.m57264b(), this.paint);
        canvas.drawRect(this.cropRegion.m57266d(), this.cropRegion.m57267e(), getMeasuredWidth() / 1.0f, this.cropRegion.m57264b(), this.paint);
        canvas.drawRect(0.0f, this.cropRegion.m57264b(), getMeasuredWidth() / 1.0f, getMeasuredHeight() / 1.0f, this.paint);
    }

    /* renamed from: d */
    public final void m28208d(Canvas canvas) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(f23082h);
        canvas.drawRect(this.cropRegion.m57265c(), this.cropRegion.m57267e(), this.cropRegion.m57266d(), this.cropRegion.m57264b(), this.paint);
    }

    /* renamed from: e */
    public final void m28209e(Canvas canvas) {
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setColor(-1);
        this.paint.setStrokeWidth(this.handleWidth);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        float fMin = Math.min(m28206b(40), Math.min((this.cropRegion.m57266d() - this.cropRegion.m57265c()) * 0.45f, (this.cropRegion.m57264b() - this.cropRegion.m57267e()) * 0.45f));
        canvas.drawLine(this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.cropRegion.m57265c() + this.handleOffsetFromEdge + fMin, this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.paint);
        canvas.drawLine(this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge + fMin, this.paint);
        canvas.drawLine(this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.cropRegion.m57266d() - (this.handleOffsetFromEdge + fMin), this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.paint);
        canvas.drawLine(this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge, this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57267e() + this.handleOffsetFromEdge + fMin, this.paint);
        canvas.drawLine(this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57264b() - (this.handleOffsetFromEdge + fMin), this.paint);
        canvas.drawLine(this.cropRegion.m57266d() - this.handleOffsetFromEdge, this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.cropRegion.m57266d() - (this.handleOffsetFromEdge + fMin), this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.paint);
        canvas.drawLine(this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57264b() - (this.handleOffsetFromEdge + fMin), this.paint);
        canvas.drawLine(this.cropRegion.m57265c() + this.handleOffsetFromEdge, this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.cropRegion.m57265c() + this.handleOffsetFromEdge + fMin, this.cropRegion.m57264b() - this.handleOffsetFromEdge, this.paint);
    }

    /* renamed from: f */
    public final void m28210f(MotionEvent event) {
        if (this.cropRegion.m57270h(event)) {
            invalidate();
        }
    }

    /* renamed from: g */
    public final void m28211g(MotionEvent event) {
        if (this.cropRegion.m57269g(event.getX(), event.getY())) {
            invalidate();
        }
    }

    @Nullable
    public final Function1<RectF, Unit> getOnCropCoordinateChanged() {
        return this.onCropCoordinateChanged;
    }

    /* renamed from: h */
    public final void m28212h() {
        if (this.cropRegion.m57268f()) {
            Function1 function1 = this.onCropCoordinateChanged;
            if (function1 != null) {
                function1.invoke(getCropCoordinates());
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.paint;
        paint.setAntiAlias(true);
        paint.setDither(true);
        m28207c(canvas);
        m28208d(canvas);
        m28209e(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.cropRegion.m57271i(this.isInitDefaultCropRegion ? getMeasuredWidth() * 0.8f : getMeasuredWidth(), this.isInitDefaultCropRegion ? getMeasuredHeight() * 0.8f : getMeasuredHeight(), m28206b(24), m28206b(24), getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            m28210f(event);
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                getParent().requestDisallowInterceptTouchEvent(false);
                m28211g(event);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        m28212h();
        return true;
    }

    public final void setInitDefaultCropRegion(boolean z11) {
        this.isInitDefaultCropRegion = z11;
    }

    public final void setOnCropCoordinateChanged(@Nullable Function1<? super RectF, Unit> function1) {
        this.onCropCoordinateChanged = function1;
    }

    public /* synthetic */ CropOverlay(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CropOverlay(@NotNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint();
        this.cropRegion = new C17529a(m28206b(48));
        this.handleWidth = m28206b(2);
        this.handleOffsetFromEdge = m28206b(0);
        this.isInitDefaultCropRegion = true;
        setFocusable(true);
    }
}
