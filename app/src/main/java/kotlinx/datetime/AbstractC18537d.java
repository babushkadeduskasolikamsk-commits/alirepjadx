package kotlinx.datetime;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import p315j$.time.DayOfWeek;

/* renamed from: kotlinx.datetime.d */
/* loaded from: classes6.dex */
public abstract class AbstractC18537d {

    /* renamed from: kotlinx.datetime.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ EnumEntries f53855a = EnumEntriesKt.enumEntries(DayOfWeek.values());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final DayOfWeek m59555a(int i11) {
        if (1 <= i11 && i11 < 8) {
            return (DayOfWeek) a.f53855a.get(i11 - 1);
        }
        throw new IllegalArgumentException(("Expected ISO day-of-week number in 1..7, got " + i11).toString());
    }

    /* renamed from: b */
    public static final int m59556b(DayOfWeek dayOfWeek) {
        Intrinsics.checkNotNullParameter(dayOfWeek, "<this>");
        return dayOfWeek.ordinal() + 1;
    }
}
