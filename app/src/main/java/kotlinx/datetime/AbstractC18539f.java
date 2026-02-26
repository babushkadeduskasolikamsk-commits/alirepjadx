package kotlinx.datetime;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.format.InterfaceC18585j;

/* renamed from: kotlinx.datetime.f */
/* loaded from: classes6.dex */
public abstract class AbstractC18539f {
    /* renamed from: a */
    public static final String m59560a(LocalDateTime localDateTime, InterfaceC18585j format) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return format.mo59632a(localDateTime);
    }

    /* renamed from: b */
    public static final InterfaceC18585j m59561b() {
        return LocalDateTime.C18531a.f53837a.m59512a();
    }
}
