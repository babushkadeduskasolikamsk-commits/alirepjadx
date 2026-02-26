package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.AbstractC1676f;
import androidx.core.view.ViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.material.internal.StaticLayoutBuilderCompat;
import d20.AbstractC13957h;
import d20.C13950a;
import d20.C13953d;
import l10.AbstractC18834a;
import p695w2.AbstractC22626a;
import p802z2.AbstractC23304f;
import t10.AbstractC21671a;

/* renamed from: com.google.android.material.internal.b */
/* loaded from: classes5.dex */
public final class C10939b {

    /* renamed from: t0 */
    public static final boolean f33664t0 = false;

    /* renamed from: u0 */
    public static final Paint f33665u0 = null;

    /* renamed from: A */
    public Typeface f33666A;

    /* renamed from: B */
    public Typeface f33667B;

    /* renamed from: C */
    public Typeface f33668C;

    /* renamed from: D */
    public C13950a f33669D;

    /* renamed from: E */
    public C13950a f33670E;

    /* renamed from: G */
    public CharSequence f33672G;

    /* renamed from: H */
    public CharSequence f33673H;

    /* renamed from: I */
    public boolean f33674I;

    /* renamed from: K */
    public boolean f33676K;

    /* renamed from: L */
    public Bitmap f33677L;

    /* renamed from: M */
    public Paint f33678M;

    /* renamed from: N */
    public float f33679N;

    /* renamed from: O */
    public float f33680O;

    /* renamed from: P */
    public float f33681P;

    /* renamed from: Q */
    public float f33682Q;

    /* renamed from: R */
    public float f33683R;

    /* renamed from: S */
    public int f33684S;

    /* renamed from: T */
    public int[] f33685T;

    /* renamed from: U */
    public boolean f33686U;

    /* renamed from: V */
    public final TextPaint f33687V;

    /* renamed from: W */
    public final TextPaint f33688W;

    /* renamed from: X */
    public TimeInterpolator f33689X;

    /* renamed from: Y */
    public TimeInterpolator f33690Y;

    /* renamed from: Z */
    public float f33691Z;

    /* renamed from: a */
    public final View f33692a;

    /* renamed from: a0 */
    public float f33693a0;

    /* renamed from: b */
    public float f33694b;

    /* renamed from: b0 */
    public float f33695b0;

    /* renamed from: c */
    public boolean f33696c;

    /* renamed from: c0 */
    public ColorStateList f33697c0;

    /* renamed from: d */
    public float f33698d;

    /* renamed from: d0 */
    public float f33699d0;

    /* renamed from: e */
    public float f33700e;

    /* renamed from: e0 */
    public float f33701e0;

    /* renamed from: f */
    public int f33702f;

    /* renamed from: f0 */
    public float f33703f0;

    /* renamed from: g */
    public final Rect f33704g;

    /* renamed from: g0 */
    public ColorStateList f33705g0;

    /* renamed from: h */
    public final Rect f33706h;

    /* renamed from: h0 */
    public float f33707h0;

    /* renamed from: i */
    public final RectF f33708i;

    /* renamed from: i0 */
    public float f33709i0;

    /* renamed from: j0 */
    public float f33711j0;

    /* renamed from: k0 */
    public StaticLayout f33713k0;

    /* renamed from: l0 */
    public float f33715l0;

    /* renamed from: m0 */
    public float f33717m0;

    /* renamed from: n */
    public ColorStateList f33718n;

    /* renamed from: n0 */
    public float f33719n0;

    /* renamed from: o */
    public ColorStateList f33720o;

    /* renamed from: o0 */
    public CharSequence f33721o0;

    /* renamed from: p */
    public int f33722p;

    /* renamed from: q */
    public float f33724q;

    /* renamed from: r */
    public float f33726r;

    /* renamed from: s */
    public float f33728s;

    /* renamed from: t */
    public float f33730t;

    /* renamed from: u */
    public float f33731u;

    /* renamed from: v */
    public float f33732v;

    /* renamed from: w */
    public Typeface f33733w;

    /* renamed from: x */
    public Typeface f33734x;

    /* renamed from: y */
    public Typeface f33735y;

    /* renamed from: z */
    public Typeface f33736z;

    /* renamed from: j */
    public int f33710j = 16;

    /* renamed from: k */
    public int f33712k = 16;

    /* renamed from: l */
    public float f33714l = 15.0f;

    /* renamed from: m */
    public float f33716m = 15.0f;

