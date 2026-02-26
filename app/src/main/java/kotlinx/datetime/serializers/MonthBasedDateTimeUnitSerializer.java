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
import ua0.C22178v0;

/* loaded from: classes6.dex */
public final class MonthBasedDateTimeUnitSerializer implements InterfaceC20417b {

    /* renamed from: a */
    public static final MonthBasedDateTimeUnitSerializer f54151a = new MonthBasedDateTimeUnitSerializer();

    /* renamed from: b */
    public static final Lazy f54152b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<InterfaceC21492f>() { // from class: kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC21492f invoke() {
            return AbstractC21499m.m69004d("kotlinx.datetime.MonthBased", new InterfaceC21492f[0], new Function1<C21487a, Unit>() { // from class: kotlinx.datetime.serializers.MonthBasedDateTimeUnitSerializer$descriptor$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C21487a c21487a) {
                    invoke2(c21487a);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull C21487a buildClassSerialDescriptor) {
                    Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                    buildClassSerialDescriptor.m68969a("months", C22178v0.f65814a.getDescriptor(), CollectionsKt.emptyList(), false);
                }
            });
        }
    });

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DateTimeUnit.MonthBased deserialize(InterfaceC21831e decoder) {
        int iMo60356C;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor);
        boolean z11 = true;
        if (!interfaceC21829cMo60071b.mo60364n()) {
            iMo60356C = 0;
            boolean z12 = false;
            while (true) {
                MonthBasedDateTimeUnitSerializer monthBasedDateTimeUnitSerializer = f54151a;
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(monthBasedDateTimeUnitSerializer.getDescriptor());
                if (iMo60093w == -1) {
                    z11 = z12;
                    break;
                }
                if (iMo60093w != 0) {
                    AbstractC18660c.m59943a(iMo60093w);
                    throw new KotlinNothingValueException();
                }
                iMo60356C = interfaceC21829cMo60071b.mo60356C(monthBasedDateTimeUnitSerializer.getDescriptor(), 0);
                z12 = true;
            }
        } else {
            iMo60356C = interfaceC21829cMo60071b.mo60356C(f54151a.getDescriptor(), 0);
        }
        Unit unit = Unit.INSTANCE;
        interfaceC21829cMo60071b.mo60072c(descriptor);
        if (z11) {
            return new DateTimeUnit.MonthBased(iMo60356C);
        }
        throw new MissingFieldException("months", getDescriptor().mo68986h());
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, DateTimeUnit.MonthBased value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f descriptor = getDescriptor();
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor);
        interfaceC21830dMo60114b.mo69757m(f54151a.getDescriptor(), 0, value.getMonths());
        interfaceC21830dMo60114b.mo60221c(descriptor);
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return (InterfaceC21492f) f54152b.getValue();
    }
}
