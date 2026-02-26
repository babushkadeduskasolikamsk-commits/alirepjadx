package fusion.p228ds.atom.paging.indicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.collection.AbstractC1395j;
import androidx.collection.C1405s;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import fusion.p228ds.atom.paging.InterfaceC14613b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p533qv.AbstractC20528c;
import p591rv.InterfaceC21305d;

/* loaded from: classes3.dex */
public final class DotsPagerIndicator extends PagerIndicator {

    /* renamed from: c */
    public final int f43192c;

    /* renamed from: d */
    public final int f43193d;

    /* renamed from: e */
    public final Lazy f43194e;

    /* renamed from: f */
    public int f43195f;

    /* renamed from: g */
    public int f43196g;

    /* renamed from: h */
    public C1405s f43197h;

    /* renamed from: i */
    public int f43198i;

    /* renamed from: j */
    public int f43199j;

    /* renamed from: k */
    public final int f43200k;

    /* renamed from: l */
    public int f43201l;

    /* renamed from: m */
    public int f43202m;

    /* renamed from: n */
    public int f43203n;

    /* renamed from: o */
    public float f43204o;

    /* renamed from: p */
    public float f43205p;

    /* renamed from: q */
    public float f43206q;

    /* renamed from: r */
    public SparseArray f43207r;

    /* renamed from: s */
    public Paint f43208s;

    /* renamed from: t */
    public final ArgbEvaluator f43209t;

    /* renamed from: u */
    public Runnable f43210u;

    /* renamed from: v */
    public boolean f43211v;

    /* renamed from: w */
    public boolean f43212w;

    /* renamed from: fusion.ds.atom.paging.indicator.DotsPagerIndicator$a */
    /* loaded from: classes4.dex */
    public static final class C14617a extends AbstractC20528c {

        /* renamed from: e */
        public final /* synthetic */ Integer f43214e;

        public C14617a(Integer num) {
            this.f43214e = num;
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap resource, InterfaceC21305d interfaceC21305d) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            DotsPagerIndicator.this.m51405p(resource, this.f43214e);
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            DotsPagerIndicator.this.m51405p(null, this.f43214e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsPagerIndicator(Context context, int i11, int i12, int i13) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f43192c = i12;
        this.f43193d = i13;
        this.f43194e = LazyKt.lazy(new Function0<C8307i>() { // from class: fusion.ds.atom.paging.indicator.DotsPagerIndicator$requestBuilder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C8307i invoke() {
                return ComponentCallbacks2C8299c.m31212x(this.this$0).mo31316j();
            }
        });
        this.f43195f = Color.parseColor("#66222222");
        this.f43196g = Color.parseColor("#222222");
        this.f43197h = AbstractC1395j.m5550a();
        this.f43198i = i11;
        this.f43200k = i11;
        this.f43201l = i11;
        this.f43202m = 5;
        this.f43203n = 2;
        this.f43207r = new SparseArray();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.f43208s = paint;
        this.f43209t = new ArgbEvaluator();
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
    }

    private final int getDotCount() {
        return (!this.f43211v || getItemCount() <= this.f43202m) ? getItemCount() : this.f43199j;
    }

    private final C8307i getRequestBuilder() {
        return (C8307i) this.f43194e.getValue();
    }

