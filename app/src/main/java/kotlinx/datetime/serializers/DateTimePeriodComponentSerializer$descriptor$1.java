package kotlinx.datetime.serializers;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sa0.C21487a;
import ua0.C22108g1;
import ua0.C22178v0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lsa0/a;", "", "invoke", "(Lsa0/a;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDateTimePeriodSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateTimePeriodSerializers.kt\nkotlinx/datetime/serializers/DateTimePeriodComponentSerializer$descriptor$1\n+ 2 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorsKt\n*L\n1#1,182:1\n297#2,8:183\n297#2,8:191\n297#2,8:199\n297#2,8:207\n297#2,8:215\n297#2,8:223\n297#2,8:231\n*S KotlinDebug\n*F\n+ 1 DateTimePeriodSerializers.kt\nkotlinx/datetime/serializers/DateTimePeriodComponentSerializer$descriptor$1\n*L\n23#1:183,8\n24#1:191,8\n25#1:199,8\n26#1:207,8\n27#1:215,8\n28#1:223,8\n29#1:231,8\n*E\n"})
/* loaded from: classes6.dex */
final class DateTimePeriodComponentSerializer$descriptor$1 extends Lambda implements Function1<C21487a, Unit> {
    public static final DateTimePeriodComponentSerializer$descriptor$1 INSTANCE = new DateTimePeriodComponentSerializer$descriptor$1();

    public DateTimePeriodComponentSerializer$descriptor$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C21487a c21487a) {
        invoke2(c21487a);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull C21487a buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        List listEmptyList = CollectionsKt.emptyList();
        C22178v0 c22178v0 = C22178v0.f65814a;
        buildClassSerialDescriptor.m68969a("years", c22178v0.getDescriptor(), listEmptyList, true);
        buildClassSerialDescriptor.m68969a("months", c22178v0.getDescriptor(), CollectionsKt.emptyList(), true);
        buildClassSerialDescriptor.m68969a("days", c22178v0.getDescriptor(), CollectionsKt.emptyList(), true);
        buildClassSerialDescriptor.m68969a("hours", c22178v0.getDescriptor(), CollectionsKt.emptyList(), true);
        buildClassSerialDescriptor.m68969a("minutes", c22178v0.getDescriptor(), CollectionsKt.emptyList(), true);
        buildClassSerialDescriptor.m68969a("seconds", c22178v0.getDescriptor(), CollectionsKt.emptyList(), true);
        buildClassSerialDescriptor.m68969a("nanoseconds", C22108g1.f65701a.getDescriptor(), CollectionsKt.emptyList(), true);
    }
}
