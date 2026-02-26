package ua0;

import kotlin.jvm.internal.Intrinsics;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.InterfaceC22137m0;

/* renamed from: ua0.s0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22166s0 {

    /* renamed from: ua0.s0$a */
    public static final class a implements InterfaceC22137m0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC20417b f65796a;

        public a(InterfaceC20417b interfaceC20417b) {
            this.f65796a = interfaceC20417b;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{this.f65796a};
        }

        @Override // qa0.InterfaceC20416a
        public Object deserialize(InterfaceC21831e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public InterfaceC21492f getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // qa0.InterfaceC20427l
        public void serialize(InterfaceC21832f encoder, Object obj) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            throw new IllegalStateException("unsupported");
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    /* renamed from: a */
    public static final InterfaceC21492f m70646a(String name, InterfaceC20417b primitiveSerializer) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new C22162r0(name, new a(primitiveSerializer));
    }
}