    /* renamed from: F */
    public TextUtils.TruncateAt f33671F = TextUtils.TruncateAt.END;

    /* renamed from: J */
    public boolean f33675J = true;

    /* renamed from: p0 */
    public int f33723p0 = 1;

    /* renamed from: q0 */
    public float f33725q0 = 0.0f;

    /* renamed from: r0 */
    public float f33727r0 = 1.0f;

    /* renamed from: s0 */
    public int f33729s0 = StaticLayoutBuilderCompat.f33638n;

    /* renamed from: com.google.android.material.internal.b$a */
    public class a implements C13950a.a {
        public a() {
        }

        @Override // d20.C13950a.a
        /* renamed from: a */
        public void mo39101a(Typeface typeface) {
            C10939b.this.m39072l0(typeface);
        }
    }

    /* renamed from: com.google.android.material.internal.b$b */
    public class b implements C13950a.a {
        public b() {
        }

        @Override // d20.C13950a.a
        /* renamed from: a */
        public void mo39101a(Typeface typeface) {
            C10939b.this.m39094w0(typeface);
        }
    }

    public C10939b(View view) {
        this.f33692a = view;
        TextPaint textPaint = new TextPaint(SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR);
        this.f33687V = textPaint;
        this.f33688W = new TextPaint(textPaint);
        this.f33706h = new Rect();
        this.f33704g = new Rect();
        this.f33708i = new RectF();
        this.f33700e = m39057e();
        m39049Y(view.getContext().getResources().getConfiguration());
    }

    /* renamed from: T */
    public static boolean m39008T(float f11, float f12) {
        return Math.abs(f11 - f12) < 1.0E-5f;
    }

