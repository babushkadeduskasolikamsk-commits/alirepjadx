package kotlinx.datetime.serializers;

import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.serialization.MissingFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.AbstractC21499m;
import sa0.C21487a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.C22108g1;

/* loaded from: classes6.dex */
public final class TimeBasedDateTimeUnitSerializer implements InterfaceC20417b {

    /* renamed from: a */
    public static final TimeBasedDateTimeUnitSerializer f54153a = new TimeBasedDateTimeUnitSerializer();

    /* renamed from: b */
    public static final Lazy f54154b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<InterfaceC21492f>() { // from class: kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC21492f invoke() {
            return AbstractC21499m.m69004d("kotlinx.datetime.TimeBased", new InterfaceC21492f[0], new Function1<C21487a, Unit>() { // from class: kotlinx.datetime.serializers.TimeBasedDateTimeUnitSerializer$descriptor$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C21487a c21487a) {
                    invoke2(c21487a);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull C21487a buildClassSerialDescriptor) {
                    Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                    buildClassSerialDescriptor.m68969a("nanoseconds", C22108g1.f65701a.getDescriptor(), CollectionsKt.emptyList(), false);
                }
            });
        }
    });

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DateTimeUnit.TimeBased deserialize(InterfaceC21831e decoder) {
        long jMo60365o;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        boolean z11 = true;
        if (!interfaceC21829cMo60071b.mo60364n()) {
            long jMo60365o2 = 0;
            boolean z12 = false;
            while (true) {
                TimeBasedDateTimeUnitSerializer timeBasedDateTimeUnitSerializer = f54153a;
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(timeBasedDateTimeUnitSerializer.getDescriptor());
                if (iMo60093w == -1) {
                    z11 = z12;
                    jMo60365o = jMo60365o2;
                    break;
                }
                if (iMo60093w != 0) {
                    AbstractC18660c.m59943a(iMo60093w);
                    throw new KotlinNothingValueException();
                }
                jMo60365o2 = interfaceC21829cMo60071b.mo60365o(timeBasedDateTimeUnitSerializer.getDescriptor(), 0);
                z12 = true;
            }
        } else {
            jMo60365o = interfaceC21829cMo60071b.mo60365o(f54153a.getDescriptor(), 0);
        }
        Unit unit = Unit.INSTANCE;
        interfaceC21829cMo60071b.mo60072c(descriptor);
        if (z11) {
            return new DateTimeUnit.TimeBased(jMo60365o);
        }
        throw new MissingFieldException("nanoseconds", getDescriptor().mo68986h());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, DateTimeUnit.TimeBased value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor);
        interfaceC21830dMo60114b.mo69753i(f54153a.getDescriptor(), 0, value.getNanoseconds());
        interfaceC21830dMo60114b.mo60221c(descriptor);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) f54154b.getValue();
    }
}
