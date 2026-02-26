package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import e20.AbstractC14121b;
import e20.C14120a;
import g20.InterfaceC14705n;
import k10.AbstractC17635c;
import k10.AbstractC17645m;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;

/* renamed from: com.google.android.material.button.a */
/* loaded from: classes5.dex */
public class C10834a {

    /* renamed from: u */
    public static final boolean f33023u;

    /* renamed from: v */
    public static final boolean f33024v;

    /* renamed from: a */
    public final MaterialButton f33025a;

    /* renamed from: b */
    public C11020a f33026b;

    /* renamed from: c */
    public int f33027c;

    /* renamed from: d */
    public int f33028d;

    /* renamed from: e */
    public int f33029e;

    /* renamed from: f */
    public int f33030f;

    /* renamed from: g */
    public int f33031g;

    /* renamed from: h */
    public int f33032h;

    /* renamed from: i */
    public PorterDuff.Mode f33033i;

    /* renamed from: j */
    public ColorStateList f33034j;

    /* renamed from: k */
    public ColorStateList f33035k;

    /* renamed from: l */
    public ColorStateList f33036l;

    /* renamed from: m */
    public Drawable f33037m;

    /* renamed from: q */
    public boolean f33041q;

    /* renamed from: s */
    public LayerDrawable f33043s;

    /* renamed from: t */
    public int f33044t;

    /* renamed from: n */
    public boolean f33038n = false;

    /* renamed from: o */
    public boolean f33039o = false;

    /* renamed from: p */
    public boolean f33040p = false;

    /* renamed from: r */
    public boolean f33042r = true;

    static {
        int i11 = Build.VERSION.SDK_INT;
        f33023u = true;
        f33024v = i11 <= 22;
    }

    public C10834a(MaterialButton materialButton, C11020a c11020a) {
        this.f33025a = materialButton;
        this.f33026b = c11020a;
    }

    /* renamed from: A */
    public void m38295A(boolean z11) {
        this.f33038n = z11;
        m38305K();
    }

    /* renamed from: B */
    public void m38296B(ColorStateList colorStateList) {
        if (this.f33035k != colorStateList) {
            this.f33035k = colorStateList;
            m38305K();
        }
    }

    /* renamed from: C */
    public void m38297C(int i11) {
        if (this.f33032h != i11) {
            this.f33032h = i11;
            m38305K();
        }
    }

    /* renamed from: D */
    public void m38298D(ColorStateList colorStateList) {
        if (this.f33034j != colorStateList) {
            this.f33034j = colorStateList;
            if (m38312f() != null) {
                AbstractC21672a.m69444o(m38312f(), this.f33034j);
            }
        }
    }

    /* renamed from: E */
    public void m38299E(PorterDuff.Mode mode) {
        if (this.f33033i != mode) {
            this.f33033i = mode;
            if (m38312f() == null || this.f33033i == null) {
                return;
            }
            AbstractC21672a.m69445p(m38312f(), this.f33033i);
        }
    }

    /* renamed from: F */
    public void m38300F(boolean z11) {
        this.f33042r = z11;
    }

    /* renamed from: G */
    public final void m38301G(int i11, int i12) {
        int iM7221N = ViewCompat.m7221N(this.f33025a);
        int paddingTop = this.f33025a.getPaddingTop();
        int iM7219M = ViewCompat.m7219M(this.f33025a);
        int paddingBottom = this.f33025a.getPaddingBottom();
        int i13 = this.f33029e;
        int i14 = this.f33030f;
        this.f33030f = i12;
        this.f33029e = i11;
        if (!this.f33039o) {
            m38302H();
        }
        ViewCompat.m7234T0(this.f33025a, iM7221N, (paddingTop + i11) - i13, iM7219M, (paddingBottom + i12) - i14);
    }

    /* renamed from: H */
    public final void m38302H() {
        this.f33025a.setInternalBackground(m38307a());
        MaterialShapeDrawable materialShapeDrawableM38312f = m38312f();
        if (materialShapeDrawableM38312f != null) {
            materialShapeDrawableM38312f.setElevation(this.f33044t);
            materialShapeDrawableM38312f.setState(this.f33025a.getDrawableState());
        }
    }

