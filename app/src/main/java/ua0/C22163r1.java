package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.r1 */
/* loaded from: classes3.dex */
public final class C22163r1 implements InterfaceC20417b {

    /* renamed from: a */
    public final InterfaceC20417b f65790a;

    /* renamed from: b */
    public final InterfaceC21492f f65791b;

    public C22163r1(InterfaceC20417b serializer) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f65790a = serializer;
        this.f65791b = new C22154p2(serializer.getDescriptor());
    }

    @Override // qa0.InterfaceC20416a
    public Object deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.mo60058F() ? decoder.mo60089x(this.f65790a) : decoder.mo60210k();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C22163r1.class == obj.getClass() && Intrinsics.areEqual(this.f65790a, ((C22163r1) obj).f65790a);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return this.f65791b;
    }

    public int hashCode() {
        return this.f65790a.hashCode();
    }

    @Override // qa0.InterfaceC20427l
    public void serialize(InterfaceC21832f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        if (obj == null) {
            encoder.mo60130r();
        } else {
            encoder.mo60098A();
            encoder.mo60126o(this.f65790a, obj);
        }
    }
}
