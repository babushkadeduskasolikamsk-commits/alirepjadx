package ru.mail.libverify.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import eh0.C14254a;
import ru.mail.libverify.p581n0.AbstractC21192g;

/* renamed from: ru.mail.libverify.notifications.h */
/* loaded from: classes6.dex */
public abstract class AbstractC21207h extends AbstractC21192g {

    /* renamed from: ru.mail.libverify.notifications.h$a */
    public static class a extends AbstractC21192g.a {
        public a(Context context, String str) {
            super(context, new Intent(context, (Class<?>) NotificationService.class), str);
        }

        @Override // ru.mail.libverify.p581n0.AbstractC21192g.a
        /* renamed from: a */
        public final PendingIntent mo68183a() {
            return PendingIntent.getService(this.f62972b, AbstractC21192g.a.f62970c.nextInt(), this.f62971a, new C14254a().m50327b().m50328c().m50326a());
        }
    }

    /* renamed from: ru.mail.libverify.notifications.h$b */
    public static class b extends AbstractC21192g.a {
        public b(SmsCodeNotificationActivity smsCodeNotificationActivity) {
            Intent intent = new Intent(smsCodeNotificationActivity, (Class<?>) SettingsActivity.class);
            super(smsCodeNotificationActivity, intent, null);
            intent.setFlags(335544320);
        }

        @Override // ru.mail.libverify.p581n0.AbstractC21192g.a
        /* renamed from: a */
        public final PendingIntent mo68183a() {
            return PendingIntent.getActivity(this.f62972b, AbstractC21192g.a.f62970c.nextInt(), this.f62971a, new C14254a().m50327b().m50328c().m50326a());
        }
    }

    /* renamed from: ru.mail.libverify.notifications.h$c */
    public static class c extends AbstractC21192g.a {
        public c(Context context) {
            Intent intent = new Intent(context, (Class<?>) SmsCodeNotificationActivity.class);
            super(context, intent, null);
            intent.setFlags(335544320);
        }

        @Override // ru.mail.libverify.p581n0.AbstractC21192g.a
        /* renamed from: a */
        public final PendingIntent mo68183a() {
            return PendingIntent.getActivity(this.f62972b, AbstractC21192g.a.f62970c.nextInt(), this.f62971a, new C14254a().m50327b().m50328c().m50326a());
        }
    }

    public AbstractC21207h(Context context) {
        super(context);
    }
}
