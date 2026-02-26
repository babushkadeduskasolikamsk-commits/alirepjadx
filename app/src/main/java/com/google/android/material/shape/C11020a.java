package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import g20.AbstractC14696e;
import g20.AbstractC14700i;
import g20.C14692a;
import g20.C14697f;
import g20.C14698g;
import g20.C14702k;
import g20.C14703l;
import g20.InterfaceC14695d;
import k10.AbstractC17645m;

/* renamed from: com.google.android.material.shape.a */
/* loaded from: classes.dex */
public class C11020a {

    /* renamed from: m */
    public static final InterfaceC14695d f34072m = new C14702k(0.5f);

    /* renamed from: a */
    public AbstractC14696e f34073a;

    /* renamed from: b */
    public AbstractC14696e f34074b;

    /* renamed from: c */
    public AbstractC14696e f34075c;

    /* renamed from: d */
    public AbstractC14696e f34076d;

    /* renamed from: e */
    public InterfaceC14695d f34077e;

    /* renamed from: f */
    public InterfaceC14695d f34078f;

    /* renamed from: g */
    public InterfaceC14695d f34079g;

    /* renamed from: h */
    public InterfaceC14695d f34080h;

    /* renamed from: i */
    public C14698g f34081i;

    /* renamed from: j */
    public C14698g f34082j;

    /* renamed from: k */
    public C14698g f34083k;

    /* renamed from: l */
    public C14698g f34084l;

    /* renamed from: com.google.android.material.shape.a$c */
    public interface c {
        /* renamed from: a */
        InterfaceC14695d mo39492a(InterfaceC14695d interfaceC14695d);
    }

    /* renamed from: a */
    public static b m39493a() {
        return new b();
    }

    /* renamed from: b */
    public static b m39494b(Context context, int i11, int i12) {
        return m39495c(context, i11, i12, 0);
    }

    /* renamed from: c */
    public static b m39495c(Context context, int i11, int i12, int i13) {
        return m39496d(context, i11, i12, new C14692a(i13));
    }

