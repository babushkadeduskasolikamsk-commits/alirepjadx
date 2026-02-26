package r10;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: r10.e */
/* loaded from: classes5.dex */
public abstract class AbstractC20608e {

    /* renamed from: a */
    public final int f60711a;

    /* renamed from: r10.e$a */
    public class a extends AbstractC20608e {

        /* renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f60712b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i11, CarouselLayoutManager carouselLayoutManager) {
            super(i11, null);
            this.f60712b = carouselLayoutManager;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: a */
        public void mo65912a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f11 = rectF2.top;
            float f12 = rectF3.top;
            if (f11 < f12 && rectF2.bottom > f12) {
                float f13 = f12 - f11;
                rectF.top += f13;
                rectF3.top += f13;
            }
            float f14 = rectF2.bottom;
            float f15 = rectF3.bottom;
            if (f14 <= f15 || rectF2.top >= f15) {
                return;
            }
            float f16 = f14 - f15;
            rectF.bottom = Math.max(rectF.bottom - f16, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f16, rectF2.top);
        }

        @Override // r10.AbstractC20608e
        /* renamed from: e */
        public float mo65913e(RecyclerView.C2571m c2571m) {
            return ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: f */
        public RectF mo65914f(float f11, float f12, float f13, float f14) {
            return new RectF(0.0f, f13, f12, f11 - f13);
        }

        @Override // r10.AbstractC20608e
        /* renamed from: g */
        public int mo65915g() {
            return this.f60712b.getHeight();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: h */
        public int mo65916h() {
            return mo65915g();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: i */
        public int mo65917i() {
            return this.f60712b.getPaddingLeft();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: j */
        public int mo65918j() {
            return this.f60712b.getWidth() - this.f60712b.getPaddingRight();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: k */
        public int mo65919k() {
            return mo65920l();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: l */
        public int mo65920l() {
            return 0;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: m */
        public void mo65921m(View view, int i11, int i12) {
            this.f60712b.layoutDecoratedWithMargins(view, mo65917i(), i11, mo65918j(), i12);
        }

        @Override // r10.AbstractC20608e
        /* renamed from: n */
        public void mo65922n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // r10.AbstractC20608e
        /* renamed from: o */
        public void mo65923o(View view, Rect rect, float f11, float f12) {
            view.offsetTopAndBottom((int) (f12 - (rect.top + f11)));
        }
    }

    /* renamed from: r10.e$b */
    public class b extends AbstractC20608e {

        /* renamed from: b */
        public final /* synthetic */ CarouselLayoutManager f60713b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i11, CarouselLayoutManager carouselLayoutManager) {
            super(i11, null);
            this.f60713b = carouselLayoutManager;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: a */
        public void mo65912a(RectF rectF, RectF rectF2, RectF rectF3) {
            float f11 = rectF2.left;
            float f12 = rectF3.left;
            if (f11 < f12 && rectF2.right > f12) {
                float f13 = f12 - f11;
                rectF.left += f13;
                rectF2.left += f13;
            }
            float f14 = rectF2.right;
            float f15 = rectF3.right;
            if (f14 <= f15 || rectF2.left >= f15) {
                return;
            }
            float f16 = f14 - f15;
            rectF.right = Math.max(rectF.right - f16, rectF.left);
            rectF2.right = Math.max(rectF2.right - f16, rectF2.left);
        }

        @Override // r10.AbstractC20608e
        /* renamed from: e */
        public float mo65913e(RecyclerView.C2571m c2571m) {
            return ((ViewGroup.MarginLayoutParams) c2571m).rightMargin + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: f */
        public RectF mo65914f(float f11, float f12, float f13, float f14) {
            return new RectF(f14, 0.0f, f12 - f14, f11);
        }

        @Override // r10.AbstractC20608e
        /* renamed from: g */
        public int mo65915g() {
            return this.f60713b.getHeight() - this.f60713b.getPaddingBottom();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: h */
        public int mo65916h() {
            return this.f60713b.m38376e0() ? mo65917i() : mo65918j();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: i */
        public int mo65917i() {
            return 0;
        }

        @Override // r10.AbstractC20608e
        /* renamed from: j */
        public int mo65918j() {
            return this.f60713b.getWidth();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: k */
        public int mo65919k() {
            return this.f60713b.m38376e0() ? mo65918j() : mo65917i();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: l */
        public int mo65920l() {
            return this.f60713b.getPaddingTop();
        }

        @Override // r10.AbstractC20608e
        /* renamed from: m */
        public void mo65921m(View view, int i11, int i12) {
            this.f60713b.layoutDecoratedWithMargins(view, i11, mo65920l(), i12, mo65915g());
        }

        @Override // r10.AbstractC20608e
        /* renamed from: n */
        public void mo65922n(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // r10.AbstractC20608e
        /* renamed from: o */
        public void mo65923o(View view, Rect rect, float f11, float f12) {
            view.offsetLeftAndRight((int) (f12 - (rect.left + f11)));
        }
    }

    public /* synthetic */ AbstractC20608e(int i11, a aVar) {
        this(i11);
    }

    /* renamed from: b */
    public static AbstractC20608e m65909b(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    /* renamed from: c */
    public static AbstractC20608e m65910c(CarouselLayoutManager carouselLayoutManager, int i11) {
        if (i11 == 0) {
            return m65909b(carouselLayoutManager);
        }
        if (i11 == 1) {
            return m65911d(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: d */
    public static AbstractC20608e m65911d(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    /* renamed from: a */
    public abstract void mo65912a(RectF rectF, RectF rectF2, RectF rectF3);

    /* renamed from: e */
    public abstract float mo65913e(RecyclerView.C2571m c2571m);

    /* renamed from: f */
    public abstract RectF mo65914f(float f11, float f12, float f13, float f14);

    /* renamed from: g */
    public abstract int mo65915g();

    /* renamed from: h */
    public abstract int mo65916h();

    /* renamed from: i */
    public abstract int mo65917i();

    /* renamed from: j */
    public abstract int mo65918j();

    /* renamed from: k */
    public abstract int mo65919k();

    /* renamed from: l */
    public abstract int mo65920l();

    /* renamed from: m */
    public abstract void mo65921m(View view, int i11, int i12);

    /* renamed from: n */
    public abstract void mo65922n(RectF rectF, RectF rectF2, RectF rectF3);

    /* renamed from: o */
    public abstract void mo65923o(View view, Rect rect, float f11, float f12);

    public AbstractC20608e(int i11) {
        this.f60711a = i11;
    }
}
