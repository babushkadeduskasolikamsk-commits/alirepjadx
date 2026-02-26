package qa0;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21832f;
import ua0.AbstractC22081b;
import ua0.AbstractC22086c;

/* renamed from: qa0.f */
/* loaded from: classes3.dex */
public abstract class AbstractC20421f {
    /* renamed from: a */
    public static final InterfaceC20416a m65347a(AbstractC22081b abstractC22081b, InterfaceC21829c decoder, String str) {
        Intrinsics.checkNotNullParameter(abstractC22081b, "<this>");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC20416a interfaceC20416aMo59926c = abstractC22081b.mo59926c(decoder, str);
        if (interfaceC20416aMo59926c != null) {
            return interfaceC20416aMo59926c;
        }
        AbstractC22086c.m70447a(str, abstractC22081b.mo59928e());
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public static final InterfaceC20427l m65348b(AbstractC22081b abstractC22081b, InterfaceC21832f encoder, Object value) {
        Intrinsics.checkNotNullParameter(abstractC22081b, "<this>");
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC20427l interfaceC20427lMo59927d = abstractC22081b.mo59927d(encoder, value);
        if (interfaceC20427lMo59927d != null) {
            return interfaceC20427lMo59927d;
        }
        AbstractC22086c.m70448b(Reflection.getOrCreateKotlinClass(value.getClass()), abstractC22081b.mo59928e());
        throw new KotlinNothingValueException();
    }
}
