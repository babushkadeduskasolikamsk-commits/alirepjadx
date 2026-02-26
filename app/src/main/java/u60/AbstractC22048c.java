package u60;

import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u60.c */
/* loaded from: classes4.dex */
public abstract class AbstractC22048c {
    /* renamed from: a */
    public static final Locale m70292a(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return locale;
    }
}
