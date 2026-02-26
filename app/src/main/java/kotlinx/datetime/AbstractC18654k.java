package kotlinx.datetime;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.UtcOffset;
import kotlinx.datetime.format.InterfaceC18585j;

/* renamed from: kotlinx.datetime.k */
/* loaded from: classes6.dex */
public abstract class AbstractC18654k {
    /* renamed from: a */
    public static final FixedOffsetTimeZone m59924a(UtcOffset utcOffset) {
        Intrinsics.checkNotNullParameter(utcOffset, "<this>");
        return new FixedOffsetTimeZone(utcOffset);
    }

    /* renamed from: b */
    public static final InterfaceC18585j m59925b() {
        return UtcOffset.C18533a.f53847a.m59538b();
    }
}
