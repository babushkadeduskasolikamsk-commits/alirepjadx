package fusion.p228ds.atom.paging.indicator;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.widget.LinearLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: fusion.ds.atom.paging.indicator.b */
/* loaded from: classes3.dex */
public final class C14619b extends PagerIndicator {

    /* renamed from: k */
    public static final a f43220k = new a(null);

    /* renamed from: c */
    public int f43221c;

    /* renamed from: d */
    public int f43222d;

    /* renamed from: e */
    public int f43223e;

    /* renamed from: f */
    public int f43224f;

    /* renamed from: g */
    public float f43225g;

    /* renamed from: h */
    public float f43226h;

    /* renamed from: i */
    public Paint f43227i;

    /* renamed from: j */
    public Paint f43228j;

    /* renamed from: fusion.ds.atom.paging.indicator.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14619b(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43221c = Color.parseColor("#66222222");
        this.f43222d = Color.parseColor("#222222");
        this.f43223e = (int) (4 * Resources.getSystem().getDisplayMetrics().density);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f43227i = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.f43228j = paint2;
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    /* renamed from: d */
    public void mo51396d(int i11, float f11) {
        if (i11 < 0 || (i11 != 0 && i11 >= getItemCount())) {
            throw new IndexOutOfBoundsException("page must be [0, adapter.getItemCount())");
        }
        this.f43226h = i11 + f11;
        invalidate();
    }

    public final int getLineRound() {
        return this.f43224f;
    }

    public final int getLineSize() {
        return this.f43223e;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public int getPrimaryColor() {
        return this.f43222d;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public int getSecondaryColor() {
        return this.f43221c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float paddingTop = getPaddingTop();
        float paddingTop2 = this.f43223e + getPaddingTop();
        Paint paint = this.f43227i;
        paint.setColor(getSecondaryColor());
        int i11 = this.f43224f;
        canvas.drawRoundRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop2, i11, i11, paint);
        float paddingLeft = (this.f43226h * this.f43225g) + getPaddingLeft();
        float f11 = paddingLeft + this.f43225g;
        Paint paint2 = this.f43228j;
        paint2.setColor(getPrimaryColor());
        int i12 = this.f43224f;
        canvas.drawRoundRect(paddingLeft, paddingTop, f11, paddingTop2, i12, i12, paint2);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(i11, this.f43223e + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f43225g = ((getWidth() - getPaddingLeft()) - getPaddingRight()) / getItemCount();
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setCount(int i11) {
        if (getItemCount() == i11) {
            return;
        }
        setItemCount(i11);
        requestLayout();
        invalidate();
    }

    public final void setLineRound(int i11) {
        this.f43224f = i11;
    }

    public final void setLineSize(int i11) {
        this.f43223e = i11;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setPagePosition(int i11) {
        super.setPagePosition(i11);
        this.f43226h = i11;
        invalidate();
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setPrimaryColor(int i11) {
        this.f43222d = i11;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setSecondaryColor(int i11) {
        this.f43221c = i11;
    }
}
