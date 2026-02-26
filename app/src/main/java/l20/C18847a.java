package l20;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.C10965w;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import d20.C13953d;
import g20.C14698g;
import g20.C14699h;
import g20.C14701j;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import l10.AbstractC18834a;
import p598s2.AbstractC21373b;
import t10.AbstractC21671a;

/* renamed from: l20.a */
/* loaded from: classes5.dex */
public class C18847a extends MaterialShapeDrawable implements C10965w.b {

    /* renamed from: P */
    public static final int f54952P = AbstractC17644l.f51223S;

    /* renamed from: Q */
    public static final int f54953Q = AbstractC17635c.f50899u0;

    /* renamed from: A */
    public final Paint.FontMetrics f54954A;

    /* renamed from: B */
    public final C10965w f54955B;

    /* renamed from: C */
    public final View.OnLayoutChangeListener f54956C;

    /* renamed from: D */
    public final Rect f54957D;

    /* renamed from: E */
    public int f54958E;

    /* renamed from: F */
    public int f54959F;

    /* renamed from: G */
    public int f54960G;

    /* renamed from: H */
    public int f54961H;

    /* renamed from: I */
    public int f54962I;

    /* renamed from: J */
    public int f54963J;

    /* renamed from: K */
    public float f54964K;

    /* renamed from: L */
    public float f54965L;

    /* renamed from: M */
    public final float f54966M;

    /* renamed from: N */
    public float f54967N;

    /* renamed from: O */
    public float f54968O;

    /* renamed from: y */
    public CharSequence f54969y;

    /* renamed from: z */
    public final Context f54970z;

