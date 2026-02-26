package kotlinx.datetime;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.format.InterfaceC18585j;

/* renamed from: kotlinx.datetime.g */
/* loaded from: classes6.dex */
public abstract class AbstractC18606g {
    /* renamed from: a */
    public static final String m59826a(LocalTime localTime, InterfaceC18585j format) {
        Intrinsics.checkNotNullParameter(localTime, "<this>");
        Intrinsics.checkNotNullParameter(format, "format");
        return format.mo59632a(localTime);
    }

    /* renamed from: b */
    public static final InterfaceC18585j m59827b() {
        return LocalTime.C18532a.f53842a.m59524a();
    }
}
