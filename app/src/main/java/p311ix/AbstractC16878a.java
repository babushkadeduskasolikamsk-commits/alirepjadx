package p311ix;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import p315j$.util.DesugarTimeZone;

/* renamed from: ix.a */
/* loaded from: classes4.dex */
public abstract class AbstractC16878a {
    /* renamed from: a */
    public static final String m55874a(long j11, String timeZone, String pattern) {
        Intrinsics.checkNotNullParameter(timeZone, "timeZone");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        TimeZone timeZone2 = DesugarTimeZone.getTimeZone(timeZone);
        if (timeZone2 == null) {
            timeZone2 = TimeZone.getDefault();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, Locale.getDefault());
        simpleDateFormat.setTimeZone(timeZone2);
        String str = simpleDateFormat.format(Long.valueOf(j11));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
