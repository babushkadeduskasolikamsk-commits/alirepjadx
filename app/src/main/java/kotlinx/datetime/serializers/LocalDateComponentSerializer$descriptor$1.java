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
import ua0.C22176u2;
import ua0.C22178v0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lsa0/a;", "", "invoke", "(Lsa0/a;)V", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocalDateSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalDateSerializers.kt\nkotlinx/datetime/serializers/LocalDateComponentSerializer$descriptor$1\n+ 2 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorsKt\n*L\n1#1,79:1\n297#2,8:80\n297#2,8:88\n297#2,8:96\n*S KotlinDebug\n*F\n+ 1 LocalDateSerializers.kt\nkotlinx/datetime/serializers/LocalDateComponentSerializer$descriptor$1\n*L\n44#1:80,8\n45#1:88,8\n46#1:96,8\n*E\n"})
/* loaded from: classes6.dex */
final class LocalDateComponentSerializer$descriptor$1 extends Lambda implements Function1<C21487a, Unit> {
    public static final LocalDateComponentSerializer$descriptor$1 INSTANCE = new LocalDateComponentSerializer$descriptor$1();

    public LocalDateComponentSerializer$descriptor$1() {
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
        buildClassSerialDescriptor.m68969a("year", C22178v0.f65814a.getDescriptor(), CollectionsKt.emptyList(), false);
        List listEmptyList = CollectionsKt.emptyList();
        C22176u2 c22176u2 = C22176u2.f65811a;
        buildClassSerialDescriptor.m68969a("month", c22176u2.getDescriptor(), listEmptyList, false);
        buildClassSerialDescriptor.m68969a("day", c22176u2.getDescriptor(), CollectionsKt.emptyList(), false);
    }
}
