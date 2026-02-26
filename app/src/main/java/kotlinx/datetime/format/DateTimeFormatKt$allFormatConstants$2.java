package kotlinx.datetime.format;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.internal.format.C18617f;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0007\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"", "Lkotlin/Pair;", "", "Lkotlinx/datetime/internal/format/f;", "", "invoke", "()Ljava/util/List;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class DateTimeFormatKt$allFormatConstants$2 extends Lambda implements Function0<List<? extends Pair<? extends String, ? extends C18617f>>> {
    public static final DateTimeFormatKt$allFormatConstants$2 INSTANCE = new DateTimeFormatKt$allFormatConstants$2();

    public DateTimeFormatKt$allFormatConstants$2() {
        super(0);
    }

    private static final C18617f invoke$unwrap(InterfaceC18585j interfaceC18585j) {
        Intrinsics.checkNotNull(interfaceC18585j, "null cannot be cast to non-null type kotlinx.datetime.format.AbstractDateTimeFormat<*, *>");
        return ((AbstractC18567a) interfaceC18585j).mo59634c();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final List<? extends Pair<? extends String, ? extends C18617f>> invoke() {
        DateTimeComponents.Formats formats = DateTimeComponents.Formats.f53875a;
        Pair pairM57998to = TuplesKt.m57998to("dateTimeComponents(DateTimeComponents.Formats.RFC_1123)", invoke$unwrap(formats.m59577b()));
        Pair pairM57998to2 = TuplesKt.m57998to("dateTimeComponents(DateTimeComponents.Formats.ISO_DATE_TIME_OFFSET)", invoke$unwrap(formats.m59576a()));
        Pair pairM57998to3 = TuplesKt.m57998to("date(LocalDateTime.Formats.ISO)", invoke$unwrap(LocalDateTime.C18531a.f53837a.m59512a()));
        LocalDate.C18530a c18530a = LocalDate.C18530a.f53832a;
        Pair pairM57998to4 = TuplesKt.m57998to("date(LocalDate.Formats.ISO)", invoke$unwrap(c18530a.m59496a()));
        Pair pairM57998to5 = TuplesKt.m57998to("date(LocalDate.Formats.ISO_BASIC)", invoke$unwrap(c18530a.m59497b()));
        Pair pairM57998to6 = TuplesKt.m57998to("time(LocalTime.Formats.ISO)", invoke$unwrap(LocalTime.C18532a.f53842a.m59524a()));
        UtcOffset.C18533a c18533a = UtcOffset.C18533a.f53847a;
        return CollectionsKt.listOf((Object[]) new Pair[]{pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, pairM57998to6, TuplesKt.m57998to("offset(UtcOffset.Formats.ISO)", invoke$unwrap(c18533a.m59538b())), TuplesKt.m57998to("offset(UtcOffset.Formats.ISO_BASIC)", invoke$unwrap(c18533a.m59539c())), TuplesKt.m57998to("offset(UtcOffset.Formats.FOUR_DIGITS)", invoke$unwrap(c18533a.m59537a()))});
    }
}
