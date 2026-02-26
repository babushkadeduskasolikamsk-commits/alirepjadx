package kotlinx.datetime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.DateTimeComponents;
import kotlinx.datetime.format.DateTimeComponentsKt;
import kotlinx.datetime.format.InterfaceC18585j;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public abstract class InstantKt {
    /* renamed from: a */
    public static final String m59485a(final Instant instant, InterfaceC18585j format, final UtcOffset offset) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(offset, "offset");
        return DateTimeComponentsKt.m59580b(format, new Function1<DateTimeComponents, Unit>() { // from class: kotlinx.datetime.InstantKt$format$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeComponents dateTimeComponents) {
                invoke2(dateTimeComponents);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DateTimeComponents format2) {
                Intrinsics.checkNotNullParameter(format2, "$this$format");
                format2.m59570e(instant, offset);
            }
        });
    }
}
