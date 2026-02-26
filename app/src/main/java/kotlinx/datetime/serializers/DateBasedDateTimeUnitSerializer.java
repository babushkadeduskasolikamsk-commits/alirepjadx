package kotlinx.datetime.serializers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.datetime.DateTimeUnit;
import org.jetbrains.annotations.NotNull;
import qa0.C20425j;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21832f;
import ua0.AbstractC22081b;

/* loaded from: classes6.dex */
public final class DateBasedDateTimeUnitSerializer extends AbstractC22081b {

    /* renamed from: a */
    public static final DateBasedDateTimeUnitSerializer f54145a = new DateBasedDateTimeUnitSerializer();

    /* renamed from: b */
    public static final Lazy f54146b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<C20425j>() { // from class: kotlinx.datetime.serializers.DateBasedDateTimeUnitSerializer$impl$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final C20425j invoke() {
            return new C20425j("kotlinx.datetime.DateTimeUnit.DateBased", Reflection.getOrCreateKotlinClass(DateTimeUnit.DateBased.class), new KClass[]{Reflection.getOrCreateKotlinClass(DateTimeUnit.DayBased.class), Reflection.getOrCreateKotlinClass(DateTimeUnit.MonthBased.class)}, new InterfaceC20417b[]{DayBasedDateTimeUnitSerializer.f54149a, MonthBasedDateTimeUnitSerializer.f54151a});
        }
    });

    @Override // ua0.AbstractC22081b
    /* renamed from: c */
    public InterfaceC20416a mo59926c(InterfaceC21829c decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return m59930g().mo59926c(decoder, str);
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: e */
    public KClass mo59928e() {
        return Reflection.getOrCreateKotlinClass(DateTimeUnit.DateBased.class);
    }

    @Override // ua0.AbstractC22081b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceC20427l mo59927d(InterfaceC21832f encoder, DateTimeUnit.DateBased value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        return m59930g().mo59927d(encoder, value);
    }

    /* renamed from: g */
    public final C20425j m59930g() {
        return (C20425j) f54146b.getValue();
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return m59930g().getDescriptor();
    }
}
