package kotlinx.datetime.serializers;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DatePeriod;
import kotlinx.datetime.DateTimePeriod;
import kotlinx.serialization.SerializationException;
import qa0.InterfaceC20417b;
import sa0.AbstractC21491e;
import sa0.AbstractC21499m;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;

/* renamed from: kotlinx.datetime.serializers.a */
/* loaded from: classes6.dex */
public final class C18658a implements InterfaceC20417b {

    /* renamed from: a */
    public static final C18658a f54155a = new C18658a();

    /* renamed from: b */
    public static final InterfaceC21492f f54156b = AbstractC21499m.m69003c("kotlinx.datetime.DatePeriod", AbstractC21491e.i.f63734a);

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DatePeriod deserialize(InterfaceC21831e decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        DateTimePeriod dateTimePeriodM59459a = DateTimePeriod.INSTANCE.m59459a(decoder.mo60198E());
        if (dateTimePeriodM59459a instanceof DatePeriod) {
            return (DatePeriod) dateTimePeriodM59459a;
        }
        throw new SerializationException(dateTimePeriodM59459a + " is not a date-based period");
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, DatePeriod value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.mo60135F(value.toString());
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return f54156b;
    }
}