    /* renamed from: l20.a$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            C18847a.this.m60573S(view);
        }
    }

    public C18847a(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f54954A = new Paint.FontMetrics();
        C10965w c10965w = new C10965w(this);
        this.f54955B = c10965w;
        this.f54956C = new a();
        this.f54957D = new Rect();
        this.f54964K = 1.0f;
        this.f54965L = 1.0f;
        this.f54966M = 0.5f;
        this.f54967N = 0.5f;
        this.f54968O = 1.0f;
        this.f54970z = context;
        c10965w.m39225g().density = context.getResources().getDisplayMetrics().density;
        c10965w.m39225g().setTextAlign(Paint.Align.CENTER);
    }

    /* renamed from: L */
    private float m60565L() {
        this.f54955B.m39225g().getFontMetrics(this.f54954A);
        Paint.FontMetrics fontMetrics = this.f54954A;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* renamed from: N */
    public static C18847a m60566N(Context context, AttributeSet attributeSet, int i11, int i12) {
        C18847a c18847a = new C18847a(context, attributeSet, i11, i12);
        c18847a.m60567R(attributeSet, i11, i12);
        return c18847a;
    }

    /* renamed from: R */
    private void m60567R(AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(this.f54970z, attributeSet, AbstractC17645m.f51319Ec, i11, i12, new int[0]);
        this.f54962I = this.f54970z.getResources().getDimensionPixelSize(AbstractC17637e.f50975a1);
        setShapeAppearanceModel(getShapeAppearanceModel().m39514v().m39546s(m60570O()).m39541m());
        setText(typedArrayM39242i.getText(AbstractC17645m.f51417Lc));
        C13953d c13953dM49404h = AbstractC13952c.m49404h(this.f54970z, typedArrayM39242i, AbstractC17645m.f51333Fc);
        if (c13953dM49404h != null && typedArrayM39242i.hasValue(AbstractC17645m.f51347Gc)) {
            c13953dM49404h.m49418k(AbstractC13952c.m49397a(this.f54970z, typedArrayM39242i, AbstractC17645m.f51347Gc));
        }
        setTextAppearance(c13953dM49404h);
        setFillColor(ColorStateList.valueOf(typedArrayM39242i.getColor(AbstractC17645m.f51431Mc, AbstractC21671a.m69425j(AbstractC21373b.m68586k(AbstractC21671a.m69418c(this.f54970z, R.attr.colorBackground, C18847a.class.getCanonicalName()), 229), AbstractC21373b.m68586k(AbstractC21671a.m69418c(this.f54970z, AbstractC17635c.f50884n, C18847a.class.getCanonicalName()), 153)))));
        setStrokeColor(ColorStateList.valueOf(AbstractC21671a.m69418c(this.f54970z, AbstractC17635c.f50894s, C18847a.class.getCanonicalName())));
        this.f54958E = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51361Hc, 0);
        this.f54959F = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51389Jc, 0);
        this.f54960G = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51403Kc, 0);
        this.f54961H = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51375Ic, 0);
        typedArrayM39242i.recycle();
    }

    private float getTextWidth() {
        CharSequence charSequence = this.f54969y;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f54955B.m39226h(charSequence.toString());
    }

    /* renamed from: K */
    public final float m60568K() {
        int i11;
        if (((this.f54957D.right - getBounds().right) - this.f54963J) - this.f54961H < 0) {
            i11 = ((this.f54957D.right - getBounds().right) - this.f54963J) - this.f54961H;
        } else {
            if (((this.f54957D.left - getBounds().left) - this.f54963J) + this.f54961H <= 0) {
                return 0.0f;
            }
            i11 = ((this.f54957D.left - getBounds().left) - this.f54963J) + this.f54961H;
        }
        return i11;
    }

    /* renamed from: M */
    public final float m60569M(Rect rect) {
        return rect.centerY() - m60565L();
    }

    /* renamed from: O */
    public final C14698g m60570O() {
        float f11 = -m60568K();
        float fWidth = ((float) (getBounds().width() - (this.f54962I * Math.sqrt(2.0d)))) / 2.0f;
        return new C14701j(new C14699h(this.f54962I), Math.min(Math.max(f11, -fWidth), fWidth));
    }

    /* renamed from: P */
    public void m60571P(View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.f54956C);
    }

    /* renamed from: Q */
    public final void m60572Q(Canvas canvas) {
        if (this.f54969y == null) {
            return;
        }
        int iM60569M = (int) m60569M(getBounds());
        if (this.f54955B.m39223e() != null) {
            this.f54955B.m39225g().drawableState = getState();
            this.f54955B.m39232n(this.f54970z);
            this.f54955B.m39225g().setAlpha((int) (this.f54968O * 255.0f));
        }
        CharSequence charSequence = this.f54969y;
        canvas.drawText(charSequence, 0, charSequence.length(), r0.centerX(), iM60569M, this.f54955B.m39225g());
    }

    /* renamed from: S */
    public final void m60573S(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f54963J = iArr[0];
        view.getWindowVisibleDisplayFrame(this.f54957D);
    }

    @Override // com.google.android.material.internal.C10965w.b
    /* renamed from: a */
    public void mo37868a() {
        invalidateSelf();
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        float fM60568K = m60568K();
        float f11 = (float) (-((this.f54962I * Math.sqrt(2.0d)) - this.f54962I));
        canvas.scale(this.f54964K, this.f54965L, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f54967N));
        canvas.translate(fM60568K, f11);
        super.draw(canvas);
        m60572Q(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.f54955B.m39225g().getTextSize(), this.f54960G);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.f54958E * 2) + getTextWidth(), this.f54959F);
    }

    public int getLayoutMargin() {
        return this.f54961H;
    }

    public int getMinHeight() {
        return this.f54960G;
    }

    public int getMinWidth() {
        return this.f54959F;
    }

    @Nullable
    public CharSequence getText() {
        return this.f54969y;
    }

    @Nullable
    public C13953d getTextAppearance() {
        return this.f54955B.m39223e();
    }

    public int getTextPadding() {
        return this.f54958E;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(getShapeAppearanceModel().m39514v().m39546s(m60570O()).m39541m());
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.C10965w.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void setLayoutMargin(@Px int i11) {
        this.f54961H = i11;
        invalidateSelf();
    }

    public void setMinHeight(@Px int i11) {
        this.f54960G = i11;
        invalidateSelf();
    }

    public void setMinWidth(@Px int i11) {
        this.f54959F = i11;
        invalidateSelf();
    }

    public void setRelativeToView(@Nullable View view) {
        if (view == null) {
            return;
        }
        m60573S(view);
        view.addOnLayoutChangeListener(this.f54956C);
    }

    public void setRevealFraction(@FloatRange float f11) {
        this.f54967N = 1.2f;
        this.f54964K = f11;
        this.f54965L = f11;
        this.f54968O = AbstractC18834a.m60535b(0.0f, 1.0f, 0.19f, 1.0f, f11);
        invalidateSelf();
    }

    public void setText(@Nullable CharSequence charSequence) {
        if (TextUtils.equals(this.f54969y, charSequence)) {
            return;
        }
        this.f54969y = charSequence;
        this.f54955B.m39231m(true);
        invalidateSelf();
    }

    public void setTextAppearance(@Nullable C13953d c13953d) {
        this.f54955B.m39229k(c13953d, this.f54970z);
    }

    public void setTextAppearanceResource(@StyleRes int i11) {
        setTextAppearance(new C13953d(this.f54970z, i11));
    }

    public void setTextPadding(@Px int i11) {
        this.f54958E = i11;
        invalidateSelf();
    }

    public void setTextResource(@StringRes int i11) {
        setText(this.f54970z.getResources().getString(i11));
    }
}
