package d20;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.AbstractC1576a;
import com.p125uc.webview.export.extension.UCExtension;
import k10.AbstractC17645m;

/* renamed from: d20.d */
/* loaded from: classes5.dex */
public class C13953d {

    /* renamed from: a */
    public final ColorStateList f41384a;

    /* renamed from: b */
    public final ColorStateList f41385b;

    /* renamed from: c */
    public final ColorStateList f41386c;

    /* renamed from: d */
    public final String f41387d;

    /* renamed from: e */
    public final int f41388e;

    /* renamed from: f */
    public final int f41389f;

    /* renamed from: g */
    public final boolean f41390g;

    /* renamed from: h */
    public final float f41391h;

    /* renamed from: i */
    public final float f41392i;

    /* renamed from: j */
    public final float f41393j;

    /* renamed from: k */
    public final boolean f41394k;

    /* renamed from: l */
    public final float f41395l;

    /* renamed from: m */
    public ColorStateList f41396m;

    /* renamed from: n */
    public float f41397n;

    /* renamed from: o */
    public final int f41398o;

    /* renamed from: p */
    public boolean f41399p = false;

    /* renamed from: q */
    public Typeface f41400q;

    /* renamed from: d20.d$a */
    public class a extends AbstractC1576a.e {

        /* renamed from: a */
        public final /* synthetic */ AbstractC13955f f41401a;

        public a(AbstractC13955f abstractC13955f) {
            this.f41401a = abstractC13955f;
        }

        @Override // androidx.core.content.res.AbstractC1576a.e
        /* renamed from: f */
        public void mo2401f(int i11) {
            C13953d.this.f41399p = true;
            this.f41401a.mo38498a(i11);
        }

        @Override // androidx.core.content.res.AbstractC1576a.e
        /* renamed from: g */
        public void mo2402g(Typeface typeface) {
            C13953d c13953d = C13953d.this;
            c13953d.f41400q = Typeface.create(typeface, c13953d.f41388e);
            C13953d.this.f41399p = true;
            this.f41401a.mo38499b(C13953d.this.f41400q, false);
        }
    }

    /* renamed from: d20.d$b */
    public class b extends AbstractC13955f {

        /* renamed from: a */
        public final /* synthetic */ Context f41403a;

        /* renamed from: b */
        public final /* synthetic */ TextPaint f41404b;

        /* renamed from: c */
        public final /* synthetic */ AbstractC13955f f41405c;

        public b(Context context, TextPaint textPaint, AbstractC13955f abstractC13955f) {
            this.f41403a = context;
            this.f41404b = textPaint;
            this.f41405c = abstractC13955f;
        }

        @Override // d20.AbstractC13955f
        /* renamed from: a */
        public void mo38498a(int i11) {
            this.f41405c.mo38498a(i11);
        }

        @Override // d20.AbstractC13955f
        /* renamed from: b */
        public void mo38499b(Typeface typeface, boolean z11) {
            C13953d.this.m49423p(this.f41403a, this.f41404b, typeface);
            this.f41405c.mo38499b(typeface, z11);
        }
    }

