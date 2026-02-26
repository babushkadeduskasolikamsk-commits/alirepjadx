package ta0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;
import ua0.C22148o1;

/* renamed from: ta0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC21828b implements InterfaceC21832f, InterfaceC21830d {
    @Override // ta0.InterfaceC21832f
    /* renamed from: A */
    public void mo60098A() {
        InterfaceC21832f.a.m69768b(this);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: B */
    public final void mo69748B(InterfaceC21492f descriptor, int i11, short s11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60140t(s11);
        }
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: C */
    public final void mo69749C(InterfaceC21492f descriptor, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60224v(z11);
        }
    }

    /* renamed from: D */
    public void mo60156D(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (mo60219G(descriptor, i11)) {
            m69750H(serializer, obj);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: E */
    public void mo60136E(int i11) {
        mo69751I(Integer.valueOf(i11));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: F */
    public void mo60135F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mo69751I(value);
    }

    /* renamed from: G */
    public boolean mo60219G(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return true;
    }

    /* renamed from: H */
    public void m69750H(InterfaceC20427l interfaceC20427l, Object obj) {
        InterfaceC21832f.a.m69769c(this, interfaceC20427l, obj);
    }

    /* renamed from: I */
    public void mo69751I(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + " is not supported by " + Reflection.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: b */
    public InterfaceC21830d mo60114b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    /* renamed from: c */
    public void mo60221c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: e */
    public final void mo69752e(InterfaceC21492f descriptor, int i11, double d11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60222f(d11);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: f */
    public void mo60222f(double d11) {
        mo69751I(Double.valueOf(d11));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: g */
    public InterfaceC21832f mo60117g(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: h */
    public void mo60138h(byte b11) {
        mo69751I(Byte.valueOf(b11));
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: i */
    public final void mo69753i(InterfaceC21492f descriptor, int i11, long j11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60139n(j11);
        }
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: j */
    public final void mo69754j(InterfaceC21492f descriptor, int i11, float f11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60225x(f11);
        }
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: k */
    public void mo69755k(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (mo60219G(descriptor, i11)) {
            mo60126o(serializer, obj);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: l */
    public InterfaceC21830d mo69756l(InterfaceC21492f interfaceC21492f, int i11) {
        return InterfaceC21832f.a.m69767a(this, interfaceC21492f, i11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: m */
    public final void mo69757m(InterfaceC21492f descriptor, int i11, int i12) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60136E(i12);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: n */
    public void mo60139n(long j11) {
        mo69751I(Long.valueOf(j11));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: o */
    public void mo60126o(InterfaceC20427l interfaceC20427l, Object obj) {
        InterfaceC21832f.a.m69770d(this, interfaceC20427l, obj);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: p */
    public final void mo69758p(InterfaceC21492f descriptor, int i11, byte b11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60138h(b11);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: q */
    public void mo60223q(InterfaceC21492f enumDescriptor, int i11) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo69751I(Integer.valueOf(i11));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: r */
    public void mo60130r() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: s */
    public final void mo69759s(InterfaceC21492f descriptor, int i11, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        if (mo60219G(descriptor, i11)) {
            mo60135F(value);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: t */
    public void mo60140t(short s11) {
        mo69751I(Short.valueOf(s11));
    }

    /* renamed from: u */
    public boolean mo60133u(InterfaceC21492f interfaceC21492f, int i11) {
        return InterfaceC21830d.a.m69765a(this, interfaceC21492f, i11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: v */
    public void mo60224v(boolean z11) {
        mo69751I(Boolean.valueOf(z11));
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: w */
    public final void mo69760w(InterfaceC21492f descriptor, int i11, char c11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (mo60219G(descriptor, i11)) {
            mo60226z(c11);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: x */
    public void mo60225x(float f11) {
        mo69751I(Float.valueOf(f11));
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: y */
    public final InterfaceC21832f mo69761y(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60219G(descriptor, i11) ? mo60117g(descriptor.mo68985g(i11)) : C22148o1.f65765a;
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: z */
    public void mo60226z(char c11) {
        mo69751I(Character.valueOf(c11));
    }
}
