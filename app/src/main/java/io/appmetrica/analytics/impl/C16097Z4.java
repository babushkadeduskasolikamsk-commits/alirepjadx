package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript;

/* renamed from: io.appmetrica.analytics.impl.Z4 */
/* loaded from: classes6.dex */
public final class C16097Z4 extends DatabaseScript {

    /* renamed from: a */
    public final int f47177a = 2000;

    /* renamed from: b */
    public final String f47178b = "number";

    /* renamed from: c */
    public final String f47179c = "global_number";

    /* renamed from: d */
    public final String f47180d = "number_of_type";

    /* renamed from: e */
    public final String f47181e = "name";

    /* renamed from: f */
    public final String f47182f = "value";

    /* renamed from: g */
    public final String f47183g = "type";

    /* renamed from: h */
    public final String f47184h = "time";

    /* renamed from: i */
    public final String f47185i = "session_id";

    /* renamed from: j */
    public final String f47186j = "error_environment";

    /* renamed from: k */
    public final String f47187k = "session_type";

    /* renamed from: l */
    public final String f47188l = "app_environment";

    /* renamed from: m */
    public final String f47189m = "app_environment_revision";

    /* renamed from: n */
    public final String f47190n = "truncated";

    /* renamed from: o */
    public final String f47191o = "custom_type";

    /* renamed from: p */
    public final String f47192p = "encrypting_mode";

    /* renamed from: q */
    public final String f47193q = "profile_id";

    /* renamed from: r */
    public final String f47194r = "first_occurrence_status";

    /* renamed from: s */
    public final String f47195s = "source";

    /* renamed from: t */
    public final String f47196t = "attribution_id_changed";

    /* renamed from: u */
    public final String f47197u = "open_id";

    /* renamed from: v */
    public final String f47198v = "extras";

    /* renamed from: w */
    public final String f47199w = "reports";

    /* renamed from: x */
    public final C16275g7 f47200x = new C16275g7(null, 1, 0 == true ? 1 : 0);

    /* renamed from: a */
    public static boolean m54506a(C16250f7 c16250f7) {
        Long l11;
        EnumC15935Sa enumC15935Sa;
        Long l12;
        Long l13;
        Long l14 = c16250f7.f47653a;
        if (l14 == null || l14.longValue() < 10000000000L || c16250f7.f47654b == null || (l11 = c16250f7.f47655c) == null || l11.longValue() < 0 || (enumC15935Sa = c16250f7.f47656d) == null || enumC15935Sa == EnumC15935Sa.EVENT_TYPE_UNDEFINED || (l12 = c16250f7.f47657e) == null || l12.longValue() < 0 || (l13 = c16250f7.f47658f) == null || l13.longValue() < 0) {
            return false;
        }
        Long l15 = c16250f7.f47659g.f47568d;
        if (l15 != null && l15.longValue() < 0) {
            return false;
        }
        Integer num = c16250f7.f47659g.f47573i;
        return num == null || num.intValue() >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    @Override // io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void runScript(@org.jetbrains.annotations.NotNull android.database.sqlite.SQLiteDatabase r11) throws android.database.SQLException {
        /*
            r10 = this;
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS events (id INTEGER PRIMARY KEY,session_id INTEGER,session_type INTEGER,number_in_session INTEGER,type INTEGER,global_number INTEGER,time INTEGER,event_description BLOB )"
            r11.execSQL(r0)
            r0 = 0
            java.lang.String r2 = r10.f47199w     // Catch: java.lang.Throwable -> L3c
            int r1 = r10.f47177a     // Catch: java.lang.Throwable -> L3c
            java.lang.String r9 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L3c
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r11
            android.database.Cursor r11 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3a
        L19:
            boolean r2 = r11.moveToNext()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L41
            io.appmetrica.analytics.impl.f7 r2 = r10.m54507a(r11)     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L19
            boolean r3 = m54506a(r2)     // Catch: java.lang.Throwable -> L37
            if (r3 == 0) goto L19
            io.appmetrica.analytics.impl.g7 r3 = r10.f47200x     // Catch: java.lang.Throwable -> L37
            android.content.ContentValues r2 = r3.fromModel(r2)     // Catch: java.lang.Throwable -> L37
            java.lang.String r3 = "events"
            r1.insertOrThrow(r3, r0, r2)     // Catch: java.lang.Throwable -> L19
            goto L19
        L37:
            r0 = r11
            goto L3e
        L3a:
            goto L3e
        L3c:
            r1 = r11
            goto L3a
        L3e:
            if (r0 == 0) goto L44
            r11 = r0
        L41:
            r11.close()
        L44:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "DROP TABLE IF EXISTS "
            r11.<init>(r0)
            java.lang.String r0 = r10.f47199w
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            r1.execSQL(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16097Z4.runScript(android.database.sqlite.SQLiteDatabase):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0115 A[PHI: r4
  0x0115: PHI (r4v8 io.appmetrica.analytics.impl.k9) = (r4v7 io.appmetrica.analytics.impl.k9), (r4v9 io.appmetrica.analytics.impl.k9), (r4v10 io.appmetrica.analytics.impl.k9) binds: [B:38:0x0120, B:32:0x0113, B:35:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C16250f7 m54507a(android.database.Cursor r32) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16097Z4.m54507a(android.database.Cursor):io.appmetrica.analytics.impl.f7");
    }
}
