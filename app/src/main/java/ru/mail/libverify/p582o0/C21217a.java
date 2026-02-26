package ru.mail.libverify.p582o0;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import eh0.C14254a;
import hh0.AbstractC15131a;
import hh0.AbstractC15135e;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import lf0.AbstractC18921a;

/* renamed from: ru.mail.libverify.o0.a */
/* loaded from: classes6.dex */
public final class C21217a extends BroadcastReceiver {

    /* renamed from: ru.mail.libverify.o0.a$a */
    public static class a {

        /* renamed from: a */
        public final Intent f63019a;

        /* renamed from: b */
        public final Context f63020b;

        /* renamed from: c */
        public final boolean f63021c;

        /* renamed from: d */
        public long f63022d;

        /* renamed from: e */
        public boolean f63023e;

        /* renamed from: f */
        public boolean f63024f;

        /* renamed from: a */
        public final a m68231a() {
            this.f63024f = false;
            return this;
        }

        /* renamed from: b */
        public final a m68232b(long j11) {
            if (j11 <= 0) {
                throw new IllegalArgumentException("timeout must be > 0");
            }
            this.f63022d = j11;
            return this;
        }

        /* renamed from: c */
        public final a m68233c(String str) {
            this.f63019a.setAction(str);
            return this;
        }

        /* renamed from: d */
        public final a m68234d(String str, String str2) {
            this.f63019a.putExtra(str, str2);
            Intent intent = this.f63019a;
            Locale locale = Locale.US;
            intent.addCategory(str + StringUtils.PROCESS_POSTFIX_DELIMITER + str2);
            return this;
        }

        /* renamed from: e */
        public final a m68235e() {
            this.f63023e = true;
            return this;
        }

        /* renamed from: f */
        public final void m68236f() {
            if (!this.f63021c) {
                Context context = this.f63020b;
                Intent intent = this.f63019a;
                AbstractC15131a.m52863l("AlarmBuilder", "build %s (extras: %s, shift: %s, repeat: %s, update: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()), Boolean.valueOf(this.f63024f), Boolean.valueOf(this.f63023e), Boolean.TRUE);
                C21217a.m68230c(context, new b(PendingIntent.getBroadcast(this.f63020b, 0, this.f63019a, new C14254a().m50329d().m50328c().m50326a()), this.f63019a.getAction()), this.f63022d, this.f63024f, this.f63023e);
                return;
            }
            Context context2 = this.f63020b;
            Intent intent2 = this.f63019a;
            AbstractC15131a.m52863l("AlarmBuilder", "build %s (extras: %s, shift: %s, repeat: %s, update: %s)", intent2, AbstractC21229m.m68273c(intent2.getExtras()), Boolean.valueOf(this.f63024f), Boolean.valueOf(this.f63023e), Boolean.TRUE);
            PendingIntent broadcast = PendingIntent.getBroadcast(this.f63020b, 0, this.f63019a, new C14254a().m50329d().m50328c().m50326a());
            String action = this.f63019a.getAction();
            AlarmManager alarmManager = (AlarmManager) context2.getSystemService("alarm");
            if (alarmManager == null) {
                return;
            }
            alarmManager.cancel(broadcast);
            AbstractC15131a.m52863l("AlarmReceiver", "canceled alarm: %s", action);
        }

        public a(Context context, boolean z11) {
            this.f63022d = 0L;
            this.f63023e = false;
            this.f63024f = true;
            this.f63019a = new Intent(context, (Class<?>) C21217a.class);
            this.f63020b = context;
            this.f63021c = z11;
        }
    }

    /* renamed from: ru.mail.libverify.o0.a$b */
    public static class b {

        /* renamed from: a */
        public final PendingIntent f63025a;

        /* renamed from: b */
        public final String f63026b;

        public b(PendingIntent pendingIntent, String str) {
            this.f63025a = pendingIntent;
            this.f63026b = str;
        }
    }

    /* renamed from: b */
    public static a m68229b(Context context, boolean z11) {
        return new a(context, z11);
    }

    /* renamed from: c */
    public static void m68230c(Context context, b bVar, long j11, boolean z11, boolean z12) {
        try {
            if (j11 <= 0) {
                throw new IllegalArgumentException("timeout must be > 0");
            }
            AbstractC15131a.m52863l("AlarmReceiver", "set up alarm %s : timeout = %d, shift = %s, repeating = %s", bVar.f63026b, Long.valueOf(j11), Boolean.valueOf(z11), Boolean.valueOf(z12));
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager == null) {
                return;
            }
            alarmManager.cancel(bVar.f63025a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z12) {
                alarmManager.setInexactRepeating(1, (!z11 || j11 >= 2147483647L) ? jCurrentTimeMillis + j11 : new Random().nextInt((int) j11) + (j11 / 2) + jCurrentTimeMillis, j11, bVar.f63025a);
            } else {
                alarmManager.set(1, jCurrentTimeMillis + j11, bVar.f63025a);
            }
        } catch (Throwable th2) {
            AbstractC21222f.m68250c("AlarmReceiver", "error in setup an alarm logic", th2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        if (AbstractC18921a.m60825h(context)) {
            AbstractC15131a.m52863l("AlarmReceiver", "handle %s (extras: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()));
            if (intent.getCategories() != null && !intent.getCategories().isEmpty()) {
                Intent intent2 = new Intent(intent);
                Iterator<String> it = intent.getCategories().iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = it.next().split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    if (strArrSplit.length == 2) {
                        intent2.putExtra(strArrSplit[0], strArrSplit[1]);
                    }
                }
                intent = intent2;
            }
            AbstractC15135e.m52864a(context, intent);
            return;
        }
        AbstractC15131a.m52853b("AlarmReceiver", "An alarm received, but no libverify installation found. Next initialize will be disabled.");
        Intent intent3 = new Intent(context, (Class<?>) C21217a.class);
        String strM68273c = AbstractC21229m.m68273c(intent3.getExtras());
        Boolean bool = Boolean.TRUE;
        AbstractC15131a.m52863l("AlarmBuilder", "build %s (extras: %s, shift: %s, repeat: %s, update: %s)", intent3, strM68273c, bool, Boolean.FALSE, bool);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent3, new C14254a().m50329d().m50328c().m50326a());
        String action = intent3.getAction();
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        alarmManager.cancel(broadcast);
        AbstractC15131a.m52863l("AlarmReceiver", "canceled alarm: %s", action);
    }
}
