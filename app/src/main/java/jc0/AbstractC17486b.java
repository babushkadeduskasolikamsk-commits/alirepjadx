package jc0;

import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.time.DurationKt;
import kotlin.time.InstantKt;

/* renamed from: jc0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC17486b {
    /* renamed from: b */
    public static final String m57164b(long j11) {
        String str;
        if (j11 <= -999500000) {
            str = ((j11 - 500000000) / InstantKt.NANOS_PER_SECOND) + " s ";
        } else if (j11 <= -999500) {
            str = ((j11 - 500000) / DurationKt.NANOS_IN_MILLIS) + " ms";
        } else if (j11 <= 0) {
            str = ((j11 - 500) / 1000) + " µs";
        } else if (j11 < 999500) {
            str = ((j11 + 500) / 1000) + " µs";
        } else if (j11 < 999500000) {
            str = ((j11 + 500000) / DurationKt.NANOS_IN_MILLIS) + " ms";
        } else {
            str = ((j11 + 500000000) / InstantKt.NANOS_PER_SECOND) + " s ";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        return str2;
    }

    /* renamed from: c */
    public static final void m57165c(AbstractC17485a abstractC17485a, C17488d c17488d, String str) {
        Logger loggerM57193a = C17489e.f50556j.m57193a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c17488d.m57172f());
        sb2.append(' ');
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
        sb2.append(str2);
        sb2.append(": ");
        sb2.append(abstractC17485a.m57157b());
        loggerM57193a.fine(sb2.toString());
    }
}
