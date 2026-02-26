package ta0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20416a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;

/* renamed from: ta0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC21827a implements InterfaceC21831e, InterfaceC21829c {
    @Override // ta0.InterfaceC21829c
    /* renamed from: A */
    public int mo60355A(InterfaceC21492f interfaceC21492f) {
        return InterfaceC21829c.a.m69762a(this, interfaceC21492f);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: B */
    public int mo60197B(InterfaceC21492f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objM69747J).intValue();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: C */
    public final int mo60356C(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60209i();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: D */
    public final String mo60357D(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60198E();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: E */
    public String mo60198E() {
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.String");
        return (String) objM69747J;
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: F */
    public boolean mo60058F() {
        return true;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: G */
    public final double mo60358G(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60214t();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: H */
    public abstract byte mo60199H();

    /* renamed from: I */
    public Object m69746I(InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return mo60089x(deserializer);
    }

    /* renamed from: J */
    public Object m69747J() {
        throw new SerializationException(Reflection.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: b */
    public InterfaceC21829c mo60071b(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    /* renamed from: c */
    public void mo60072c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: e */
    public final byte mo60360e(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60199H();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: f */
    public final boolean mo60361f(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60216v();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: g */
    public final char mo60362g(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60217y();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: i */
    public abstract int mo60209i();

    @Override // ta0.InterfaceC21831e
    /* renamed from: j */
    public InterfaceC21831e mo60076j(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: k */
    public Void mo60210k() {
        return null;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: l */
    public final Object mo60363l(InterfaceC21492f descriptor, int i11, InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (deserializer.getDescriptor().mo68980b() || mo60058F()) ? m69746I(deserializer, obj) : mo60210k();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: m */
    public abstract long mo60211m();

    @Override // ta0.InterfaceC21829c
    /* renamed from: n */
    public boolean mo60364n() {
        return InterfaceC21829c.a.m69763b(this);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: o */
    public final long mo60365o(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60211m();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: p */
    public InterfaceC21831e mo60366p(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60076j(descriptor.mo68985g(i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: q */
    public abstract short mo60212q();

    @Override // ta0.InterfaceC21831e
    /* renamed from: r */
    public float mo60213r() {
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objM69747J).floatValue();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: s */
    public final float mo60367s(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60213r();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: t */
    public double mo60214t() {
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objM69747J).doubleValue();
    }

    /* renamed from: u */
    public Object mo60215u(InterfaceC21492f descriptor, int i11, InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return m69746I(deserializer, obj);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: v */
    public boolean mo60216v() {
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objM69747J).booleanValue();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: x */
    public Object mo60089x(InterfaceC20416a interfaceC20416a) {
        return InterfaceC21831e.a.m69766a(this, interfaceC20416a);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: y */
    public char mo60217y() {
        Object objM69747J = m69747J();
        Intrinsics.checkNotNull(objM69747J, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objM69747J).charValue();
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: z */
    public final short mo60368z(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60212q();
    }
}
