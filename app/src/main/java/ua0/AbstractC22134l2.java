package ua0;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.l2 */
/* loaded from: classes3.dex */
public abstract class AbstractC22134l2 extends AbstractC22177v {

    /* renamed from: b */
    public final InterfaceC21492f f65753b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC22134l2(InterfaceC20417b primitiveSerializer) {
        super(primitiveSerializer, null);
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        this.f65753b = new C22129k2(primitiveSerializer.getDescriptor());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: d */
    public final Iterator mo70407d(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // ua0.AbstractC22076a, qa0.InterfaceC20416a
    public final Object deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return m70409f(decoder, null);
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public final InterfaceC21492f getDescriptor() {
        return this.f65753b;
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final AbstractC22124j2 mo70404a() {
        return (AbstractC22124j2) mo70413k(mo70415r());
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int mo70405b(AbstractC22124j2 abstractC22124j2) {
        Intrinsics.checkNotNullParameter(abstractC22124j2, "<this>");
        return abstractC22124j2.mo70466d();
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void mo70406c(AbstractC22124j2 abstractC22124j2, int i11) {
        Intrinsics.checkNotNullParameter(abstractC22124j2, "<this>");
        abstractC22124j2.mo70465b(i11);
    }

    /* renamed from: r */
    public abstract Object mo70415r();

    @Override // ua0.AbstractC22177v
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo70451n(AbstractC22124j2 abstractC22124j2, int i11, Object obj) {
        Intrinsics.checkNotNullParameter(abstractC22124j2, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // ua0.AbstractC22177v, qa0.InterfaceC20427l
    public final void serialize(InterfaceC21832f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        int iMo70408e = mo70408e(obj);
        InterfaceC21492f interfaceC21492f = this.f65753b;
        InterfaceC21830d interfaceC21830dMo69756l = encoder.mo69756l(interfaceC21492f, iMo70408e);
        mo70416u(interfaceC21830dMo69756l, obj, iMo70408e);
        interfaceC21830dMo69756l.mo60221c(interfaceC21492f);
    }

    @Override // ua0.AbstractC22076a
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final Object mo70414l(AbstractC22124j2 abstractC22124j2) {
        Intrinsics.checkNotNullParameter(abstractC22124j2, "<this>");
        return abstractC22124j2.mo70464a();
    }

    /* renamed from: u */
    public abstract void mo70416u(InterfaceC21830d interfaceC21830d, Object obj, int i11);
}
