package ua0;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20416a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21831e;

/* renamed from: ua0.y2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22192y2 implements InterfaceC21831e, InterfaceC21829c {

    /* renamed from: a */
    public final ArrayList f65835a = new ArrayList();

    /* renamed from: b */
    public boolean f65836b;

    /* renamed from: K */
    public static final Object m70687K(AbstractC22192y2 abstractC22192y2, InterfaceC20416a interfaceC20416a, Object obj) {
        return (interfaceC20416a.getDescriptor().mo68980b() || abstractC22192y2.mo60058F()) ? abstractC22192y2.m70689M(interfaceC20416a, obj) : abstractC22192y2.mo60210k();
    }

    /* renamed from: L */
    public static final Object m70688L(AbstractC22192y2 abstractC22192y2, InterfaceC20416a interfaceC20416a, Object obj) {
        return abstractC22192y2.m70689M(interfaceC20416a, obj);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: A */
    public int mo60355A(InterfaceC21492f interfaceC21492f) {
        return InterfaceC21829c.a.m69762a(this, interfaceC21492f);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: B */
    public final int mo60197B(InterfaceC21492f enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return mo60063R(m70692b0(), enumDescriptor);
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: C */
    public final int mo60356C(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60066U(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: D */
    public final String mo60357D(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60069X(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: E */
    public final String mo60198E() {
        return mo60069X(m70692b0());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: G */
    public final double mo60358G(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60062Q(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: H */
    public final byte mo60199H() {
        return mo60060O(m70692b0());
    }

    /* renamed from: M */
    public Object m70689M(InterfaceC20416a deserializer, Object obj) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return mo60089x(deserializer);
    }

    /* renamed from: N */
    public abstract boolean mo60059N(Object obj);

    /* renamed from: O */
    public abstract byte mo60060O(Object obj);

    /* renamed from: P */
    public abstract char mo60061P(Object obj);

    /* renamed from: Q */
    public abstract double mo60062Q(Object obj);

    /* renamed from: R */
    public abstract int mo60063R(Object obj, InterfaceC21492f interfaceC21492f);

    /* renamed from: S */
    public abstract float mo60064S(Object obj);

    /* renamed from: T */
    public InterfaceC21831e mo60065T(Object obj, InterfaceC21492f inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        m70693c0(obj);
        return this;
    }

    /* renamed from: U */
    public abstract int mo60066U(Object obj);

    /* renamed from: V */
    public abstract long mo60067V(Object obj);

    /* renamed from: W */
    public abstract short mo60068W(Object obj);

    /* renamed from: X */
    public abstract String mo60069X(Object obj);

    /* renamed from: Y */
    public final Object m70690Y() {
        return CollectionsKt.lastOrNull((List) this.f65835a);
    }

    /* renamed from: Z */
    public abstract Object mo70583Z(InterfaceC21492f interfaceC21492f, int i11);

    /* renamed from: a0 */
    public final ArrayList m70691a0() {
        return this.f65835a;
    }

    /* renamed from: b0 */
    public final Object m70692b0() {
        ArrayList arrayList = this.f65835a;
        Object objRemove = arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        this.f65836b = true;
        return objRemove;
    }

    /* renamed from: c0 */
    public final void m70693c0(Object obj) {
        this.f65835a.add(obj);
    }

    /* renamed from: d0 */
    public final Object m70694d0(Object obj, Function0 function0) {
        m70693c0(obj);
        Object objInvoke = function0.invoke();
        if (!this.f65836b) {
            m70692b0();
        }
        this.f65836b = false;
        return objInvoke;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: e */
    public final byte mo60360e(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60060O(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: f */
    public final boolean mo60361f(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60059N(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: g */
    public final char mo60362g(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60061P(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: i */
    public final int mo60209i() {
        return mo60066U(m70692b0());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: j */
    public InterfaceC21831e mo60076j(InterfaceC21492f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60065T(m70692b0(), descriptor);
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: k */
    public final Void mo60210k() {
        return null;
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: l */
    public final Object mo60363l(InterfaceC21492f descriptor, int i11, final InterfaceC20416a deserializer, final Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return m70694d0(mo70583Z(descriptor, i11), new Function0() { // from class: ua0.x2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC22192y2.m70687K(this.f65828a, deserializer, obj);
            }
        });
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: m */
    public final long mo60211m() {
        return mo60067V(m70692b0());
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
        return mo60067V(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: p */
    public final InterfaceC21831e mo60366p(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60065T(mo70583Z(descriptor, i11), descriptor.mo68985g(i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: q */
    public final short mo60212q() {
        return mo60068W(m70692b0());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: r */
    public final float mo60213r() {
        return mo60064S(m70692b0());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: s */
    public final float mo60367s(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60064S(mo70583Z(descriptor, i11));
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: t */
    public final double mo60214t() {
        return mo60062Q(m70692b0());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: u */
    public final Object mo60215u(InterfaceC21492f descriptor, int i11, final InterfaceC20416a deserializer, final Object obj) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return m70694d0(mo70583Z(descriptor, i11), new Function0() { // from class: ua0.w2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC22192y2.m70688L(this.f65821a, deserializer, obj);
            }
        });
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: v */
    public final boolean mo60216v() {
        return mo60059N(m70692b0());
    }

    @Override // ta0.InterfaceC21831e
    /* renamed from: x */
    public abstract Object mo60089x(InterfaceC20416a interfaceC20416a);

    @Override // ta0.InterfaceC21831e
    /* renamed from: y */
    public final char mo60217y() {
        return mo60061P(m70692b0());
    }

    @Override // ta0.InterfaceC21829c
    /* renamed from: z */
    public final short mo60368z(InterfaceC21492f descriptor, int i11) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return mo60068W(mo70583Z(descriptor, i11));
    }
}
