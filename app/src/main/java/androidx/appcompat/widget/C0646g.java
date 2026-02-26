package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0645f0;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18817c;
import p378l0.AbstractC18818d;
import p378l0.AbstractC18819e;
import p404m0.AbstractC19008a;
import p598s2.AbstractC21373b;

/* renamed from: androidx.appcompat.widget.g */
/* loaded from: classes.dex */
public final class C0646g {

    /* renamed from: b */
    public static final PorterDuff.Mode f2355b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static C0646g f2356c;

    /* renamed from: a */
    public C0645f0 f2357a;

    /* renamed from: androidx.appcompat.widget.g$a */
    public class a implements C0645f0.f {

        /* renamed from: a */
        public final int[] f2358a = {AbstractC18819e.f54525R, AbstractC18819e.f54523P, AbstractC18819e.f54527a};

        /* renamed from: b */
        public final int[] f2359b = {AbstractC18819e.f54541o, AbstractC18819e.f54509B, AbstractC18819e.f54546t, AbstractC18819e.f54542p, AbstractC18819e.f54543q, AbstractC18819e.f54545s, AbstractC18819e.f54544r};

        /* renamed from: c */
        public final int[] f2360c = {AbstractC18819e.f54522O, AbstractC18819e.f54524Q, AbstractC18819e.f54537k, AbstractC18819e.f54518K, AbstractC18819e.f54519L, AbstractC18819e.f54520M, AbstractC18819e.f54521N};

        /* renamed from: d */
        public final int[] f2361d = {AbstractC18819e.f54549w, AbstractC18819e.f54535i, AbstractC18819e.f54548v};

        /* renamed from: e */
        public final int[] f2362e = {AbstractC18819e.f54517J, AbstractC18819e.f54526S};

        /* renamed from: f */
        public final int[] f2363f = {AbstractC18819e.f54529c, AbstractC18819e.f54533g, AbstractC18819e.f54530d, AbstractC18819e.f54534h};

