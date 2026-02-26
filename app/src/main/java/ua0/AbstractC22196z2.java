package ua0;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21832f;

/* renamed from: ua0.z2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22196z2 implements InterfaceC21832f, InterfaceC21830d {

    /* renamed from: a */
    public final ArrayList f65839a = new ArrayList();

    /* renamed from: G */
    private final boolean m70714G(InterfaceC21492f interfaceC21492f, int i11) {
        m70719Y(mo70591W(interfaceC21492f, i11));
        return true;
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: B */
    public final void mo69748B(InterfaceC21492f descriptor, int i11, short s11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60108R(mo70591W(descriptor, i11), s11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: C */
    public final void mo69749C(InterfaceC21492f descriptor, int i11, boolean z11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60099I(mo70591W(descriptor, i11), z11);
    }

    /* renamed from: D */
    public void mo60156D(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (m70714G(descriptor, i11)) {
            m70715H(serializer, obj);
        }
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: E */
    public final void mo60136E(int i11) {
        mo60106P(m70718X(), i11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: F */
    public final void mo60135F(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        mo60109S(m70718X(), value);
    }

    /* renamed from: H */
    public void m70715H(InterfaceC20427l interfaceC20427l, Object obj) {
        InterfaceC21832f.a.m69769c(this, interfaceC20427l, obj);
    }

    /* renamed from: I */
    public abstract void mo60099I(Object obj, boolean z11);

    /* renamed from: J */
    public abstract void mo60100J(Object obj, byte b11);

    /* renamed from: K */
    public abstract void mo60101K(Object obj, char c11);

    /* renamed from: L */
    public abstract void mo60102L(Object obj, double d11);

    /* renamed from: M */
    public abstract void mo60103M(Object obj, InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: N */
    public abstract void mo60104N(Object obj, float f11);

    /* renamed from: O */
    public InterfaceC21832f mo60105O(Object obj, InterfaceC21492f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        m70719Y(obj);
        return this;
    }

    /* renamed from: P */
    public abstract void mo60106P(Object obj, int i11);

    /* renamed from: Q */
    public abstract void mo60107Q(Object obj, long j11);

    /* renamed from: R */
    public abstract void mo60108R(Object obj, short s11);

    /* renamed from: S */
    public abstract void mo60109S(Object obj, String str);

    /* renamed from: T */
    public abstract void mo60110T(InterfaceC21492f interfaceC21492f);

    /* renamed from: U */
    public final Object m70716U() {
        return CollectionsKt.last((List) this.f65839a);
    }

    /* renamed from: V */
    public final Object m70717V() {
        return CollectionsKt.lastOrNull((List) this.f65839a);
    }

    /* renamed from: W */
    public abstract Object mo70591W(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: X */
    public final Object m70718X() {
        if (this.f65839a.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList arrayList = this.f65839a;
        return arrayList.remove(CollectionsKt.getLastIndex(arrayList));
    }

    /* renamed from: Y */
    public final void m70719Y(Object obj) {
        this.f65839a.add(obj);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: c */
    public final void mo60221c(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.f65839a.isEmpty()) {
            m70718X();
        }
        mo60110T(descriptor);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: e */
    public final void mo69752e(InterfaceC21492f descriptor, int i11, double d11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60102L(mo70591W(descriptor, i11), d11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: f */
    public final void mo60222f(double d11) {
        mo60102L(m70718X(), d11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: g */
    public InterfaceC21832f mo60117g(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60105O(m70718X(), descriptor);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: h */
    public final void mo60138h(byte b11) {
        mo60100J(m70718X(), b11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: i */
    public final void mo69753i(InterfaceC21492f descriptor, int i11, long j11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60107Q(mo70591W(descriptor, i11), j11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: j */
    public final void mo69754j(InterfaceC21492f descriptor, int i11, float f11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60104N(mo70591W(descriptor, i11), f11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: k */
    public void mo69755k(InterfaceC21492f descriptor, int i11, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (m70714G(descriptor, i11)) {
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
        mo60106P(mo70591W(descriptor, i11), i12);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: n */
    public final void mo60139n(long j11) {
        mo60107Q(m70718X(), j11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: o */
    public abstract void mo60126o(InterfaceC20427l interfaceC20427l, Object obj);

    @Override // ta0.InterfaceC21830d
    /* renamed from: p */
    public final void mo69758p(InterfaceC21492f descriptor, int i11, byte b11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60100J(mo70591W(descriptor, i11), b11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: q */
    public final void mo60223q(InterfaceC21492f enumDescriptor, int i11) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        mo60103M(m70718X(), enumDescriptor, i11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: s */
    public final void mo69759s(InterfaceC21492f descriptor, int i11, String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        mo60109S(mo70591W(descriptor, i11), value);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: t */
    public final void mo60140t(short s11) {
        mo60108R(m70718X(), s11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: v */
    public final void mo60224v(boolean z11) {
        mo60099I(m70718X(), z11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: w */
    public final void mo69760w(InterfaceC21492f descriptor, int i11, char c11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        mo60101K(mo70591W(descriptor, i11), c11);
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: x */
    public final void mo60225x(float f11) {
        mo60104N(m70718X(), f11);
    }

    @Override // ta0.InterfaceC21830d
    /* renamed from: y */
    public final InterfaceC21832f mo69761y(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60105O(mo70591W(descriptor, i11), descriptor.mo68985g(i11));
    }

    @Override // ta0.InterfaceC21832f
    /* renamed from: z */
    public final void mo60226z(char c11) {
        mo60101K(m70718X(), c11);
    }
}
