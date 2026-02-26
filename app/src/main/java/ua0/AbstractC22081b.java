package ua0;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlinx.serialization.SerializationException;
import qa0.AbstractC20421f;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC22081b implements InterfaceC20417b {
    /* renamed from: b */
    public final Object m70437b(InterfaceC21829c interfaceC21829c) {
        return InterfaceC21829c.a.m69764c(interfaceC21829c, getDescriptor(), 1, AbstractC20421f.m65347a(this, interfaceC21829c, interfaceC21829c.mo60357D(getDescriptor(), 0)), null, 8, null);
    }

    /* renamed from: c */
    public InterfaceC20416a mo59926c(InterfaceC21829c decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return decoder.mo60070a().mo60267e(mo59928e(), str);
    }

    /* renamed from: d */
    public InterfaceC20427l mo59927d(InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return encoder.mo60112a().mo60268f(mo59928e(), value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.String] */
    @Override // qa0.InterfaceC20416a
    public final Object deserialize(InterfaceC21831e decoder) {
        Object objM70437b;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (interfaceC21829cMo60071b.mo60364n()) {
            objM70437b = m70437b(interfaceC21829cMo60071b);
        } else {
            Object objM69764c = null;
            while (true) {
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(getDescriptor());
                if (iMo60093w != -1) {
                    if (iMo60093w == 0) {
                        objectRef.element = interfaceC21829cMo60071b.mo60357D(getDescriptor(), iMo60093w);
                    } else {
                        if (iMo60093w != 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid index in polymorphic deserialization of ");
                            String str = (String) objectRef.element;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb2.append(str);
                            sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb2.append(iMo60093w);
                            throw new SerializationException(sb2.toString());
                        }
                        T t11 = objectRef.element;
                        if (t11 == 0) {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                        }
                        objectRef.element = t11;
                        objM69764c = InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, getDescriptor(), iMo60093w, AbstractC20421f.m65347a(this, interfaceC21829cMo60071b, (String) t11), null, 8, null);
                    }
                } else {
                    if (objM69764c == null) {
                        throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) objectRef.element)).toString());
                    }
                    Intrinsics.checkNotNull(objM69764c, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                    objM70437b = objM69764c;
                }
            }
        }
        interfaceC21829cMo60071b.mo60072c(descriptor);
        return objM70437b;
    }

    /* renamed from: e */
    public abstract KClass mo59928e();

    @Override // qa0.InterfaceC20427l
    public final void serialize(InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20427l interfaceC20427lM65348b = AbstractC20421f.m65348b(this, encoder, value);
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor);
        interfaceC21830dMo60114b.mo69759s(getDescriptor(), 0, interfaceC20427lM65348b.getDescriptor().mo68986h());
        InterfaceC21492f descriptor2 = getDescriptor();
        Intrinsics.checkNotNull(interfaceC20427lM65348b, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        interfaceC21830dMo60114b.mo69755k(descriptor2, 1, interfaceC20427lM65348b, value);
        interfaceC21830dMo60114b.mo60221c(descriptor);
    }
}