    /* renamed from: X */
    public static float m39009X(float f11, float f12, float f13, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f13 = timeInterpolator.getInterpolation(f13);
        }
        return AbstractC18834a.m60534a(f11, f12, f13);
    }

    /* renamed from: a */
    public static int m39010a(int i11, int i12, float f11) {
        float f12 = 1.0f - f11;
        return Color.argb(Math.round((Color.alpha(i11) * f12) + (Color.alpha(i12) * f11)), Math.round((Color.red(i11) * f12) + (Color.red(i12) * f11)), Math.round((Color.green(i11) * f12) + (Color.green(i12) * f11)), Math.round((Color.blue(i11) * f12) + (Color.blue(i12) * f11)));
    }

    /* renamed from: c0 */
    public static boolean m39011c0(Rect rect, int i11, int i12, int i13, int i14) {
        return rect.left == i11 && rect.top == i12 && rect.right == i13 && rect.bottom == i14;
    }

    /* renamed from: A */
    public float m39012A() {
        m39043Q(this.f33688W);
        return (-this.f33688W.ascent()) + this.f33688W.descent();
    }

    /* renamed from: A0 */
    public void m39013A0(float f11) {
        this.f33698d = f11;
        this.f33700e = m39057e();
    }

    /* renamed from: B */
    public int m39014B() {
        return this.f33710j;
    }

    /* renamed from: B0 */
    public void m39015B0(int i11) {
        this.f33729s0 = i11;
    }

    /* renamed from: C */
    public float m39016C() {
        m39043Q(this.f33688W);
        return -this.f33688W.ascent();
    }

    /* renamed from: C0 */
    public final void m39017C0(float f11) throws NoSuchMethodException, SecurityException {
        m39063h(f11);
        boolean z11 = f33664t0 && this.f33679N != 1.0f;
        this.f33676K = z11;
        if (z11) {
            m39075n();
        }
        ViewCompat.m7284p0(this.f33692a);
    }

    /* renamed from: D */
    public float m39018D() {
        return this.f33714l;
    }

    /* renamed from: D0 */
    public void m39019D0(float f11) {
        this.f33725q0 = f11;
    }

    /* renamed from: E */
    public Typeface m39020E() {
        Typeface typeface = this.f33736z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: E0 */
    public void m39021E0(float f11) {
        this.f33727r0 = f11;
    }

    /* renamed from: F */
    public float m39022F() {
        return this.f33694b;
    }

    /* renamed from: F0 */
    public void m39023F0(int i11) {
        if (i11 != this.f33723p0) {
            this.f33723p0 = i11;
            m39067j();
            m39051a0();
        }
    }

    /* renamed from: G */
    public float m39024G() {
        return this.f33700e;
    }

    /* renamed from: G0 */
    public void m39025G0(TimeInterpolator timeInterpolator) {
        this.f33689X = timeInterpolator;
        m39051a0();
    }

    /* renamed from: H */
    public int m39026H() {
        return this.f33729s0;
    }

    /* renamed from: H0 */
    public void m39027H0(boolean z11) {
        this.f33675J = z11;
    }

    /* renamed from: I */
    public int m39028I() {
        StaticLayout staticLayout = this.f33713k0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    /* renamed from: I0 */
    public final boolean m39029I0(int[] iArr) {
        this.f33685T = iArr;
        if (!m39047V()) {
            return false;
        }
        m39051a0();
        return true;
    }

    /* renamed from: J */
    public float m39030J() {
        return this.f33713k0.getSpacingAdd();
    }

    /* renamed from: J0 */
    public void m39031J0(InterfaceC10964v interfaceC10964v) throws NoSuchMethodException, SecurityException {
        if (interfaceC10964v != null) {
            m39053b0(true);
        }
    }

    /* renamed from: K */
    public float m39032K() {
        return this.f33713k0.getSpacingMultiplier();
    }

    /* renamed from: K0 */
    public void m39033K0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f33672G, charSequence)) {
            this.f33672G = charSequence;
            this.f33673H = null;
            m39067j();
            m39051a0();
        }
    }

    /* renamed from: L */
    public int m39034L() {
        return this.f33723p0;
    }

    /* renamed from: L0 */
    public void m39035L0(TimeInterpolator timeInterpolator) {
        this.f33690Y = timeInterpolator;
        m39051a0();
    }

    /* renamed from: M */
    public final Layout.Alignment m39036M() {
        int iM7584b = AbstractC1676f.m7584b(this.f33710j, this.f33674I ? 1 : 0) & 7;
        return iM7584b != 1 ? iM7584b != 5 ? this.f33674I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : this.f33674I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
    }

    /* renamed from: M0 */
    public void m39037M0(TextUtils.TruncateAt truncateAt) {
        this.f33671F = truncateAt;
        m39051a0();
    }

    /* renamed from: N */
    public TimeInterpolator m39038N() {
        return this.f33689X;
    }

    /* renamed from: N0 */
    public void m39039N0(Typeface typeface) {
        boolean zM39074m0 = m39074m0(typeface);
        boolean zM39096x0 = m39096x0(typeface);
        if (zM39074m0 || zM39096x0) {
            m39051a0();
        }
    }

    /* renamed from: O */
    public CharSequence m39040O() {
        return this.f33672G;
    }

    /* renamed from: O0 */
    public final boolean m39041O0() {
        if (this.f33723p0 > 1) {
            return (!this.f33674I || this.f33696c) && !this.f33676K;
        }
        return false;
    }

    /* renamed from: P */
    public final void m39042P(TextPaint textPaint) {
        textPaint.setTextSize(this.f33716m);
        textPaint.setTypeface(this.f33733w);
        textPaint.setLetterSpacing(this.f33707h0);
    }

    /* renamed from: Q */
    public final void m39043Q(TextPaint textPaint) {
        textPaint.setTextSize(this.f33714l);
        textPaint.setTypeface(this.f33736z);
        textPaint.setLetterSpacing(this.f33709i0);
    }

    /* renamed from: R */
    public TextUtils.TruncateAt m39044R() {
        return this.f33671F;
    }

    /* renamed from: S */
    public final void m39045S(float f11) {
        if (this.f33696c) {
            this.f33708i.set(f11 < this.f33700e ? this.f33704g : this.f33706h);
            return;
        }
        this.f33708i.left = m39009X(this.f33704g.left, this.f33706h.left, f11, this.f33689X);
        this.f33708i.top = m39009X(this.f33724q, this.f33726r, f11, this.f33689X);
        this.f33708i.right = m39009X(this.f33704g.right, this.f33706h.right, f11, this.f33689X);
        this.f33708i.bottom = m39009X(this.f33704g.bottom, this.f33706h.bottom, f11, this.f33689X);
    }

    /* renamed from: U */
    public final boolean m39046U() {
        return ViewCompat.m7209H(this.f33692a) == 1;
    }

    /* renamed from: V */
    public final boolean m39047V() {
        ColorStateList colorStateList = this.f33720o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f33718n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* renamed from: W */
    public final boolean m39048W(CharSequence charSequence, boolean z11) {
        return (z11 ? AbstractC23304f.f69372d : AbstractC23304f.f69371c).isRtl(charSequence, 0, charSequence.length());
    }

    /* renamed from: Y */
    public void m39049Y(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f33735y;
            if (typeface != null) {
                this.f33734x = AbstractC13957h.m49427b(configuration, typeface);
            }
            Typeface typeface2 = this.f33667B;
            if (typeface2 != null) {
                this.f33666A = AbstractC13957h.m49427b(configuration, typeface2);
            }
            Typeface typeface3 = this.f33734x;
            if (typeface3 == null) {
                typeface3 = this.f33735y;
            }
            this.f33733w = typeface3;
            Typeface typeface4 = this.f33666A;
            if (typeface4 == null) {
                typeface4 = this.f33667B;
            }
            this.f33736z = typeface4;
            m39053b0(true);
        }
    }

    /* renamed from: Z */
    public final float m39050Z(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* renamed from: a0 */
    public void m39051a0() {
        m39053b0(false);
    }

    /* renamed from: b */
    public final void m39052b(boolean z11) throws NoSuchMethodException, SecurityException {
        StaticLayout staticLayout;
        m39065i(1.0f, z11);
        CharSequence charSequence = this.f33673H;
        if (charSequence != null && (staticLayout = this.f33713k0) != null) {
            this.f33721o0 = TextUtils.ellipsize(charSequence, this.f33687V, staticLayout.getWidth(), this.f33671F);
        }
        CharSequence charSequence2 = this.f33721o0;
        float fM39050Z = 0.0f;
        if (charSequence2 != null) {
            this.f33715l0 = m39050Z(this.f33687V, charSequence2);
        } else {
            this.f33715l0 = 0.0f;
        }
        int iM7584b = AbstractC1676f.m7584b(this.f33712k, this.f33674I ? 1 : 0);
        int i11 = iM7584b & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        if (i11 == 48) {
            this.f33726r = this.f33706h.top;
        } else if (i11 != 80) {
            this.f33726r = this.f33706h.centerY() - ((this.f33687V.descent() - this.f33687V.ascent()) / 2.0f);
        } else {
            this.f33726r = this.f33706h.bottom + this.f33687V.ascent();
        }
        int i12 = iM7584b & 8388615;
        if (i12 == 1) {
            this.f33730t = this.f33706h.centerX() - (this.f33715l0 / 2.0f);
        } else if (i12 != 5) {
            this.f33730t = this.f33706h.left;
        } else {
            this.f33730t = this.f33706h.right - this.f33715l0;
        }
        m39065i(0.0f, z11);
        float height = this.f33713k0 != null ? r10.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f33713k0;
        if (staticLayout2 == null || this.f33723p0 <= 1) {
            CharSequence charSequence3 = this.f33673H;
            if (charSequence3 != null) {
                fM39050Z = m39050Z(this.f33687V, charSequence3);
            }
        } else {
            fM39050Z = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f33713k0;
        this.f33722p = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int iM7584b2 = AbstractC1676f.m7584b(this.f33710j, this.f33674I ? 1 : 0);
        int i13 = iM7584b2 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED;
        if (i13 == 48) {
            this.f33724q = this.f33704g.top;
        } else if (i13 != 80) {
            this.f33724q = this.f33704g.centerY() - (height / 2.0f);
        } else {
            this.f33724q = (this.f33704g.bottom - height) + this.f33687V.descent();
        }
        int i14 = iM7584b2 & 8388615;
        if (i14 == 1) {
            this.f33728s = this.f33704g.centerX() - (fM39050Z / 2.0f);
        } else if (i14 != 5) {
            this.f33728s = this.f33704g.left;
        } else {
            this.f33728s = this.f33704g.right - fM39050Z;
        }
        m39067j();
        m39017C0(this.f33694b);
    }

    /* renamed from: b0 */
    public void m39053b0(boolean z11) throws NoSuchMethodException, SecurityException {
        if ((this.f33692a.getHeight() <= 0 || this.f33692a.getWidth() <= 0) && !z11) {
            return;
        }
        m39052b(z11);
        m39054c();
    }

    /* renamed from: c */
    public final void m39054c() throws NoSuchMethodException, SecurityException {
        m39061g(this.f33694b);
    }

    /* renamed from: d */
    public final float m39055d(float f11) {
        float f12 = this.f33700e;
        return f11 <= f12 ? AbstractC18834a.m60535b(1.0f, 0.0f, this.f33698d, f12, f11) : AbstractC18834a.m60535b(0.0f, 1.0f, f12, 1.0f, f11);
    }

    /* renamed from: d0 */
    public void m39056d0(ColorStateList colorStateList) {
        if (this.f33720o == colorStateList && this.f33718n == colorStateList) {
            return;
        }
        this.f33720o = colorStateList;
        this.f33718n = colorStateList;
        m39051a0();
    }

    /* renamed from: e */
    public final float m39057e() {
        float f11 = this.f33698d;
        return f11 + ((1.0f - f11) * 0.5f);
    }

    /* renamed from: e0 */
    public void m39058e0(int i11, int i12, int i13, int i14) {
        if (m39011c0(this.f33706h, i11, i12, i13, i14)) {
            return;
        }
        this.f33706h.set(i11, i12, i13, i14);
        this.f33686U = true;
    }

    /* renamed from: f */
    public final boolean m39059f(CharSequence charSequence) {
        boolean zM39046U = m39046U();
        return this.f33675J ? m39048W(charSequence, zM39046U) : zM39046U;
    }

    /* renamed from: f0 */
    public void m39060f0(Rect rect) {
        m39058e0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: g */
    public final void m39061g(float f11) throws NoSuchMethodException, SecurityException {
        float f12;
        m39045S(f11);
        if (!this.f33696c) {
            this.f33731u = m39009X(this.f33728s, this.f33730t, f11, this.f33689X);
            this.f33732v = m39009X(this.f33724q, this.f33726r, f11, this.f33689X);
            m39017C0(f11);
            f12 = f11;
        } else if (f11 < this.f33700e) {
            this.f33731u = this.f33728s;
            this.f33732v = this.f33724q;
            m39017C0(0.0f);
            f12 = 0.0f;
        } else {
            this.f33731u = this.f33730t;
            this.f33732v = this.f33726r - Math.max(0, this.f33702f);
            m39017C0(1.0f);
            f12 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AbstractC18834a.f54914b;
        m39064h0(1.0f - m39009X(0.0f, 1.0f, 1.0f - f11, timeInterpolator));
        m39086s0(m39009X(1.0f, 0.0f, f11, timeInterpolator));
        if (this.f33720o != this.f33718n) {
            this.f33687V.setColor(m39010a(m39097y(), m39093w(), f12));
        } else {
            this.f33687V.setColor(m39093w());
        }
        float f13 = this.f33707h0;
        float f14 = this.f33709i0;
        if (f13 != f14) {
            this.f33687V.setLetterSpacing(m39009X(f14, f13, f11, timeInterpolator));
        } else {
            this.f33687V.setLetterSpacing(f13);
        }
        this.f33681P = m39009X(this.f33699d0, this.f33691Z, f11, null);
        this.f33682Q = m39009X(this.f33701e0, this.f33693a0, f11, null);
        this.f33683R = m39009X(this.f33703f0, this.f33695b0, f11, null);
        int iM39010a = m39010a(m39095x(this.f33705g0), m39095x(this.f33697c0), f11);
        this.f33684S = iM39010a;
        this.f33687V.setShadowLayer(this.f33681P, this.f33682Q, this.f33683R, iM39010a);
        if (this.f33696c) {
            this.f33687V.setAlpha((int) (m39055d(f11) * this.f33687V.getAlpha()));
        }
        ViewCompat.m7284p0(this.f33692a);
    }

    /* renamed from: g0 */
    public void m39062g0(int i11) {
        C13953d c13953d = new C13953d(this.f33692a.getContext(), i11);
        if (c13953d.m49416i() != null) {
            this.f33720o = c13953d.m49416i();
        }
        if (c13953d.m49417j() != 0.0f) {
            this.f33716m = c13953d.m49417j();
        }
        ColorStateList colorStateList = c13953d.f41386c;
        if (colorStateList != null) {
            this.f33697c0 = colorStateList;
        }
        this.f33693a0 = c13953d.f41391h;
        this.f33695b0 = c13953d.f41392i;
        this.f33691Z = c13953d.f41393j;
        this.f33707h0 = c13953d.f41395l;
        C13950a c13950a = this.f33670E;
        if (c13950a != null) {
            c13950a.m49389c();
        }
        this.f33670E = new C13950a(new a(), c13953d.m49412e());
        c13953d.m49415h(this.f33692a.getContext(), this.f33670E);
        m39051a0();
    }

    /* renamed from: h */
    public final void m39063h(float f11) throws NoSuchMethodException, SecurityException {
        m39065i(f11, false);
    }

    /* renamed from: h0 */
    public final void m39064h0(float f11) {
        this.f33717m0 = f11;
        ViewCompat.m7284p0(this.f33692a);
    }

    /* renamed from: i */
    public final void m39065i(float f11, boolean z11) throws NoSuchMethodException, SecurityException {
        float f12;
        float f13;
        Typeface typeface;
        if (this.f33672G == null) {
            return;
        }
        float fWidth = this.f33706h.width();
        float fWidth2 = this.f33704g.width();
        if (m39008T(f11, 1.0f)) {
            f12 = this.f33716m;
            f13 = this.f33707h0;
            this.f33679N = 1.0f;
            typeface = this.f33733w;
        } else {
            float f14 = this.f33714l;
            float f15 = this.f33709i0;
            Typeface typeface2 = this.f33736z;
            if (m39008T(f11, 0.0f)) {
                this.f33679N = 1.0f;
            } else {
                this.f33679N = m39009X(this.f33714l, this.f33716m, f11, this.f33690Y) / this.f33714l;
            }
            float f16 = this.f33716m / this.f33714l;
            fWidth = (z11 || this.f33696c || fWidth2 * f16 <= fWidth) ? fWidth2 : Math.min(fWidth / f16, fWidth2);
            f12 = f14;
            f13 = f15;
            typeface = typeface2;
        }
        if (fWidth > 0.0f) {
            boolean z12 = this.f33680O != f12;
            boolean z13 = this.f33711j0 != f13;
            boolean z14 = this.f33668C != typeface;
            StaticLayout staticLayout = this.f33713k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f33686U;
            this.f33680O = f12;
            this.f33711j0 = f13;
            this.f33668C = typeface;
            this.f33686U = false;
            this.f33687V.setLinearText(this.f33679N != 1.0f);
            z = z15;
        }
        if (this.f33673H == null || z) {
            this.f33687V.setTextSize(this.f33680O);
            this.f33687V.setTypeface(this.f33668C);
            this.f33687V.setLetterSpacing(this.f33711j0);
            this.f33674I = m39059f(this.f33672G);
            StaticLayout staticLayoutM39069k = m39069k(m39041O0() ? this.f33723p0 : 1, fWidth, this.f33674I);
            this.f33713k0 = staticLayoutM39069k;
            this.f33673H = staticLayoutM39069k.getText();
        }
    }

    /* renamed from: i0 */
    public void m39066i0(ColorStateList colorStateList) {
        if (this.f33720o != colorStateList) {
            this.f33720o = colorStateList;
            m39051a0();
        }
    }

    /* renamed from: j */
    public final void m39067j() {
        Bitmap bitmap = this.f33677L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f33677L = null;
        }
    }

    /* renamed from: j0 */
    public void m39068j0(int i11) {
        if (this.f33712k != i11) {
            this.f33712k = i11;
            m39051a0();
        }
    }

    /* renamed from: k */
    public final StaticLayout m39069k(int i11, float f11, boolean z11) throws NoSuchMethodException, SecurityException {
        StaticLayout staticLayoutM38969a = null;
        try {
            staticLayoutM38969a = StaticLayoutBuilderCompat.m38968c(this.f33672G, this.f33687V, (int) f11).m38972e(this.f33671F).m38975h(z11).m38971d(i11 == 1 ? Layout.Alignment.ALIGN_NORMAL : m39036M()).m38974g(false).m38977j(i11).m38976i(this.f33725q0, this.f33727r0).m38973f(this.f33729s0).m38978k(null).m38969a();
        } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException e11) {
            Log.e("CollapsingTextHelper", e11.getCause().getMessage(), e11);
        }
        return (StaticLayout) AbstractC1614i.m7168g(staticLayoutM38969a);
    }

    /* renamed from: k0 */
    public void m39070k0(float f11) {
        if (this.f33716m != f11) {
            this.f33716m = f11;
            m39051a0();
        }
    }

    /* renamed from: l */
    public void m39071l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f33673H == null || this.f33708i.width() <= 0.0f || this.f33708i.height() <= 0.0f) {
            return;
        }
        this.f33687V.setTextSize(this.f33680O);
        float f11 = this.f33731u;
        float f12 = this.f33732v;
        boolean z11 = this.f33676K && this.f33677L != null;
        float f13 = this.f33679N;
        if (f13 != 1.0f && !this.f33696c) {
            canvas.scale(f13, f13, f11, f12);
        }
        if (z11) {
            canvas.drawBitmap(this.f33677L, f11, f12, this.f33678M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m39041O0() || (this.f33696c && this.f33694b <= this.f33700e)) {
            canvas.translate(f11, f12);
            this.f33713k0.draw(canvas);
        } else {
            m39073m(canvas, this.f33731u - this.f33713k0.getLineStart(0), f12);
        }
        canvas.restoreToCount(iSave);
    }

    /* renamed from: l0 */
    public void m39072l0(Typeface typeface) {
        if (m39074m0(typeface)) {
            m39051a0();
        }
    }

    /* renamed from: m */
    public final void m39073m(Canvas canvas, float f11, float f12) {
        int alpha = this.f33687V.getAlpha();
        canvas.translate(f11, f12);
        if (!this.f33696c) {
            this.f33687V.setAlpha((int) (this.f33719n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f33687V;
                textPaint.setShadowLayer(this.f33681P, this.f33682Q, this.f33683R, AbstractC21671a.m69416a(this.f33684S, textPaint.getAlpha()));
            }
            this.f33713k0.draw(canvas);
        }
        if (!this.f33696c) {
            this.f33687V.setAlpha((int) (this.f33717m0 * alpha));
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            TextPaint textPaint2 = this.f33687V;
            textPaint2.setShadowLayer(this.f33681P, this.f33682Q, this.f33683R, AbstractC21671a.m69416a(this.f33684S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f33713k0.getLineBaseline(0);
        CharSequence charSequence = this.f33721o0;
        float f13 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f13, this.f33687V);
        if (i11 >= 31) {
            this.f33687V.setShadowLayer(this.f33681P, this.f33682Q, this.f33683R, this.f33684S);
        }
        if (this.f33696c) {
            return;
        }
        String strTrim = this.f33721o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f33687V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f33713k0.getLineEnd(0), str.length()), 0.0f, f13, (Paint) this.f33687V);
    }

    /* renamed from: m0 */
    public final boolean m39074m0(Typeface typeface) {
        C13950a c13950a = this.f33670E;
        if (c13950a != null) {
            c13950a.m49389c();
        }
        if (this.f33735y == typeface) {
            return false;
        }
        this.f33735y = typeface;
        Typeface typefaceM49427b = AbstractC13957h.m49427b(this.f33692a.getContext().getResources().getConfiguration(), typeface);
        this.f33734x = typefaceM49427b;
        if (typefaceM49427b == null) {
            typefaceM49427b = this.f33735y;
        }
        this.f33733w = typefaceM49427b;
        return true;
    }

    /* renamed from: n */
    public final void m39075n() throws NoSuchMethodException, SecurityException {
        if (this.f33677L != null || this.f33704g.isEmpty() || TextUtils.isEmpty(this.f33673H)) {
            return;
        }
        m39061g(0.0f);
        int width = this.f33713k0.getWidth();
        int height = this.f33713k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f33677L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f33713k0.draw(new Canvas(this.f33677L));
        if (this.f33678M == null) {
            this.f33678M = new Paint(3);
        }
    }

    /* renamed from: n0 */
    public void m39076n0(int i11) {
        this.f33702f = i11;
    }

    /* renamed from: o */
    public void m39077o(RectF rectF, int i11, int i12) {
        this.f33674I = m39059f(this.f33672G);
        rectF.left = Math.max(m39085s(i11, i12), this.f33706h.left);
        rectF.top = this.f33706h.top;
        rectF.right = Math.min(m39087t(rectF, i11, i12), this.f33706h.right);
        rectF.bottom = this.f33706h.top + m39083r();
    }

    /* renamed from: o0 */
    public void m39078o0(int i11, int i12, int i13, int i14) {
        if (m39011c0(this.f33704g, i11, i12, i13, i14)) {
            return;
        }
        this.f33704g.set(i11, i12, i13, i14);
        this.f33686U = true;
    }

    /* renamed from: p */
    public ColorStateList m39079p() {
        return this.f33720o;
    }

    /* renamed from: p0 */
    public void m39080p0(Rect rect) {
        m39078o0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: q */
    public int m39081q() {
        return this.f33712k;
    }

    /* renamed from: q0 */
    public void m39082q0(float f11) {
        if (this.f33709i0 != f11) {
            this.f33709i0 = f11;
            m39051a0();
        }
    }

    /* renamed from: r */
    public float m39083r() {
        m39042P(this.f33688W);
        return -this.f33688W.ascent();
    }

    /* renamed from: r0 */
    public void m39084r0(int i11) {
        C13953d c13953d = new C13953d(this.f33692a.getContext(), i11);
        if (c13953d.m49416i() != null) {
            this.f33718n = c13953d.m49416i();
        }
        if (c13953d.m49417j() != 0.0f) {
            this.f33714l = c13953d.m49417j();
        }
        ColorStateList colorStateList = c13953d.f41386c;
        if (colorStateList != null) {
            this.f33705g0 = colorStateList;
        }
        this.f33701e0 = c13953d.f41391h;
        this.f33703f0 = c13953d.f41392i;
        this.f33699d0 = c13953d.f41393j;
        this.f33709i0 = c13953d.f41395l;
        C13950a c13950a = this.f33669D;
        if (c13950a != null) {
            c13950a.m49389c();
        }
        this.f33669D = new C13950a(new b(), c13953d.m49412e());
        c13953d.m49415h(this.f33692a.getContext(), this.f33669D);
        m39051a0();
    }

    /* renamed from: s */
    public final float m39085s(int i11, int i12) {
        return (i12 == 17 || (i12 & 7) == 1) ? (i11 / 2.0f) - (this.f33715l0 / 2.0f) : ((i12 & 8388613) == 8388613 || (i12 & 5) == 5) ? this.f33674I ? this.f33706h.left : this.f33706h.right - this.f33715l0 : this.f33674I ? this.f33706h.right - this.f33715l0 : this.f33706h.left;
    }

    /* renamed from: s0 */
    public final void m39086s0(float f11) {
        this.f33719n0 = f11;
        ViewCompat.m7284p0(this.f33692a);
    }

    /* renamed from: t */
    public final float m39087t(RectF rectF, int i11, int i12) {
        return (i12 == 17 || (i12 & 7) == 1) ? (i11 / 2.0f) + (this.f33715l0 / 2.0f) : ((i12 & 8388613) == 8388613 || (i12 & 5) == 5) ? this.f33674I ? rectF.left + this.f33715l0 : this.f33706h.right : this.f33674I ? this.f33706h.right : rectF.left + this.f33715l0;
    }

    /* renamed from: t0 */
    public void m39088t0(ColorStateList colorStateList) {
        if (this.f33718n != colorStateList) {
            this.f33718n = colorStateList;
            m39051a0();
        }
    }

    /* renamed from: u */
    public float m39089u() {
        return this.f33716m;
    }

    /* renamed from: u0 */
    public void m39090u0(int i11) {
        if (this.f33710j != i11) {
            this.f33710j = i11;
            m39051a0();
        }
    }

    /* renamed from: v */
    public Typeface m39091v() {
        Typeface typeface = this.f33733w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    /* renamed from: v0 */
    public void m39092v0(float f11) {
        if (this.f33714l != f11) {
            this.f33714l = f11;
            m39051a0();
        }
    }

    /* renamed from: w */
    public int m39093w() {
        return m39095x(this.f33720o);
    }

    /* renamed from: w0 */
    public void m39094w0(Typeface typeface) {
        if (m39096x0(typeface)) {
            m39051a0();
        }
    }

    /* renamed from: x */
    public final int m39095x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f33685T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* renamed from: x0 */
    public final boolean m39096x0(Typeface typeface) {
        C13950a c13950a = this.f33669D;
        if (c13950a != null) {
            c13950a.m49389c();
        }
        if (this.f33667B == typeface) {
            return false;
        }
        this.f33667B = typeface;
        Typeface typefaceM49427b = AbstractC13957h.m49427b(this.f33692a.getContext().getResources().getConfiguration(), typeface);
        this.f33666A = typefaceM49427b;
        if (typefaceM49427b == null) {
            typefaceM49427b = this.f33667B;
        }
        this.f33736z = typefaceM49427b;
        return true;
    }

    /* renamed from: y */
    public final int m39097y() {
        return m39095x(this.f33718n);
    }

    /* renamed from: y0 */
    public void m39098y0(float f11) {
        float fM72047b = AbstractC22626a.m72047b(f11, 0.0f, 1.0f);
        if (fM72047b != this.f33694b) {
            this.f33694b = fM72047b;
            m39054c();
        }
    }

    /* renamed from: z */
    public int m39099z() {
        return this.f33722p;
    }

    /* renamed from: z0 */
    public void m39100z0(boolean z11) {
        this.f33696c = z11;
    }
}
