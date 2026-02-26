package kotlinx.datetime;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.format.InterfaceC18585j;

/* renamed from: kotlinx.datetime.e */
/* loaded from: classes6.dex */
public abstract class AbstractC18538e {
    /* renamed from: a */
    public static final LocalDateTime m59557a(LocalDate localDate, LocalTime time) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(time, "time");
        return new LocalDateTime(localDate, time);
    }

    /* renamed from: b */
    public static final String m59558b(LocalDate localDate, InterfaceC18585j format) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return format.mo59632a(localDate);
    }

    /* renamed from: c */
    public static final InterfaceC18585j m59559c() {
        return LocalDate.C18530a.f53832a.m59496a();
    }
}
