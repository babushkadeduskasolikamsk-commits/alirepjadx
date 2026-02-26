package kotlinx.serialization.protobuf.internal;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20416a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;

/* renamed from: kotlinx.serialization.protobuf.internal.j */
/* loaded from: classes3.dex */
public abstract class AbstractC18735j extends AbstractC18734i implements InterfaceC21831e, InterfaceC21829c {
    @Override // ta0.InterfaceC21829c
    /* renamed from: A */
    public int mo60355A(InterfaceC21492f interfaceC21492f) {
        return InterfaceC21829c.a.m69762a(this, interfaceC21492f);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: B */
    public final int mo60197B(InterfaceC21492f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return mo60279T(m60353M(), enumDescriptor);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: C */
    public final int mo60356C(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60281W(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: D */
    public final String mo60357D(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60284Z(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: E */
    public final String mo60198E() {
        return mo60284Z(m60353M());
    }

    /* renamed from: F */
    public abstract boolean mo60058F();

    @Override // ta0.InterfaceC21829c
    /* renamed from: G */
    public final double mo60358G(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60278S(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: H */
    public final byte mo60199H() {
        return mo60276Q(m60353M());
    }

    /* renamed from: O */
    public abstract Object mo60274O(InterfaceC20416a interfaceC20416a, Object obj);

    /* renamed from: P */
    public abstract boolean mo60275P(long j11);

    /* renamed from: Q */
    public abstract byte mo60276Q(long j11);

    /* renamed from: R */
    public abstract char mo60277R(long j11);

    /* renamed from: S */
    public abstract double mo60278S(long j11);

    /* renamed from: T */
    public abstract int mo60279T(long j11, InterfaceC21492f interfaceC21492f);

    /* renamed from: U */
    public abstract float mo60280U(long j11);

    /* renamed from: V */
    public InterfaceC21831e m60359V(long j11, InterfaceC21492f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        m60354N(j11);
        return this;
    }

    /* renamed from: W */
    public abstract int mo60281W(long j11);

    /* renamed from: X */
    public abstract long mo60282X(long j11);

    /* renamed from: Y */
    public abstract short mo60283Y(long j11);

    /* renamed from: Z */
    public abstract String mo60284Z(long j11);

    /* renamed from: a0 */
    public abstract long mo60285a0(InterfaceC21492f interfaceC21492f, int i11);

    @Override // ta0.InterfaceC21829c
    /* renamed from: e */
    public final byte mo60360e(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60276Q(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: f */
    public final boolean mo60361f(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60275P(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: g */
    public final char mo60362g(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60277R(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: i */
    public final int mo60209i() {
        return mo60281W(m60353M());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: j */
    public InterfaceC21831e mo60076j(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return m60359V(m60352L(), descriptor);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: k */
    public final Void mo60210k() {
        return null;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: l */
    public final Object mo60363l(InterfaceC21492f descriptor, int i11, InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        m60354N(mo60285a0(descriptor, i11));
        return mo60058F() ? mo60274O(deserializer, obj) : mo60210k();
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: m */
    public final long mo60211m() {
        return mo60282X(m60353M());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: n */
    public boolean mo60364n() {
        return InterfaceC21829c.a.m69763b(this);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: o */
    public final long mo60365o(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60282X(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: p */
    public InterfaceC21831e mo60366p(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return m60359V(mo60285a0(descriptor, i11), descriptor.mo68985g(i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: q */
    public final short mo60212q() {
        return mo60283Y(m60353M());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: r */
    public final float mo60213r() {
        return mo60280U(m60353M());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: s */
    public final float mo60367s(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60280U(mo60285a0(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: t */
    public final double mo60214t() {
        return mo60278S(m60353M());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: u */
    public final Object mo60215u(InterfaceC21492f descriptor, int i11, InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        m60354N(mo60285a0(descriptor, i11));
        return mo60274O(deserializer, obj);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: v */
    public final boolean mo60216v() {
        return mo60275P(m60353M());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: y */
    public final char mo60217y() {
        return mo60277R(m60353M());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: z */
    public final short mo60368z(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60283Y(mo60285a0(descriptor, i11));
    }
}