    /* renamed from: d */
    public static b m39496d(Context context, int i11, int i12, InterfaceC14695d interfaceC14695d) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i11);
        if (i12 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i12);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC17645m.f51497R8);
        try {
            int i13 = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51511S8, 0);
            int i14 = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51552V8, i13);
            int i15 = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51565W8, i13);
            int i16 = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51539U8, i13);
            int i17 = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51525T8, i13);
            InterfaceC14695d interfaceC14695dM39500m = m39500m(typedArrayObtainStyledAttributes, AbstractC17645m.f51578X8, interfaceC14695d);
            InterfaceC14695d interfaceC14695dM39500m2 = m39500m(typedArrayObtainStyledAttributes, AbstractC17645m.f51618a9, interfaceC14695dM39500m);
            InterfaceC14695d interfaceC14695dM39500m3 = m39500m(typedArrayObtainStyledAttributes, AbstractC17645m.f51632b9, interfaceC14695dM39500m);
            InterfaceC14695d interfaceC14695dM39500m4 = m39500m(typedArrayObtainStyledAttributes, AbstractC17645m.f51604Z8, interfaceC14695dM39500m);
            return new b().m39533C(i14, interfaceC14695dM39500m2).m39537G(i15, interfaceC14695dM39500m3).m39551x(i16, interfaceC14695dM39500m4).m39547t(i17, m39500m(typedArrayObtainStyledAttributes, AbstractC17645m.f51591Y8, interfaceC14695dM39500m));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: e */
    public static b m39497e(Context context, AttributeSet attributeSet, int i11, int i12) {
        return m39498f(context, attributeSet, i11, i12, 0);
    }

    /* renamed from: f */
    public static b m39498f(Context context, AttributeSet attributeSet, int i11, int i12, int i13) {
        return m39499g(context, attributeSet, i11, i12, new C14692a(i13));
    }

    /* renamed from: g */
    public static b m39499g(Context context, AttributeSet attributeSet, int i11, int i12, InterfaceC14695d interfaceC14695d) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51671e6, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51685f6, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC17645m.f51699g6, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m39496d(context, resourceId, resourceId2, interfaceC14695d);
    }

    /* renamed from: m */
    public static InterfaceC14695d m39500m(TypedArray typedArray, int i11, InterfaceC14695d interfaceC14695d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                return new C14692a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i12 == 6) {
                return new C14702k(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC14695d;
    }

    /* renamed from: h */
    public C14698g m39501h() {
        return this.f34083k;
    }

    /* renamed from: i */
    public AbstractC14696e m39502i() {
        return this.f34076d;
    }

    /* renamed from: j */
    public InterfaceC14695d m39503j() {
        return this.f34080h;
    }

    /* renamed from: k */
    public AbstractC14696e m39504k() {
        return this.f34075c;
    }

    /* renamed from: l */
    public InterfaceC14695d m39505l() {
        return this.f34079g;
    }

    /* renamed from: n */
    public C14698g m39506n() {
        return this.f34084l;
    }

    /* renamed from: o */
    public C14698g m39507o() {
        return this.f34082j;
    }

    /* renamed from: p */
    public C14698g m39508p() {
        return this.f34081i;
    }

    /* renamed from: q */
    public AbstractC14696e m39509q() {
        return this.f34073a;
    }

    /* renamed from: r */
    public InterfaceC14695d m39510r() {
        return this.f34077e;
    }

    /* renamed from: s */
    public AbstractC14696e m39511s() {
        return this.f34074b;
    }

    /* renamed from: t */
    public InterfaceC14695d m39512t() {
        return this.f34078f;
    }

    /* renamed from: u */
    public boolean m39513u(RectF rectF) {
        boolean z11 = this.f34084l.getClass().equals(C14698g.class) && this.f34082j.getClass().equals(C14698g.class) && this.f34081i.getClass().equals(C14698g.class) && this.f34083k.getClass().equals(C14698g.class);
        float fMo51789a = this.f34077e.mo51789a(rectF);
        return z11 && ((this.f34078f.mo51789a(rectF) > fMo51789a ? 1 : (this.f34078f.mo51789a(rectF) == fMo51789a ? 0 : -1)) == 0 && (this.f34080h.mo51789a(rectF) > fMo51789a ? 1 : (this.f34080h.mo51789a(rectF) == fMo51789a ? 0 : -1)) == 0 && (this.f34079g.mo51789a(rectF) > fMo51789a ? 1 : (this.f34079g.mo51789a(rectF) == fMo51789a ? 0 : -1)) == 0) && ((this.f34074b instanceof C14703l) && (this.f34073a instanceof C14703l) && (this.f34075c instanceof C14703l) && (this.f34076d instanceof C14703l));
    }

    /* renamed from: v */
    public b m39514v() {
        return new b(this);
    }

    /* renamed from: w */
    public C11020a m39515w(float f11) {
        return m39514v().m39542o(f11).m39541m();
    }

    /* renamed from: x */
    public C11020a m39516x(InterfaceC14695d interfaceC14695d) {
        return m39514v().m39543p(interfaceC14695d).m39541m();
    }

    /* renamed from: y */
    public C11020a m39517y(c cVar) {
        return m39514v().m39536F(cVar.mo39492a(m39510r())).m39540J(cVar.mo39492a(m39512t())).m39550w(cVar.mo39492a(m39503j())).m39531A(cVar.mo39492a(m39505l())).m39541m();
    }

    public C11020a(b bVar) {
        this.f34073a = bVar.f34085a;
        this.f34074b = bVar.f34086b;
        this.f34075c = bVar.f34087c;
        this.f34076d = bVar.f34088d;
        this.f34077e = bVar.f34089e;
        this.f34078f = bVar.f34090f;
        this.f34079g = bVar.f34091g;
        this.f34080h = bVar.f34092h;
        this.f34081i = bVar.f34093i;
        this.f34082j = bVar.f34094j;
        this.f34083k = bVar.f34095k;
        this.f34084l = bVar.f34096l;
    }

    /* renamed from: com.google.android.material.shape.a$b */
    public static final class b {

        /* renamed from: a */
        public AbstractC14696e f34085a;

        /* renamed from: b */
        public AbstractC14696e f34086b;

        /* renamed from: c */
        public AbstractC14696e f34087c;

        /* renamed from: d */
        public AbstractC14696e f34088d;

        /* renamed from: e */
        public InterfaceC14695d f34089e;

        /* renamed from: f */
        public InterfaceC14695d f34090f;

        /* renamed from: g */
        public InterfaceC14695d f34091g;

        /* renamed from: h */
        public InterfaceC14695d f34092h;

        /* renamed from: i */
        public C14698g f34093i;

        /* renamed from: j */
        public C14698g f34094j;

        /* renamed from: k */
        public C14698g f34095k;

        /* renamed from: l */
        public C14698g f34096l;

        public b() {
            this.f34085a = AbstractC14700i.m51797b();
            this.f34086b = AbstractC14700i.m51797b();
            this.f34087c = AbstractC14700i.m51797b();
            this.f34088d = AbstractC14700i.m51797b();
            this.f34089e = new C14692a(0.0f);
            this.f34090f = new C14692a(0.0f);
            this.f34091g = new C14692a(0.0f);
            this.f34092h = new C14692a(0.0f);
            this.f34093i = AbstractC14700i.m51798c();
            this.f34094j = AbstractC14700i.m51798c();
            this.f34095k = AbstractC14700i.m51798c();
            this.f34096l = AbstractC14700i.m51798c();
        }

        /* renamed from: n */
        public static float m39530n(AbstractC14696e abstractC14696e) {
            if (abstractC14696e instanceof C14703l) {
                return ((C14703l) abstractC14696e).f43573a;
            }
            if (abstractC14696e instanceof C14697f) {
                return ((C14697f) abstractC14696e).f43568a;
            }
            return -1.0f;
        }

        /* renamed from: A */
        public b m39531A(InterfaceC14695d interfaceC14695d) {
            this.f34091g = interfaceC14695d;
            return this;
        }

        /* renamed from: B */
        public b m39532B(C14698g c14698g) {
            this.f34093i = c14698g;
            return this;
        }

        /* renamed from: C */
        public b m39533C(int i11, InterfaceC14695d interfaceC14695d) {
            return m39534D(AbstractC14700i.m51796a(i11)).m39536F(interfaceC14695d);
        }

        /* renamed from: D */
        public b m39534D(AbstractC14696e abstractC14696e) {
            this.f34085a = abstractC14696e;
            float fM39530n = m39530n(abstractC14696e);
            if (fM39530n != -1.0f) {
                m39535E(fM39530n);
            }
            return this;
        }

        /* renamed from: E */
        public b m39535E(float f11) {
            this.f34089e = new C14692a(f11);
            return this;
        }

        /* renamed from: F */
        public b m39536F(InterfaceC14695d interfaceC14695d) {
            this.f34089e = interfaceC14695d;
            return this;
        }

        /* renamed from: G */
        public b m39537G(int i11, InterfaceC14695d interfaceC14695d) {
            return m39538H(AbstractC14700i.m51796a(i11)).m39540J(interfaceC14695d);
        }

        /* renamed from: H */
        public b m39538H(AbstractC14696e abstractC14696e) {
            this.f34086b = abstractC14696e;
            float fM39530n = m39530n(abstractC14696e);
            if (fM39530n != -1.0f) {
                m39539I(fM39530n);
            }
            return this;
        }

        /* renamed from: I */
        public b m39539I(float f11) {
            this.f34090f = new C14692a(f11);
            return this;
        }

        /* renamed from: J */
        public b m39540J(InterfaceC14695d interfaceC14695d) {
            this.f34090f = interfaceC14695d;
            return this;
        }

        /* renamed from: m */
        public C11020a m39541m() {
            return new C11020a(this);
        }

        /* renamed from: o */
        public b m39542o(float f11) {
            return m39535E(f11).m39539I(f11).m39553z(f11).m39549v(f11);
        }

        /* renamed from: p */
        public b m39543p(InterfaceC14695d interfaceC14695d) {
            return m39536F(interfaceC14695d).m39540J(interfaceC14695d).m39531A(interfaceC14695d).m39550w(interfaceC14695d);
        }

        /* renamed from: q */
        public b m39544q(int i11, float f11) {
            return m39545r(AbstractC14700i.m51796a(i11)).m39542o(f11);
        }

        /* renamed from: r */
        public b m39545r(AbstractC14696e abstractC14696e) {
            return m39534D(abstractC14696e).m39538H(abstractC14696e).m39552y(abstractC14696e).m39548u(abstractC14696e);
        }

        /* renamed from: s */
        public b m39546s(C14698g c14698g) {
            this.f34095k = c14698g;
            return this;
        }

        /* renamed from: t */
        public b m39547t(int i11, InterfaceC14695d interfaceC14695d) {
            return m39548u(AbstractC14700i.m51796a(i11)).m39550w(interfaceC14695d);
        }

        /* renamed from: u */
        public b m39548u(AbstractC14696e abstractC14696e) {
            this.f34088d = abstractC14696e;
            float fM39530n = m39530n(abstractC14696e);
            if (fM39530n != -1.0f) {
                m39549v(fM39530n);
            }
            return this;
        }

        /* renamed from: v */
        public b m39549v(float f11) {
            this.f34092h = new C14692a(f11);
            return this;
        }

        /* renamed from: w */
        public b m39550w(InterfaceC14695d interfaceC14695d) {
            this.f34092h = interfaceC14695d;
            return this;
        }

        /* renamed from: x */
        public b m39551x(int i11, InterfaceC14695d interfaceC14695d) {
            return m39552y(AbstractC14700i.m51796a(i11)).m39531A(interfaceC14695d);
        }

        /* renamed from: y */
        public b m39552y(AbstractC14696e abstractC14696e) {
            this.f34087c = abstractC14696e;
            float fM39530n = m39530n(abstractC14696e);
            if (fM39530n != -1.0f) {
                m39553z(fM39530n);
            }
            return this;
        }

        /* renamed from: z */
        public b m39553z(float f11) {
            this.f34091g = new C14692a(f11);
            return this;
        }

        public b(C11020a c11020a) {
            this.f34085a = AbstractC14700i.m51797b();
            this.f34086b = AbstractC14700i.m51797b();
            this.f34087c = AbstractC14700i.m51797b();
            this.f34088d = AbstractC14700i.m51797b();
            this.f34089e = new C14692a(0.0f);
            this.f34090f = new C14692a(0.0f);
            this.f34091g = new C14692a(0.0f);
            this.f34092h = new C14692a(0.0f);
            this.f34093i = AbstractC14700i.m51798c();
            this.f34094j = AbstractC14700i.m51798c();
            this.f34095k = AbstractC14700i.m51798c();
            this.f34096l = AbstractC14700i.m51798c();
            this.f34085a = c11020a.f34073a;
            this.f34086b = c11020a.f34074b;
            this.f34087c = c11020a.f34075c;
            this.f34088d = c11020a.f34076d;
            this.f34089e = c11020a.f34077e;
            this.f34090f = c11020a.f34078f;
            this.f34091g = c11020a.f34079g;
            this.f34092h = c11020a.f34080h;
            this.f34093i = c11020a.f34081i;
            this.f34094j = c11020a.f34082j;
            this.f34095k = c11020a.f34083k;
            this.f34096l = c11020a.f34084l;
        }
    }

    public C11020a() {
        this.f34073a = AbstractC14700i.m51797b();
        this.f34074b = AbstractC14700i.m51797b();
        this.f34075c = AbstractC14700i.m51797b();
        this.f34076d = AbstractC14700i.m51797b();
        this.f34077e = new C14692a(0.0f);
        this.f34078f = new C14692a(0.0f);
        this.f34079g = new C14692a(0.0f);
        this.f34080h = new C14692a(0.0f);
        this.f34081i = AbstractC14700i.m51798c();
        this.f34082j = AbstractC14700i.m51798c();
        this.f34083k = AbstractC14700i.m51798c();
        this.f34084l = AbstractC14700i.m51798c();
    }
}
