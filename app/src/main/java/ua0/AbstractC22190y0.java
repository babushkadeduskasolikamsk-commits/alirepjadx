package ua0;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: ua0.y0 */
/* loaded from: classes3.dex */
public abstract class AbstractC22190y0 implements InterfaceC20417b {

    /* renamed from: a */
    public final InterfaceC20417b f65833a;

    /* renamed from: b */
    public final InterfaceC20417b f65834b;

    public /* synthetic */ AbstractC22190y0(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC20417b, interfaceC20417b2);
    }

    /* renamed from: a */
    public abstract Object mo70536a(Object obj);

    /* renamed from: b */
    public final InterfaceC20417b m70683b() {
        return this.f65833a;
    }

    /* renamed from: c */
    public abstract Object mo70537c(Object obj);

    /* renamed from: d */
    public final InterfaceC20417b m70684d() {
        return this.f65834b;
    }

    @Override // qa0.InterfaceC20416a
    public Object deserialize(InterfaceC21831e decoder) {
        Object objMo70538e;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        if (interfaceC21829cMo60071b.mo60364n()) {
            objMo70538e = mo70538e(InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, getDescriptor(), 0, m70683b(), null, 8, null), InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, getDescriptor(), 1, m70684d(), null, 8, null));
        } else {
            Object objM69764c = AbstractC22090c3.f65671a;
            Object objM69764c2 = AbstractC22090c3.f65671a;
            while (true) {
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(getDescriptor());
                if (iMo60093w != -1) {
                    if (iMo60093w == 0) {
                        objM69764c = InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, getDescriptor(), 0, m70683b(), null, 8, null);
                    } else {
                        if (iMo60093w != 1) {
                            throw new SerializationException("Invalid index: " + iMo60093w);
                        }
                        objM69764c2 = InterfaceC21829c.a.m69764c(interfaceC21829cMo60071b, getDescriptor(), 1, m70684d(), null, 8, null);
                    }
                } else {
                    if (objM69764c == AbstractC22090c3.f65671a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objM69764c2 == AbstractC22090c3.f65671a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    objMo70538e = mo70538e(objM69764c, objM69764c2);
                }
            }
        }
        interfaceC21829cMo60071b.mo60072c(descriptor);
        return objMo70538e;
    }

    /* renamed from: e */
    public abstract Object mo70538e(Object obj, Object obj2);

    @Override // qa0.InterfaceC20427l
    public void serialize(InterfaceC21832f encoder, Object obj) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(getDescriptor());
        interfaceC21830dMo60114b.mo69755k(getDescriptor(), 0, this.f65833a, mo70536a(obj));
        interfaceC21830dMo60114b.mo69755k(getDescriptor(), 1, this.f65834b, mo70537c(obj));
        interfaceC21830dMo60114b.mo60221c(getDescriptor());
    }

    public AbstractC22190y0(InterfaceC20417b interfaceC20417b, InterfaceC20417b interfaceC20417b2) {
        this.f65833a = interfaceC20417b;
        this.f65834b = interfaceC20417b2;
    }
}