    /* renamed from: I */
    public final void m38303I(C11020a c11020a) {
        if (f33024v && !this.f33039o) {
            int iM7221N = ViewCompat.m7221N(this.f33025a);
            int paddingTop = this.f33025a.getPaddingTop();
            int iM7219M = ViewCompat.m7219M(this.f33025a);
            int paddingBottom = this.f33025a.getPaddingBottom();
            m38302H();
            ViewCompat.m7234T0(this.f33025a, iM7221N, paddingTop, iM7219M, paddingBottom);
            return;
        }
        if (m38312f() != null) {
            m38312f().setShapeAppearanceModel(c11020a);
        }
        if (m38320n() != null) {
            m38320n().setShapeAppearanceModel(c11020a);
        }
        if (m38311e() != null) {
            m38311e().setShapeAppearanceModel(c11020a);
        }
    }

    /* renamed from: J */
    public void m38304J(int i11, int i12) {
        Drawable drawable = this.f33037m;
        if (drawable != null) {
            drawable.setBounds(this.f33027c, this.f33029e, i12 - this.f33028d, i11 - this.f33030f);
        }
    }

    /* renamed from: K */
    public final void m38305K() {
        MaterialShapeDrawable materialShapeDrawableM38312f = m38312f();
        MaterialShapeDrawable materialShapeDrawableM38320n = m38320n();
        if (materialShapeDrawableM38312f != null) {
            materialShapeDrawableM38312f.m39466F(this.f33032h, this.f33035k);
            if (materialShapeDrawableM38320n != null) {
                materialShapeDrawableM38320n.m39465E(this.f33032h, this.f33038n ? AbstractC21671a.m69419d(this.f33025a, AbstractC17635c.f50894s) : 0);
            }
        }
    }

    /* renamed from: L */
    public final InsetDrawable m38306L(Drawable drawable) {
        return new InsetDrawable(drawable, this.f33027c, this.f33029e, this.f33028d, this.f33030f);
    }