    /* renamed from: i */
    public static final void m51393i(DotsPagerIndicator this$0, Object obj, InterfaceC14613b attacher) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(attacher, "$attacher");
        this$0.mo51394b(obj, attacher);
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    /* renamed from: b */
    public void mo51394b(final Object obj, final InterfaceC14613b attacher) {
        Intrinsics.checkNotNullParameter(attacher, "attacher");
        super.mo51394b(obj, attacher);
        this.f43210u = new Runnable() { // from class: fusion.ds.atom.paging.indicator.a
            @Override // java.lang.Runnable
            public final void run() {
                DotsPagerIndicator.m51393i(this.f43217a, obj, attacher);
            }
        };
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    /* renamed from: c */
    public void mo51395c() {
        super.mo51395c();
        this.f43210u = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo51396d(int r4, float r5) {
        /*
            r3 = this;
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L70
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L70
            if (r4 < 0) goto L68
            if (r4 == 0) goto L15
            int r0 = r3.getItemCount()
            if (r4 >= r0) goto L68
        L15:
            boolean r0 = r3.f43211v
            if (r0 == 0) goto L24
            int r0 = r3.f43202m
            int r1 = r3.getItemCount()
            r2 = 2
            if (r2 > r1) goto L5a
            if (r1 > r0) goto L5a
        L24:
            android.util.SparseArray r0 = r3.f43207r
            r0.clear()
            int r0 = r3.f43193d
            r1 = 1
            if (r0 != 0) goto L4d
            r3.m51404o(r4, r5)
            int r0 = r3.getItemCount()
            int r0 = r0 - r1
            if (r4 >= r0) goto L40
            int r0 = r4 + 1
            float r1 = (float) r1
            float r1 = r1 - r5
            r3.m51404o(r0, r1)
            goto L57
        L40:
            int r0 = r3.getItemCount()
            if (r0 <= r1) goto L57
            float r0 = (float) r1
            float r0 = r0 - r5
            r1 = 0
            r3.m51404o(r1, r0)
            goto L57
        L4d:
            int r0 = r4 + (-1)
            r3.m51404o(r0, r5)
            float r0 = (float) r1
            float r0 = r0 - r5
            r3.m51404o(r4, r0)
        L57:
            r3.invalidate()
        L5a:
            int r0 = r3.f43193d
            if (r0 != 0) goto L5f
            goto L61
        L5f:
            int r4 = r4 + (-1)
        L61:
            r3.m51398h(r5, r4)
            r3.invalidate()
            return
        L68:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "page must be [0, adapter.getItemCount())"
            r4.<init>(r5)
            throw r4
        L70:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Offset must be [0, 1]"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.paging.indicator.DotsPagerIndicator.mo51396d(int, float):void");
    }

    /* renamed from: g */
    public final void m51397g(String str, Integer num) {
        getRequestBuilder().mo31298W0(str).m31287K0(new C14617a(num));
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public int getPrimaryColor() {
        return this.f43196g;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public int getSecondaryColor() {
        return this.f43195f;
    }

    /* renamed from: h */
    public final void m51398h(float f11, int i11) {
        if (getItemCount() <= this.f43202m) {
            this.f43204o = 0.0f;
            return;
        }
        if (this.f43211v || getItemCount() <= this.f43202m) {
            this.f43204o = (m51403n(this.f43199j / 2) + (this.f43192c * f11)) - (this.f43205p / 2);
            return;
        }
        float f12 = 2;
        this.f43204o = (m51403n(i11) + (this.f43192c * f11)) - (this.f43205p / f12);
        int i12 = this.f43202m / 2;
        float fM51403n = m51403n((getDotCount() - 1) - i12);
        if (this.f43204o + (this.f43205p / f12) < m51403n(i12)) {
            this.f43204o = m51403n(i12) - (this.f43205p / f12);
            return;
        }
        float f13 = this.f43204o;
        float f14 = this.f43205p;
        if (f13 + (f14 / f12) > fM51403n) {
            this.f43204o = fM51403n - (f14 / f12);
        }
    }

    /* renamed from: j */
    public final float m51399j(float f11, float f12, int i11, int i12) {
        float f13 = this.f43198i + ((this.f43201l - r0) * f12);
        if (getItemCount() > this.f43202m) {
            int i13 = this.f43192c;
            float f14 = (i13 + ((r0 - this.f43198i) / 2)) * 0.7f;
            float f15 = this.f43201l / 2;
            if (!this.f43211v && (i12 == 0 || i12 == i11 - 1)) {
                f14 = f15;
            }
            int height = this.f43193d == 1 ? getHeight() : getWidth();
            float f16 = this.f43204o;
            if (f11 - f16 < f14) {
                float f17 = ((f11 - f16) * f13) / f14;
                int i14 = this.f43200k;
                if (f17 <= i14) {
                    return i14;
                }
                if (f17 < f13) {
                    return f17;
                }
            } else {
                float f18 = height;
                if (f11 - f16 > f18 - f14) {
                    float f19 = ((((-f11) + f16) + f18) * f13) / f14;
                    int i15 = this.f43200k;
                    if (f19 <= i15) {
                        return i15;
                    }
                    if (f19 < f13) {
                        return f19;
                    }
                }
            }
        }
        return f13;
    }

    /* renamed from: k */
    public final float m51400k(float f11, int i11) {
        if (!this.f43211v || getItemCount() <= this.f43202m) {
            Float f12 = (Float) this.f43207r.get(i11);
            if (f12 == null) {
                return 0.0f;
            }
            return f12.floatValue();
        }
        float f13 = this.f43204o + (this.f43205p / 2);
        float f14 = this.f43192c * 0.85714287f;
        if (f11 >= f13 - f14 && f11 <= f13) {
            return ((f11 - f13) + f14) / f14;
        }
        if (f11 <= f13 || f11 >= f13 + f14) {
            return 0.0f;
        }
        return 1 - ((f11 - f13) / f14);
    }

    /* renamed from: l */
    public final void m51401l(Canvas canvas, float f11, float f12, int i11) {
        this.f43208s.setColor(i11);
        if (this.f43193d == 0) {
            canvas.drawCircle((getPaddingLeft() + f11) - this.f43204o, getMeasuredHeight() / 2, f12, this.f43208s);
        } else {
            canvas.drawCircle(getMeasuredWidth() / 2, (getPaddingLeft() + f11) - this.f43204o, f12, this.f43208s);
        }
    }

    /* renamed from: m */
    public final void m51402m(Canvas canvas, float f11, float f12, int i11, Bitmap bitmap) {
        this.f43208s.setColor(i11);
        if (this.f43193d != 0) {
            float f13 = f12 / 2;
            canvas.drawBitmap(bitmap, (getMeasuredHeight() / 2) - f13, ((getPaddingLeft() + f11) - this.f43204o) - f13, this.f43208s);
        } else {
            float f14 = f12 / 2;
            canvas.drawBitmap(bitmap, ((getPaddingLeft() + f11) - this.f43204o) - f14, (getMeasuredHeight() / 2) - f14, this.f43208s);
        }
    }

    /* renamed from: n */
    public final float m51403n(int i11) {
        return this.f43206q + (i11 * this.f43192c);
    }

    /* renamed from: o */
    public final void m51404o(int i11, float f11) {
        if (getDotCount() == 0) {
            return;
        }
        float fAbs = 1 - Math.abs(f11);
        if (fAbs == 0.0f) {
            this.f43207r.remove(i11);
        } else {
            this.f43207r.put(i11, Float.valueOf(fAbs));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDetachedFromWindow() {
        /*
            r17 = this;
            r0 = r17
            super.onDetachedFromWindow()
            androidx.collection.s r1 = r0.f43197h
            int[] r2 = r1.f4817b
            java.lang.Object[] r3 = r1.f4818c
            long[] r1 = r1.f4816a
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L50
            r5 = 0
            r6 = 0
        L14:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 == 0) goto L4b
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L2e:
            if (r11 >= r9) goto L49
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 >= 0) goto L45
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            r12.recycle()
        L45:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L2e
        L49:
            if (r9 != r10) goto L50
        L4b:
            if (r6 == r4) goto L50
            int r6 = r6 + 1
            goto L14
        L50:
            androidx.collection.s r1 = r0.f43197h
            r1.m5577g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fusion.p228ds.atom.paging.indicator.DotsPagerIndicator.onDetachedFromWindow():void");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int dotCount = getDotCount();
        if (dotCount >= this.f43203n) {
            float f11 = this.f43204o;
            int i11 = ((int) (f11 - this.f43206q)) / this.f43192c;
            int iM51403n = (((int) ((f11 + this.f43205p) - m51403n(i11))) / this.f43192c) + i11;
            if (i11 == 0 && iM51403n + 1 > dotCount) {
                iM51403n = dotCount - 1;
            }
            if (i11 <= iM51403n) {
                while (true) {
                    float fM51403n = m51403n(i11);
                    float f12 = this.f43204o;
                    if (fM51403n < f12 || fM51403n >= f12 + this.f43205p) {
                        canvas2 = canvas;
                    } else {
                        float fM51400k = m51400k(fM51403n, i11);
                        float fM51399j = m51399j(fM51403n, fM51400k, dotCount, i11);
                        Bitmap bitmap = (Bitmap) this.f43197h.m5541b(i11);
                        if (bitmap != null) {
                            Object objEvaluate = this.f43209t.evaluate(fM51400k, Integer.valueOf(getSecondaryColor()), Integer.valueOf(getPrimaryColor()));
                            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                            Canvas canvas3 = canvas;
                            m51402m(canvas3, fM51403n, fM51399j, ((Integer) objEvaluate).intValue(), bitmap);
                            canvas2 = canvas3;
                        } else {
                            canvas2 = canvas;
                            Object objEvaluate2 = this.f43209t.evaluate(fM51400k, Integer.valueOf(getSecondaryColor()), Integer.valueOf(getPrimaryColor()));
                            Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                            m51401l(canvas2, fM51403n, fM51399j / 2, ((Integer) objEvaluate2).intValue());
                        }
                    }
                    if (i11 == iM51403n) {
                        return;
                    }
                    i11++;
                    canvas = canvas2;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int itemCount;
        int itemCount2;
        if (this.f43193d == 0) {
            itemCount2 = getItemCount() >= this.f43202m ? (int) this.f43205p : ((getItemCount() - 1) * this.f43192c) + this.f43201l;
            itemCount = (int) (17 * Resources.getSystem().getDisplayMetrics().density);
        } else {
            itemCount = getItemCount() >= this.f43202m ? (int) this.f43205p : ((getItemCount() - 1) * this.f43192c) + this.f43201l;
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            int i13 = this.f43201l;
            if (mode == Integer.MIN_VALUE) {
                size = RangesKt.coerceAtMost(i13, size);
            } else if (mode != 1073741824) {
                size = i13;
            }
            itemCount2 = size + (((int) (3 * Resources.getSystem().getDisplayMetrics().density)) * 2);
        }
        setMeasuredDimension(itemCount2 + getPaddingLeft() + getPaddingRight(), itemCount + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        C1405s c1405s = this.f43197h;
        int[] iArr = c1405s.f4817b;
        Object[] objArr = c1405s.f4818c;
        long[] jArr = c1405s.f4816a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j11 = jArr[i15];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8 - ((~(i15 - length)) >>> 31);
                for (int i17 = 0; i17 < i16; i17++) {
                    if ((255 & j11) < 128) {
                        int i18 = (i15 << 3) + i17;
                        int i19 = iArr[i18];
                        Bitmap bitmap = (Bitmap) objArr[i18];
                        C1405s c1405s2 = this.f43197h;
                        int i21 = this.f43198i;
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i21, i21, true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                        c1405s2.m5586p(i19, bitmapCreateScaledBitmap);
                        bitmap.recycle();
                    }
                    j11 >>= 8;
                }
                if (i16 != 8) {
                    return;
                }
            }
            if (i15 == length) {
                return;
            } else {
                i15++;
            }
        }
    }

    /* renamed from: p */
    public final void m51405p(Bitmap bitmap, Integer num) {
        if (bitmap == null || num == null) {
            return;
        }
        Bitmap bitmap2 = (Bitmap) this.f43197h.m5541b(num.intValue());
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        C1405s c1405s = this.f43197h;
        int iIntValue = num.intValue();
        int i11 = this.f43198i;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i11, i11, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        c1405s.m5586p(iIntValue, bitmapCreateScaledBitmap);
        invalidate();
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setCount(int i11) {
        if (getItemCount() == i11 && this.f43212w) {
            return;
        }
        setItemCount(i11);
        this.f43212w = true;
        this.f43207r.clear();
        if (getItemCount() < this.f43203n) {
            requestLayout();
            invalidate();
        } else {
            this.f43206q = (!this.f43211v || getItemCount() <= this.f43202m) ? this.f43201l / 2.0f : 0.0f;
            this.f43205p = ((this.f43202m - 1) * this.f43192c) + this.f43201l;
            requestLayout();
            invalidate();
        }
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setPagePosition(int i11) {
        super.setPagePosition(i11);
        m51398h(0.0f, i11);
        if (!this.f43211v || getItemCount() < this.f43202m) {
            SparseArray sparseArray = this.f43207r;
            sparseArray.clear();
            sparseArray.put(i11, Float.valueOf(1.0f));
            invalidate();
        }
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setPrimaryColor(int i11) {
        this.f43196g = i11;
    }

    @Override // fusion.p228ds.atom.paging.indicator.PagerIndicator
    public void setSecondaryColor(int i11) {
        this.f43195f = i11;
    }

    public final void setVisibleDotCount(int i11) {
        this.f43202m = i11;
        this.f43199j = i11 + 2;
        Runnable runnable = this.f43210u;
        if (runnable == null) {
            requestLayout();
        } else if (runnable != null) {
            runnable.run();
            invalidate();
        }
    }

    public /* synthetic */ DotsPagerIndicator(Context context, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? (int) (8 * Resources.getSystem().getDisplayMetrics().density) : i11, (i14 & 4) != 0 ? (int) (16 * Resources.getSystem().getDisplayMetrics().density) : i12, (i14 & 8) != 0 ? 0 : i13);
    }
}
