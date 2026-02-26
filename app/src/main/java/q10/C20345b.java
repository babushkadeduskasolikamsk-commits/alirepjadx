package q10;

import a20.AbstractC0078i;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import e20.AbstractC14121b;
import g20.AbstractC14696e;
import g20.C14697f;
import g20.C14703l;
import k10.AbstractC17635c;
import k10.AbstractC17639g;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import kotlin.KotlinVersion;
import l10.AbstractC18834a;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;

/* renamed from: q10.b */
/* loaded from: classes5.dex */
public class C20345b {

    /* renamed from: A */
    public static final Drawable f59899A;

    /* renamed from: z */
    public static final double f59900z = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public final MaterialCardView f59901a;

    /* renamed from: c */
    public final MaterialShapeDrawable f59903c;

    /* renamed from: d */
    public final MaterialShapeDrawable f59904d;

    /* renamed from: e */
    public int f59905e;

    /* renamed from: f */
    public int f59906f;

    /* renamed from: g */
    public int f59907g;

    /* renamed from: h */
    public int f59908h;

    /* renamed from: i */
    public Drawable f59909i;

    /* renamed from: j */
    public Drawable f59910j;

    /* renamed from: k */
    public ColorStateList f59911k;

    /* renamed from: l */
    public ColorStateList f59912l;

    /* renamed from: m */
    public C11020a f59913m;

    /* renamed from: n */
    public ColorStateList f59914n;

    /* renamed from: o */
    public Drawable f59915o;

    /* renamed from: p */
    public LayerDrawable f59916p;

    /* renamed from: q */
    public MaterialShapeDrawable f59917q;

    /* renamed from: r */
    public MaterialShapeDrawable f59918r;

    /* renamed from: t */
    public boolean f59920t;

    /* renamed from: u */
    public ValueAnimator f59921u;

    /* renamed from: v */
    public final TimeInterpolator f59922v;

    /* renamed from: w */
    public final int f59923w;

    /* renamed from: x */
    public final int f59924x;

    /* renamed from: b */
    public final Rect f59902b = new Rect();

    /* renamed from: s */
    public boolean f59919s = false;

    /* renamed from: y */
    public float f59925y = 0.0f;

