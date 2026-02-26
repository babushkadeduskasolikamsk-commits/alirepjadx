package p338jn;

import android.graphics.RectF;
import android.view.MotionEvent;
import com.aliexpress.aer.search.image.crop.TouchType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jn.a */
/* loaded from: classes4.dex */
public final class C17529a {

    /* renamed from: a */
    public final float f50646a;

    /* renamed from: b */
    public final RectF f50647b = new RectF();

    /* renamed from: c */
    public TouchType f50648c;

    /* renamed from: d */
    public float f50649d;

    /* renamed from: e */
    public float f50650e;

    /* renamed from: f */
    public float f50651f;

    /* renamed from: g */
    public float f50652g;

    /* renamed from: h */
    public float f50653h;

    /* renamed from: i */
    public float f50654i;

    /* renamed from: j */
    public float f50655j;

    /* renamed from: k */
    public float f50656k;

    /* renamed from: jn.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50657a;

        static {
            int[] iArr = new int[TouchType.values().length];
            try {
                iArr[TouchType.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TouchType.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TouchType.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TouchType.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TouchType.LEFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TouchType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TouchType.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[TouchType.BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[TouchType.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f50657a = iArr;
        }
    }

    public C17529a(float f11) {
        this.f50646a = f11;
    }

    /* renamed from: a */
    public final void m57263a(RectF newRect) {
        Intrinsics.checkNotNullParameter(newRect, "newRect");
        this.f50647b.set(0.0f, 0.0f, this.f50655j, this.f50656k);
        this.f50647b.offset((this.f50653h - this.f50655j) / 2.0f, (this.f50654i - this.f50656k) / 2.0f);
        this.f50648c = TouchType.TOP_LEFT;
        RectF rectF = this.f50647b;
        this.f50649d = rectF.left;
        this.f50650e = rectF.top;
        m57269g(newRect.left, newRect.top);
        this.f50648c = TouchType.BOTTOM_RIGHT;
        RectF rectF2 = this.f50647b;
        this.f50649d = rectF2.right;
        this.f50650e = rectF2.bottom;
        m57269g(newRect.right, newRect.bottom);
    }

    /* renamed from: b */
    public final float m57264b() {
        return this.f50647b.bottom;
    }

    /* renamed from: c */
    public final float m57265c() {
        return this.f50647b.left;
    }

    /* renamed from: d */
    public final float m57266d() {
        return this.f50647b.right;
    }

    /* renamed from: e */
    public final float m57267e() {
        return this.f50647b.top;
    }

    /* renamed from: f */
    public final boolean m57268f() {
        if (this.f50648c == null) {
            return false;
        }
        this.f50648c = null;
        return true;
    }

    /* renamed from: g */
    public final boolean m57269g(float f11, float f12) {
        RectF rectF = this.f50647b;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float f17 = f11 - this.f50649d;
        float f18 = f12 - this.f50650e;
        float fMin = Math.min(Math.max(0.0f, f13 + f17), Math.max(0.0f, this.f50647b.right - this.f50651f));
        float fMin2 = Math.min(Math.max(0.0f, this.f50647b.top + f18), Math.max(0.0f, this.f50647b.bottom - this.f50652g));
        float f19 = this.f50653h;
        RectF rectF2 = this.f50647b;
        float fMin3 = Math.min(f19, Math.max(rectF2.left + this.f50651f, Math.max(0.0f, rectF2.right + f17)));
        float f21 = this.f50654i;
        RectF rectF3 = this.f50647b;
        float fMin4 = Math.min(f21, Math.max(rectF3.top + this.f50652g, Math.max(0.0f, rectF3.bottom + f18)));
        TouchType touchType = this.f50648c;
        switch (touchType == null ? -1 : a.f50657a[touchType.ordinal()]) {
            case -1:
                return false;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                RectF rectF4 = this.f50647b;
                rectF4.top = fMin2;
                rectF4.left = fMin;
                break;
            case 2:
                RectF rectF5 = this.f50647b;
                rectF5.top = fMin2;
                rectF5.right = fMin3;
                break;
            case 3:
                RectF rectF6 = this.f50647b;
                rectF6.bottom = fMin4;
                rectF6.left = fMin;
                break;
            case 4:
                RectF rectF7 = this.f50647b;
                rectF7.bottom = fMin4;
                rectF7.right = fMin3;
                break;
            case 5:
                this.f50647b.left = fMin;
                break;
            case 6:
                this.f50647b.top = fMin2;
                break;
            case 7:
                this.f50647b.right = fMin3;
                break;
            case 8:
                this.f50647b.bottom = fMin4;
                break;
            case 9:
                m57272j(f17, f18);
                break;
        }
        RectF rectF8 = this.f50647b;
        if (f13 != rectF8.left || f15 != rectF8.right) {
            this.f50649d = f11;
        }
        if (f14 == rectF8.top && f16 == rectF8.bottom) {
            return true;
        }
        this.f50650e = f12;
        return true;
    }

    /* renamed from: h */
    public final boolean m57270h(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z11 = Math.abs(event.getX() - this.f50647b.left) < this.f50646a / 2.0f;
        boolean z12 = Math.abs(event.getY() - this.f50647b.top) < this.f50646a / 2.0f;
        boolean z13 = Math.abs(event.getX() - this.f50647b.right) < this.f50646a / 2.0f;
        boolean z14 = Math.abs(event.getY() - this.f50647b.bottom) < this.f50646a / 2.0f;
        this.f50648c = (z12 && z11) ? TouchType.TOP_LEFT : (z12 && z13) ? TouchType.TOP_RIGHT : (z14 && z13) ? TouchType.BOTTOM_RIGHT : (z14 && z11) ? TouchType.BOTTOM_LEFT : z11 ? TouchType.LEFT : z12 ? TouchType.TOP : z13 ? TouchType.RIGHT : z14 ? TouchType.BOTTOM : this.f50647b.contains(event.getX(), event.getY()) ? TouchType.CENTER : null;
        this.f50649d = event.getX();
        this.f50650e = event.getY();
        return false;
    }

    /* renamed from: i */
    public final void m57271i(float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f50647b.set(0.0f, 0.0f, f11, f12);
        this.f50655j = f11;
        this.f50656k = f12;
        this.f50651f = f13;
        this.f50652g = f14;
        this.f50653h = f15;
        this.f50654i = f16;
        this.f50647b.offset((f15 - f11) / 2.0f, (f16 - f12) / 2.0f);
    }

    /* renamed from: j */
    public final void m57272j(float f11, float f12) {
        RectF rectF = this.f50647b;
        float f13 = rectF.left;
        boolean z11 = f13 + f11 <= 0.0f;
        float f14 = rectF.right + f11;
        float f15 = this.f50653h;
        boolean z12 = f14 >= f15;
        boolean z13 = rectF.top + f12 <= 0.0f;
        boolean z14 = rectF.bottom + f12 >= this.f50654i;
        rectF.set(z11 ? 0.0f : z12 ? f15 - rectF.width() : f13 + f11, z13 ? 0.0f : z14 ? this.f50654i - this.f50647b.height() : this.f50647b.top + f12, z12 ? this.f50653h : z11 ? this.f50647b.width() : f11 + this.f50647b.right, z14 ? this.f50654i : z13 ? this.f50647b.height() : f12 + this.f50647b.bottom);
    }
}
