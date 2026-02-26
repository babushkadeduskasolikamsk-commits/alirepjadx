package rh0;

import android.os.Build;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC20822a {
    /* renamed from: a */
    public static final String m66678a(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (Build.VERSION.SDK_INT >= 24) {
            String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "{\n        SimpleDateForm…      .format(date)\n    }");
            return str;
        }
        StringBuilder sb2 = new StringBuilder(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(date));
        sb2.insert(sb2.length() - 2, ':');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "{\n        SimpleDateForm…        .toString()\n    }");
        return string;
    }
}