    /* renamed from: q10.b$a */
    public class a extends InsetDrawable {
        public a(Drawable drawable, int i11, int i12, int i13, int i14) {
            super(drawable, i11, i12, i13, i14);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f59899A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C20345b(MaterialCardView materialCardView, AttributeSet attributeSet, int i11, int i12) {
        this.f59901a = materialCardView;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i11, i12);
        this.f59903c = materialShapeDrawable;
        materialShapeDrawable.m39485v(materialCardView.getContext());
        materialShapeDrawable.setShadowColor(-12303292);
        C11020a.b bVarM39514v = materialShapeDrawable.getShapeAppearanceModel().m39514v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, AbstractC17645m.f51778m1, i11, AbstractC17644l.f51224a);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51792n1)) {
            bVarM39514v.m39542o(typedArrayObtainStyledAttributes.getDimension(AbstractC17645m.f51792n1, 0.0f));
        }
        this.f59904d = new MaterialShapeDrawable();
        m65099Y(bVarM39514v.m39541m());
        this.f59922v = AbstractC0078i.m218g(materialCardView.getContext(), AbstractC17635c.f50854W, AbstractC18834a.f54913a);
        this.f59923w = AbstractC0078i.m217f(materialCardView.getContext(), AbstractC17635c.f50848Q, 300);
        this.f59924x = AbstractC0078i.m217f(materialCardView.getContext(), AbstractC17635c.f50847P, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public static /* synthetic */ void m65074a(C20345b c20345b, ValueAnimator valueAnimator) {
        c20345b.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c20345b.f59910j.setAlpha((int) (255.0f * fFloatValue));
        c20345b.f59925y = fFloatValue;
    }

    /* renamed from: A */
    public ColorStateList m65075A() {
        return this.f59914n;
    }

    /* renamed from: B */
    public int m65076B() {
        return this.f59908h;
    }

    /* renamed from: C */
    public Rect m65077C() {
        return this.f59902b;
    }

    /* renamed from: D */
    public final Drawable m65078D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f59901a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(m65110f());
            iCeil = (int) Math.ceil(m65108e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    /* renamed from: E */
    public boolean m65079E() {
        return this.f59919s;
    }

    /* renamed from: F */
    public boolean m65080F() {
        return this.f59920t;
    }

    /* renamed from: G */
    public final boolean m65081G() {
        return (this.f59907g & 80) == 80;
    }

    /* renamed from: H */
    public final boolean m65082H() {
        return (this.f59907g & 8388613) == 8388613;
    }

    /* renamed from: I */
    public void m65083I(TypedArray typedArray) {
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(this.f59901a.getContext(), typedArray, AbstractC17645m.f51354H5);
        this.f59914n = colorStateListM49397a;
        if (colorStateListM49397a == null) {
            this.f59914n = ColorStateList.valueOf(-1);
        }
        this.f59908h = typedArray.getDimensionPixelSize(AbstractC17645m.f51368I5, 0);
        boolean z11 = typedArray.getBoolean(AbstractC17645m.f51964z5, false);
        this.f59920t = z11;
        this.f59901a.setLongClickable(z11);
        this.f59912l = AbstractC13952c.m49397a(this.f59901a.getContext(), typedArray, AbstractC17645m.f51326F5);
        m65091Q(AbstractC13952c.m49401e(this.f59901a.getContext(), typedArray, AbstractC17645m.f51270B5));
        m65094T(typedArray.getDimensionPixelSize(AbstractC17645m.f51312E5, 0));
        m65093S(typedArray.getDimensionPixelSize(AbstractC17645m.f51298D5, 0));
        this.f59907g = typedArray.getInteger(AbstractC17645m.f51284C5, 8388661);
        ColorStateList colorStateListM49397a2 = AbstractC13952c.m49397a(this.f59901a.getContext(), typedArray, AbstractC17645m.f51340G5);
        this.f59911k = colorStateListM49397a2;
        if (colorStateListM49397a2 == null) {
            this.f59911k = ColorStateList.valueOf(AbstractC21671a.m69419d(this.f59901a, AbstractC17635c.f50880l));
        }
        m65087M(AbstractC13952c.m49397a(this.f59901a.getContext(), typedArray, AbstractC17645m.f51256A5));
        m65121k0();
        m65115h0();
        m65123l0();
        this.f59901a.setBackgroundInternal(m65078D(this.f59903c));
        Drawable drawableM65131t = m65109e0() ? m65131t() : this.f59904d;
        this.f59909i = drawableM65131t;
        this.f59901a.setForeground(m65078D(drawableM65131t));
    }

    /* renamed from: J */
    public void m65084J(int i11, int i12) {
        int iCeil;
        int iCeil2;
        int i13;
        int i14;
        if (this.f59916p != null) {
            if (this.f59901a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(m65110f() * 2.0f);
                iCeil2 = (int) Math.ceil(m65108e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i15 = m65082H() ? ((i11 - this.f59905e) - this.f59906f) - iCeil2 : this.f59905e;
            int i16 = m65081G() ? this.f59905e : ((i12 - this.f59905e) - this.f59906f) - iCeil;
            int i17 = m65082H() ? this.f59905e : ((i11 - this.f59905e) - this.f59906f) - iCeil2;
            int i18 = m65081G() ? ((i12 - this.f59905e) - this.f59906f) - iCeil : this.f59905e;
            if (ViewCompat.m7209H(this.f59901a) == 1) {
                i14 = i17;
                i13 = i15;
            } else {
                i13 = i17;
                i14 = i15;
            }
            this.f59916p.setLayerInset(2, i14, i18, i13, i16);
        }
    }

    /* renamed from: K */
    public void m65085K(boolean z11) {
        this.f59919s = z11;
    }

    /* renamed from: L */
    public void m65086L(ColorStateList colorStateList) {
        this.f59903c.setFillColor(colorStateList);
    }

    /* renamed from: M */
    public void m65087M(ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f59904d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.setFillColor(colorStateList);
    }

    /* renamed from: N */
    public void m65088N(boolean z11) {
        this.f59920t = z11;
    }

    /* renamed from: O */
    public void m65089O(boolean z11) {
        m65090P(z11, false);
    }

    /* renamed from: P */
    public void m65090P(boolean z11, boolean z12) {
        Drawable drawable = this.f59910j;
        if (drawable != null) {
            if (z12) {
                m65102b(z11);
            } else {
                drawable.setAlpha(z11 ? KotlinVersion.MAX_COMPONENT_VALUE : 0);
                this.f59925y = z11 ? 1.0f : 0.0f;
            }
        }
    }

    /* renamed from: Q */
    public void m65091Q(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
            this.f59910j = drawableMutate;
            AbstractC21672a.m69444o(drawableMutate, this.f59912l);
            m65089O(this.f59901a.isChecked());
        } else {
            this.f59910j = f59899A;
        }
        LayerDrawable layerDrawable = this.f59916p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(AbstractC17639g.f51043E, this.f59910j);
        }
    }

    /* renamed from: R */
    public void m65092R(int i11) {
        this.f59907g = i11;
        m65084J(this.f59901a.getMeasuredWidth(), this.f59901a.getMeasuredHeight());
    }

    /* renamed from: S */
    public void m65093S(int i11) {
        this.f59905e = i11;
    }

    /* renamed from: T */
    public void m65094T(int i11) {
        this.f59906f = i11;
    }

    /* renamed from: U */
    public void m65095U(ColorStateList colorStateList) {
        this.f59912l = colorStateList;
        Drawable drawable = this.f59910j;
        if (drawable != null) {
            AbstractC21672a.m69444o(drawable, colorStateList);
        }
    }

    /* renamed from: V */
    public void m65096V(float f11) {
        m65099Y(this.f59913m.m39515w(f11));
        this.f59909i.invalidateSelf();
        if (m65107d0() || m65105c0()) {
            m65113g0();
        }
        if (m65107d0()) {
            m65119j0();
        }
    }

    /* renamed from: W */
    public void m65097W(float f11) {
        this.f59903c.setInterpolation(f11);
        MaterialShapeDrawable materialShapeDrawable = this.f59904d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setInterpolation(f11);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f59918r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setInterpolation(f11);
        }
    }

    /* renamed from: X */
    public void m65098X(ColorStateList colorStateList) {
        this.f59911k = colorStateList;
        m65121k0();
    }

    /* renamed from: Y */
    public void m65099Y(C11020a c11020a) {
        this.f59913m = c11020a;
        this.f59903c.setShapeAppearanceModel(c11020a);
        this.f59903c.setShadowBitmapDrawingEnable(!r0.m39488y());
        MaterialShapeDrawable materialShapeDrawable = this.f59904d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(c11020a);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f59918r;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(c11020a);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f59917q;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(c11020a);
        }
    }

    /* renamed from: Z */
    public void m65100Z(ColorStateList colorStateList) {
        if (this.f59914n == colorStateList) {
            return;
        }
        this.f59914n = colorStateList;
        m65123l0();
    }

    /* renamed from: a0 */
    public void m65101a0(int i11) {
        if (i11 == this.f59908h) {
            return;
        }
        this.f59908h = i11;
        m65123l0();
    }

    /* renamed from: b */
    public void m65102b(boolean z11) {
        float f11 = z11 ? 1.0f : 0.0f;
        float f12 = z11 ? 1.0f - this.f59925y : this.f59925y;
        ValueAnimator valueAnimator = this.f59921u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f59921u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f59925y, f11);
        this.f59921u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: q10.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C20345b.m65074a(this.f59898a, valueAnimator2);
            }
        });
        this.f59921u.setInterpolator(this.f59922v);
        this.f59921u.setDuration((long) ((z11 ? this.f59923w : this.f59924x) * f12));
        this.f59921u.start();
    }

    /* renamed from: b0 */
    public void m65103b0(int i11, int i12, int i13, int i14) {
        this.f59902b.set(i11, i12, i13, i14);
        m65113g0();
    }

    /* renamed from: c */
    public final float m65104c() {
        return Math.max(Math.max(m65106d(this.f59913m.m39509q(), this.f59903c.getTopLeftCornerResolvedSize()), m65106d(this.f59913m.m39511s(), this.f59903c.getTopRightCornerResolvedSize())), Math.max(m65106d(this.f59913m.m39504k(), this.f59903c.getBottomRightCornerResolvedSize()), m65106d(this.f59913m.m39502i(), this.f59903c.getBottomLeftCornerResolvedSize())));
    }

    /* renamed from: c0 */
    public final boolean m65105c0() {
        return this.f59901a.getPreventCornerOverlap() && !m65112g();
    }

    /* renamed from: d */
    public final float m65106d(AbstractC14696e abstractC14696e, float f11) {
        if (abstractC14696e instanceof C14703l) {
            return (float) ((1.0d - f59900z) * f11);
        }
        if (abstractC14696e instanceof C14697f) {
            return f11 / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: d0 */
    public final boolean m65107d0() {
        return this.f59901a.getPreventCornerOverlap() && m65112g() && this.f59901a.getUseCompatPadding();
    }

    /* renamed from: e */
    public final float m65108e() {
        return this.f59901a.getMaxCardElevation() + (m65107d0() ? m65104c() : 0.0f);
    }

    /* renamed from: e0 */
    public final boolean m65109e0() {
        if (this.f59901a.isClickable()) {
            return true;
        }
        View view = this.f59901a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* renamed from: f */
    public final float m65110f() {
        return (this.f59901a.getMaxCardElevation() * 1.5f) + (m65107d0() ? m65104c() : 0.0f);
    }

    /* renamed from: f0 */
    public void m65111f0() {
        Drawable drawable = this.f59909i;
        Drawable drawableM65131t = m65109e0() ? m65131t() : this.f59904d;
        this.f59909i = drawableM65131t;
        if (drawable != drawableM65131t) {
            m65117i0(drawableM65131t);
        }
    }

    /* renamed from: g */
    public final boolean m65112g() {
        return this.f59903c.m39488y();
    }

    /* renamed from: g0 */
    public void m65113g0() {
        int iM65104c = (int) (((m65105c0() || m65107d0()) ? m65104c() : 0.0f) - m65133v());
        MaterialCardView materialCardView = this.f59901a;
        Rect rect = this.f59902b;
        materialCardView.m38337e(rect.left + iM65104c, rect.top + iM65104c, rect.right + iM65104c, rect.bottom + iM65104c);
    }

    /* renamed from: h */
    public final Drawable m65114h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        MaterialShapeDrawable materialShapeDrawableM65118j = m65118j();
        this.f59917q = materialShapeDrawableM65118j;
        materialShapeDrawableM65118j.setFillColor(this.f59911k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f59917q);
        return stateListDrawable;
    }

    /* renamed from: h0 */
    public void m65115h0() {
        this.f59903c.setElevation(this.f59901a.getCardElevation());
    }

    /* renamed from: i */
    public final Drawable m65116i() {
        if (!AbstractC14121b.f41721a) {
            return m65114h();
        }
        this.f59918r = m65118j();
        return new RippleDrawable(this.f59911k, null, this.f59918r);
    }

    /* renamed from: i0 */
    public final void m65117i0(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f59901a.getForeground() instanceof InsetDrawable)) {
            this.f59901a.setForeground(m65078D(drawable));
        } else {
            ((InsetDrawable) this.f59901a.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: j */
    public final MaterialShapeDrawable m65118j() {
        return new MaterialShapeDrawable(this.f59913m);
    }

    /* renamed from: j0 */
    public void m65119j0() {
        if (!m65079E()) {
            this.f59901a.setBackgroundInternal(m65078D(this.f59903c));
        }
        this.f59901a.setForeground(m65078D(this.f59909i));
    }

    /* renamed from: k */
    public void m65120k() {
        Drawable drawable = this.f59915o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i11 = bounds.bottom;
            this.f59915o.setBounds(bounds.left, bounds.top, bounds.right, i11 - 1);
            this.f59915o.setBounds(bounds.left, bounds.top, bounds.right, i11);
        }
    }

    /* renamed from: k0 */
    public final void m65121k0() {
        Drawable drawable;
        if (AbstractC14121b.f41721a && (drawable = this.f59915o) != null) {
            ((RippleDrawable) drawable).setColor(this.f59911k);
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = this.f59917q;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setFillColor(this.f59911k);
        }
    }

    /* renamed from: l */
    public MaterialShapeDrawable m65122l() {
        return this.f59903c;
    }

    /* renamed from: l0 */
    public void m65123l0() {
        this.f59904d.m39466F(this.f59908h, this.f59914n);
    }

    /* renamed from: m */
    public ColorStateList m65124m() {
        return this.f59903c.getFillColor();
    }

    /* renamed from: n */
    public ColorStateList m65125n() {
        return this.f59904d.getFillColor();
    }

    /* renamed from: o */
    public Drawable m65126o() {
        return this.f59910j;
    }

    /* renamed from: p */
    public int m65127p() {
        return this.f59907g;
    }

    /* renamed from: q */
    public int m65128q() {
        return this.f59905e;
    }

    /* renamed from: r */
    public int m65129r() {
        return this.f59906f;
    }

    /* renamed from: s */
    public ColorStateList m65130s() {
        return this.f59912l;
    }

    /* renamed from: t */
    public final Drawable m65131t() {
        if (this.f59915o == null) {
            this.f59915o = m65116i();
        }
        if (this.f59916p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f59915o, this.f59904d, this.f59910j});
            this.f59916p = layerDrawable;
            layerDrawable.setId(2, AbstractC17639g.f51043E);
        }
        return this.f59916p;
    }

    /* renamed from: u */
    public float m65132u() {
        return this.f59903c.getTopLeftCornerResolvedSize();
    }

    /* renamed from: v */
    public final float m65133v() {
        if (this.f59901a.getPreventCornerOverlap() && this.f59901a.getUseCompatPadding()) {
            return (float) ((1.0d - f59900z) * this.f59901a.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: w */
    public float m65134w() {
        return this.f59903c.getInterpolation();
    }

    /* renamed from: x */
    public ColorStateList m65135x() {
        return this.f59911k;
    }

    /* renamed from: y */
    public C11020a m65136y() {
        return this.f59913m;
    }

    /* renamed from: z */
    public int m65137z() {
        ColorStateList colorStateList = this.f59914n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