    /* renamed from: a */
    public final Drawable m38307a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f33026b);
        materialShapeDrawable.m39485v(this.f33025a.getContext());
        AbstractC21672a.m69444o(materialShapeDrawable, this.f33034j);
        PorterDuff.Mode mode = this.f33033i;
        if (mode != null) {
            AbstractC21672a.m69445p(materialShapeDrawable, mode);
        }
        materialShapeDrawable.m39466F(this.f33032h, this.f33035k);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f33026b);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.m39465E(this.f33032h, this.f33038n ? AbstractC21671a.m69419d(this.f33025a, AbstractC17635c.f50894s) : 0);
        if (f33023u) {
            MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(this.f33026b);
            this.f33037m = materialShapeDrawable3;
            AbstractC21672a.m69443n(materialShapeDrawable3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(AbstractC14121b.m49897e(this.f33036l), m38306L(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f33037m);
            this.f33043s = rippleDrawable;
            return rippleDrawable;
        }
        C14120a c14120a = new C14120a(this.f33026b);
        this.f33037m = c14120a;
        AbstractC21672a.m69444o(c14120a, AbstractC14121b.m49897e(this.f33036l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f33037m});
        this.f33043s = layerDrawable;
        return m38306L(layerDrawable);
    }

    /* renamed from: b */
    public int m38308b() {
        return this.f33031g;
    }

    /* renamed from: c */
    public int m38309c() {
        return this.f33030f;
    }

    /* renamed from: d */
    public int m38310d() {
        return this.f33029e;
    }

    /* renamed from: e */
    public InterfaceC14705n m38311e() {
        LayerDrawable layerDrawable = this.f33043s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f33043s.getNumberOfLayers() > 2 ? (InterfaceC14705n) this.f33043s.getDrawable(2) : (InterfaceC14705n) this.f33043s.getDrawable(1);
    }

    /* renamed from: f */
    public MaterialShapeDrawable m38312f() {
        return m38313g(false);
    }

    /* renamed from: g */
    public final MaterialShapeDrawable m38313g(boolean z11) {
        LayerDrawable layerDrawable = this.f33043s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f33023u ? (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f33043s.getDrawable(0)).getDrawable()).getDrawable(!z11 ? 1 : 0) : (MaterialShapeDrawable) this.f33043s.getDrawable(!z11 ? 1 : 0);
    }

    /* renamed from: h */
    public ColorStateList m38314h() {
        return this.f33036l;
    }

    /* renamed from: i */
    public C11020a m38315i() {
        return this.f33026b;
    }

    /* renamed from: j */
    public ColorStateList m38316j() {
        return this.f33035k;
    }

    /* renamed from: k */
    public int m38317k() {
        return this.f33032h;
    }

    /* renamed from: l */
    public ColorStateList m38318l() {
        return this.f33034j;
    }

    /* renamed from: m */
    public PorterDuff.Mode m38319m() {
        return this.f33033i;
    }

    /* renamed from: n */
    public final MaterialShapeDrawable m38320n() {
        return m38313g(true);
    }

    /* renamed from: o */
    public boolean m38321o() {
        return this.f33039o;
    }

    /* renamed from: p */
    public boolean m38322p() {
        return this.f33041q;
    }

    /* renamed from: q */
    public boolean m38323q() {
        return this.f33042r;
    }

    /* renamed from: r */
    public void m38324r(TypedArray typedArray) {
        this.f33027c = typedArray.getDimensionPixelOffset(AbstractC17645m.f51325F4, 0);
        this.f33028d = typedArray.getDimensionPixelOffset(AbstractC17645m.f51339G4, 0);
        this.f33029e = typedArray.getDimensionPixelOffset(AbstractC17645m.f51353H4, 0);
        this.f33030f = typedArray.getDimensionPixelOffset(AbstractC17645m.f51367I4, 0);
        if (typedArray.hasValue(AbstractC17645m.f51423M4)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(AbstractC17645m.f51423M4, -1);
            this.f33031g = dimensionPixelSize;
            m38332z(this.f33026b.m39515w(dimensionPixelSize));
            this.f33040p = true;
        }
        this.f33032h = typedArray.getDimensionPixelSize(AbstractC17645m.f51561W4, 0);
        this.f33033i = AbstractC10946e0.m39129p(typedArray.getInt(AbstractC17645m.f51409L4, -1), PorterDuff.Mode.SRC_IN);
        this.f33034j = AbstractC13952c.m49397a(this.f33025a.getContext(), typedArray, AbstractC17645m.f51395K4);
        this.f33035k = AbstractC13952c.m49397a(this.f33025a.getContext(), typedArray, AbstractC17645m.f51548V4);
        this.f33036l = AbstractC13952c.m49397a(this.f33025a.getContext(), typedArray, AbstractC17645m.f51535U4);
        this.f33041q = typedArray.getBoolean(AbstractC17645m.f51381J4, false);
        this.f33044t = typedArray.getDimensionPixelSize(AbstractC17645m.f51437N4, 0);
        this.f33042r = typedArray.getBoolean(AbstractC17645m.f51574X4, true);
        int iM7221N = ViewCompat.m7221N(this.f33025a);
        int paddingTop = this.f33025a.getPaddingTop();
        int iM7219M = ViewCompat.m7219M(this.f33025a);
        int paddingBottom = this.f33025a.getPaddingBottom();
        if (typedArray.hasValue(AbstractC17645m.f51311E4)) {
            m38326t();
        } else {
            m38302H();
        }
        ViewCompat.m7234T0(this.f33025a, iM7221N + this.f33027c, paddingTop + this.f33029e, iM7219M + this.f33028d, paddingBottom + this.f33030f);
    }

    /* renamed from: s */
    public void m38325s(int i11) {
        if (m38312f() != null) {
            m38312f().setTint(i11);
        }
    }

    /* renamed from: t */
    public void m38326t() {
        this.f33039o = true;
        this.f33025a.setSupportBackgroundTintList(this.f33034j);
        this.f33025a.setSupportBackgroundTintMode(this.f33033i);
    }

    /* renamed from: u */
    public void m38327u(boolean z11) {
        this.f33041q = z11;
    }

    /* renamed from: v */
    public void m38328v(int i11) {
        if (this.f33040p && this.f33031g == i11) {
            return;
        }
        this.f33031g = i11;
        this.f33040p = true;
        m38332z(this.f33026b.m39515w(i11));
    }

    /* renamed from: w */
    public void m38329w(int i11) {
        m38301G(this.f33029e, i11);
    }

    /* renamed from: x */
    public void m38330x(int i11) {
        m38301G(i11, this.f33030f);
    }

    /* renamed from: y */
    public void m38331y(ColorStateList colorStateList) {
        if (this.f33036l != colorStateList) {
            this.f33036l = colorStateList;
            boolean z11 = f33023u;
            if (z11 && (this.f33025a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f33025a.getBackground()).setColor(AbstractC14121b.m49897e(colorStateList));
            } else {
                if (z11 || !(this.f33025a.getBackground() instanceof C14120a)) {
                    return;
                }
                ((C14120a) this.f33025a.getBackground()).setTintList(AbstractC14121b.m49897e(colorStateList));
            }
        }
    }

    /* renamed from: z */
    public void m38332z(C11020a c11020a) {
        this.f33026b = c11020a;
        m38303I(c11020a);
    }
}
