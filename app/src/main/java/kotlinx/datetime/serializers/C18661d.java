package kotlinx.datetime.serializers;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.FixedOffsetTimeZone;
import kotlinx.datetime.TimeZone;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: kotlinx.datetime.serializers.d */
/* loaded from: classes6.dex */
public final class C18661d implements InterfaceC20417b {

    /* renamed from: a */
    public static final C18661d f54159a = new C18661d();

    /* renamed from: b */
    public static final InterfaceC21492f f54160b = AbstractC21499m.m69003c("kotlinx.datetime.FixedOffsetTimeZone", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FixedOffsetTimeZone deserialize(InterfaceC21831e decoder) throws Exception {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        TimeZone timeZoneM59531d = TimeZone.INSTANCE.m59531d(decoder.mo60198E());
        if (timeZoneM59531d instanceof FixedOffsetTimeZone) {
            return (FixedOffsetTimeZone) timeZoneM59531d;
        }
        throw new SerializationException("Timezone identifier '" + timeZoneM59531d + "' does not correspond to a fixed-offset timezone");
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, FixedOffsetTimeZone value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60135F(value.m59526b());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f54160b;
    }
}