        @Override // androidx.appcompat.widget.C0645f0.f
        /* renamed from: a */
        public Drawable mo2242a(C0645f0 c0645f0, Context context, int i11) {
            if (i11 == AbstractC18819e.f54536j) {
                return new LayerDrawable(new Drawable[]{c0645f0.m2227j(context, AbstractC18819e.f54535i), c0645f0.m2227j(context, AbstractC18819e.f54537k)});
            }
            if (i11 == AbstractC18819e.f54551y) {
                return m2262l(c0645f0, context, AbstractC18818d.f54501g);
            }
            if (i11 == AbstractC18819e.f54550x) {
                return m2262l(c0645f0, context, AbstractC18818d.f54502h);
            }
            if (i11 == AbstractC18819e.f54552z) {
                return m2262l(c0645f0, context, AbstractC18818d.f54503i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0645f0.f
        /* renamed from: b */
        public ColorStateList mo2243b(Context context, int i11) {
            if (i11 == AbstractC18819e.f54539m) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54491e);
            }
            if (i11 == AbstractC18819e.f54516I) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54494h);
            }
            if (i11 == AbstractC18819e.f54515H) {
                return m2261k(context);
            }
            if (i11 == AbstractC18819e.f54532f) {
                return m2260j(context);
            }
            if (i11 == AbstractC18819e.f54528b) {
                return m2257g(context);
            }
            if (i11 == AbstractC18819e.f54531e) {
                return m2259i(context);
            }
            if (i11 == AbstractC18819e.f54511D || i11 == AbstractC18819e.f54512E) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54493g);
            }
            if (m2256f(this.f2359b, i11)) {
                return AbstractC0655k0.m2322e(context, AbstractC18815a.f54480u);
            }
            if (m2256f(this.f2362e, i11)) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54490d);
            }
            if (m2256f(this.f2363f, i11)) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54489c);
            }
            if (i11 == AbstractC18819e.f54508A) {
                return AbstractC19008a.m60965a(context, AbstractC18817c.f54492f);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[RETURN] */
        @Override // androidx.appcompat.widget.C0645f0.f
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo2244c(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0646g.m2247a()
                int[] r1 = r6.f2358a
                boolean r1 = r6.m2256f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = p378l0.AbstractC18815a.f54480u
            L11:
                r1 = r0
            L12:
                r0 = -1
                r5 = 1
                goto L50
            L15:
                int[] r1 = r6.f2360c
                boolean r1 = r6.m2256f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = p378l0.AbstractC18815a.f54478s
                goto L11
            L20:
                int[] r1 = r6.f2361d
                boolean r1 = r6.m2256f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r8 = 16842801(0x1010031, float:2.3693695E-38)
                goto L12
            L32:
                int r1 = p378l0.AbstractC18819e.f54547u
                if (r8 != r1) goto L47
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r1 = r0
                r5 = 1
                r0 = r8
                r8 = 16842800(0x1010030, float:2.3693693E-38)
                goto L50
            L47:
                int r1 = p378l0.AbstractC18819e.f54538l
                if (r8 != r1) goto L4c
                goto L2d
            L4c:
                r1 = r0
                r8 = 0
                r0 = -1
                r5 = 0
            L50:
                if (r5 == 0) goto L67
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.AbstractC0655k0.m2320c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0646g.m2249e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L66
                r9.setAlpha(r0)
            L66:
                return r2
            L67:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0646g.a.mo2244c(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.C0645f0.f
        /* renamed from: d */
        public PorterDuff.Mode mo2245d(int i11) {
            if (i11 == AbstractC18819e.f54515H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0645f0.f
        /* renamed from: e */
        public boolean mo2246e(Context context, int i11, Drawable drawable) {
            if (i11 == AbstractC18819e.f54510C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m2263m(layerDrawable.findDrawableByLayerId(R.id.background), AbstractC0655k0.m2320c(context, AbstractC18815a.f54480u), C0646g.f2355b);
                m2263m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), AbstractC0655k0.m2320c(context, AbstractC18815a.f54480u), C0646g.f2355b);
                m2263m(layerDrawable.findDrawableByLayerId(R.id.progress), AbstractC0655k0.m2320c(context, AbstractC18815a.f54478s), C0646g.f2355b);
                return true;
            }
            if (i11 != AbstractC18819e.f54551y && i11 != AbstractC18819e.f54550x && i11 != AbstractC18819e.f54552z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m2263m(layerDrawable2.findDrawableByLayerId(R.id.background), AbstractC0655k0.m2319b(context, AbstractC18815a.f54480u), C0646g.f2355b);
            m2263m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), AbstractC0655k0.m2320c(context, AbstractC18815a.f54478s), C0646g.f2355b);
            m2263m(layerDrawable2.findDrawableByLayerId(R.id.progress), AbstractC0655k0.m2320c(context, AbstractC18815a.f54478s), C0646g.f2355b);
            return true;
        }

        /* renamed from: f */
        public final boolean m2256f(int[] iArr, int i11) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        public final ColorStateList m2257g(Context context) {
            return m2258h(context, 0);
        }

        /* renamed from: h */
        public final ColorStateList m2258h(Context context, int i11) {
            int iM2320c = AbstractC0655k0.m2320c(context, AbstractC18815a.f54479t);
            return new ColorStateList(new int[][]{AbstractC0655k0.f2402b, AbstractC0655k0.f2405e, AbstractC0655k0.f2403c, AbstractC0655k0.f2409i}, new int[]{AbstractC0655k0.m2319b(context, AbstractC18815a.f54477r), AbstractC21373b.m68582g(iM2320c, i11), AbstractC21373b.m68582g(iM2320c, i11), i11});
        }

        /* renamed from: i */
        public final ColorStateList m2259i(Context context) {
            return m2258h(context, AbstractC0655k0.m2320c(context, AbstractC18815a.f54476q));
        }

        /* renamed from: j */
        public final ColorStateList m2260j(Context context) {
            return m2258h(context, AbstractC0655k0.m2320c(context, AbstractC18815a.f54477r));
        }

        /* renamed from: k */
        public final ColorStateList m2261k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM2322e = AbstractC0655k0.m2322e(context, AbstractC18815a.f54482w);
            if (colorStateListM2322e == null || !colorStateListM2322e.isStateful()) {
                iArr[0] = AbstractC0655k0.f2402b;
                iArr2[0] = AbstractC0655k0.m2319b(context, AbstractC18815a.f54482w);
                iArr[1] = AbstractC0655k0.f2406f;
                iArr2[1] = AbstractC0655k0.m2320c(context, AbstractC18815a.f54478s);
                iArr[2] = AbstractC0655k0.f2409i;
                iArr2[2] = AbstractC0655k0.m2320c(context, AbstractC18815a.f54482w);
            } else {
                int[] iArr3 = AbstractC0655k0.f2402b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM2322e.getColorForState(iArr3, 0);
                iArr[1] = AbstractC0655k0.f2406f;
                iArr2[1] = AbstractC0655k0.m2320c(context, AbstractC18815a.f54478s);
                iArr[2] = AbstractC0655k0.f2409i;
                iArr2[2] = colorStateListM2322e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        public final LayerDrawable m2262l(C0645f0 c0645f0, Context context, int i11) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i11);
            Drawable drawableM2227j = c0645f0.m2227j(context, AbstractC18819e.f54513F);
            Drawable drawableM2227j2 = c0645f0.m2227j(context, AbstractC18819e.f54514G);
            if ((drawableM2227j instanceof BitmapDrawable) && drawableM2227j.getIntrinsicWidth() == dimensionPixelSize && drawableM2227j.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM2227j;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM2227j.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM2227j.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM2227j2 instanceof BitmapDrawable) && drawableM2227j2.getIntrinsicWidth() == dimensionPixelSize && drawableM2227j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM2227j2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM2227j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM2227j2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        /* renamed from: m */
        public final void m2263m(Drawable drawable, int i11, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C0646g.f2355b;
            }
            drawableMutate.setColorFilter(C0646g.m2249e(i11, mode));
        }
    }

    /* renamed from: b */
    public static synchronized C0646g m2248b() {
        try {
            if (f2356c == null) {
                m2250h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f2356c;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m2249e(int i11, PorterDuff.Mode mode) {
        return C0645f0.m2217l(i11, mode);
    }

    /* renamed from: h */
    public static synchronized void m2250h() {
        if (f2356c == null) {
            C0646g c0646g = new C0646g();
            f2356c = c0646g;
            c0646g.f2357a = C0645f0.m2216h();
            f2356c.f2357a.m2235u(new a());
        }
    }

    /* renamed from: i */
    public static void m2251i(Drawable drawable, C0659m0 c0659m0, int[] iArr) {
        C0645f0.m2220w(drawable, c0659m0, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable m2252c(Context context, int i11) {
        return this.f2357a.m2227j(context, i11);
    }

    /* renamed from: d */
    public synchronized Drawable m2253d(Context context, int i11, boolean z11) {
        return this.f2357a.m2228k(context, i11, z11);
    }

    /* renamed from: f */
    public synchronized ColorStateList m2254f(Context context, int i11) {
        return this.f2357a.m2229m(context, i11);
    }

    /* renamed from: g */
    public synchronized void m2255g(Context context) {
        this.f2357a.m2233s(context);
    }
}