    public C13953d(Context context, int i11) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, AbstractC17645m.f51457Oa);
        m49419l(typedArrayObtainStyledAttributes.getDimension(AbstractC17645m.f51471Pa, 0.0f));
        m49418k(AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51513Sa));
        this.f41384a = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51527Ta);
        this.f41385b = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51541Ua);
        this.f41388e = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51499Ra, 0);
        this.f41389f = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51485Qa, 1);
        int iM49403g = AbstractC13952c.m49403g(typedArrayObtainStyledAttributes, AbstractC17645m.f51620ab, AbstractC17645m.f51606Za);
        this.f41398o = typedArrayObtainStyledAttributes.getResourceId(iM49403g, 0);
        this.f41387d = typedArrayObtainStyledAttributes.getString(iM49403g);
        this.f41390g = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51634bb, false);
        this.f41386c = AbstractC13952c.m49397a(context, typedArrayObtainStyledAttributes, AbstractC17645m.f51554Va);
        this.f41391h = typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51567Wa, 0.0f);
        this.f41392i = typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51580Xa, 0.0f);
        this.f41393j = typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51593Ya, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i11, AbstractC17645m.f51825p6);
        this.f41394k = typedArrayObtainStyledAttributes2.hasValue(AbstractC17645m.f51839q6);
        this.f41395l = typedArrayObtainStyledAttributes2.getFloat(AbstractC17645m.f51839q6, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* renamed from: d */
    public final void m49411d() {
        String str;
        if (this.f41400q == null && (str = this.f41387d) != null) {
            this.f41400q = Typeface.create(str, this.f41388e);
        }
        if (this.f41400q == null) {
            int i11 = this.f41389f;
            if (i11 == 1) {
                this.f41400q = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.f41400q = Typeface.SERIF;
            } else if (i11 != 3) {
                this.f41400q = Typeface.DEFAULT;
            } else {
                this.f41400q = Typeface.MONOSPACE;
            }
            this.f41400q = Typeface.create(this.f41400q, this.f41388e);
        }
    }

    /* renamed from: e */
    public Typeface m49412e() {
        m49411d();
        return this.f41400q;
    }

    /* renamed from: f */
    public Typeface m49413f(Context context) {
        if (this.f41399p) {
            return this.f41400q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM7006h = AbstractC1576a.m7006h(context, this.f41398o);
                this.f41400q = typefaceM7006h;
                if (typefaceM7006h != null) {
                    this.f41400q = Typeface.create(typefaceM7006h, this.f41388e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException | Exception unused) {
            }
        }
        m49411d();
        this.f41399p = true;
        return this.f41400q;
    }

    /* renamed from: g */
    public void m49414g(Context context, TextPaint textPaint, AbstractC13955f abstractC13955f) {
        m49423p(context, textPaint, m49412e());
        m49415h(context, new b(context, textPaint, abstractC13955f));
    }

    /* renamed from: h */
    public void m49415h(Context context, AbstractC13955f abstractC13955f) {
        if (m49420m(context)) {
            m49413f(context);
        } else {
            m49411d();
        }
        int i11 = this.f41398o;
        if (i11 == 0) {
            this.f41399p = true;
        }
        if (this.f41399p) {
            abstractC13955f.mo38499b(this.f41400q, true);
            return;
        }
        try {
            AbstractC1576a.m7008j(context, i11, new a(abstractC13955f), null);
        } catch (Resources.NotFoundException unused) {
            this.f41399p = true;
            abstractC13955f.mo38498a(1);
        } catch (Exception unused2) {
            this.f41399p = true;
            abstractC13955f.mo38498a(-3);
        }
    }

    /* renamed from: i */
    public ColorStateList m49416i() {
        return this.f41396m;
    }

    /* renamed from: j */
    public float m49417j() {
        return this.f41397n;
    }

    /* renamed from: k */
    public void m49418k(ColorStateList colorStateList) {
        this.f41396m = colorStateList;
    }

    /* renamed from: l */
    public void m49419l(float f11) {
        this.f41397n = f11;
    }

    /* renamed from: m */
    public final boolean m49420m(Context context) {
        if (AbstractC13954e.m49424a()) {
            return true;
        }
        int i11 = this.f41398o;
        return (i11 != 0 ? AbstractC1576a.m7001c(context, i11) : null) != null;
    }

    /* renamed from: n */
    public void m49421n(Context context, TextPaint textPaint, AbstractC13955f abstractC13955f) {
        m49422o(context, textPaint, abstractC13955f);
        ColorStateList colorStateList = this.f41396m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : UCExtension.EXTEND_INPUT_TYPE_MASK);
        float f11 = this.f41393j;
        float f12 = this.f41391h;
        float f13 = this.f41392i;
        ColorStateList colorStateList2 = this.f41386c;
        textPaint.setShadowLayer(f11, f12, f13, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* renamed from: o */
    public void m49422o(Context context, TextPaint textPaint, AbstractC13955f abstractC13955f) {
        if (m49420m(context)) {
            m49423p(context, textPaint, m49413f(context));
        } else {
            m49414g(context, textPaint, abstractC13955f);
        }
    }

    /* renamed from: p */
    public void m49423p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM49426a = AbstractC13957h.m49426a(context, typeface);
        if (typefaceM49426a != null) {
            typeface = typefaceM49426a;
        }
        textPaint.setTypeface(typeface);
        int i11 = this.f41388e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i11 & 1) != 0);
        textPaint.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f41397n);
        if (this.f41394k) {
            textPaint.setLetterSpacing(this.f41395l);
        }
    }
}
