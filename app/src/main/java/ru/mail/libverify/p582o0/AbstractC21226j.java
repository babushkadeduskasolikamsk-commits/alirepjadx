package ru.mail.libverify.p582o0;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationManagerCompat;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import kotlin.text.StringsKt;
import ru.mail.libverify.p581n0.C21194i;

/* renamed from: ru.mail.libverify.o0.j */
/* loaded from: classes6.dex */
public abstract class AbstractC21226j {
    /* renamed from: a */
    public static final C21194i m68267a(Context context) {
        return (Build.VERSION.SDK_INT < 33 || AbstractC21229m.m68283m(context, "android.permission.POST_NOTIFICATIONS")) ? new C21194i(m68268b(context, context.getString(AbstractC14834h.f43846g))) : new C21194i(false);
    }

    /* renamed from: b */
    public static final boolean m68268b(Context context, String str) {
        try {
            NotificationManagerCompat notificationManagerCompatM6702b = NotificationManagerCompat.m6702b(context);
            if (!notificationManagerCompatM6702b.m6703a()) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 26) {
                return true;
            }
            if (str != null && !StringsKt.isBlank(str)) {
                NotificationChannel notificationChannelM6704c = notificationManagerCompatM6702b.m6704c(str);
                if (notificationChannelM6704c == null) {
                    return true;
                }
                AbstractC15131a.m52861j("NotificationUtils", "Notification channel " + str + " (importance: " + notificationChannelM6704c.getImportance() + ')');
                return notificationChannelM6704c.getImportance() != 0;
            }
            return false;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("NotificationUtils", "Failed to check notification availability", th2);
            return true;
        }
    }
}
