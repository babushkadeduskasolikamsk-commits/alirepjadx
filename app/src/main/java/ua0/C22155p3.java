package ua0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.p3 */
/* loaded from: classes3.dex */
public final class C22155p3 implements InterfaceC20417b {

    /* renamed from: b */
    public static final C22155p3 f65779b = new C22155p3();

    /* renamed from: a */
    public final /* synthetic */ C22175u1 f65780a = new C22175u1("kotlin.Unit", Unit.INSTANCE);

    /* renamed from: a */
    public void m70625a(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        this.f65780a.deserialize(decoder);
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, Unit value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f65780a.serialize(encoder, value);
    }

    @Override // qa0.InterfaceC20416a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
        m70625a(interfaceC21831e);
        return Unit.INSTANCE;
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65780a.getDescriptor();
    }
}
