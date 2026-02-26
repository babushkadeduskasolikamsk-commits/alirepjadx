package io.appmetrica.analytics.impl;

import android.database.Cursor;
import io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript;

/* renamed from: io.appmetrica.analytics.impl.a5 */
/* loaded from: classes6.dex */
public final class C16122a5 extends DatabaseScript {

    /* renamed from: a */
    public final String f47274a = "sessions";

    /* renamed from: b */
    public final int f47275b = 200;

    /* renamed from: c */
    public final String f47276c = "id";

    /* renamed from: d */
    public final String f47277d = "start_time";

    /* renamed from: e */
    public final String f47278e = "report_request_parameters";

    /* renamed from: f */
    public final String f47279f = "server_time_offset";

    /* renamed from: g */
    public final String f47280g = "type";

    /* renamed from: h */
    public final String f47281h = "obtained_before_first_sync";

    /* renamed from: i */
    public final C16625u7 f47282i = new C16625u7(null, 1, 0 == true ? 1 : 0);

    /* renamed from: a */
    public final C16600t7 m54547a(Cursor cursor) {
        try {
            Long lValueOf = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f47276c)));
            int i11 = cursor.getInt(cursor.getColumnIndexOrThrow(this.f47280g));
            EnumC16163bk enumC16163bk = EnumC16163bk.FOREGROUND;
            boolean z11 = true;
            if (i11 != 0) {
                enumC16163bk = EnumC16163bk.BACKGROUND;
                if (i11 != 1) {
                    enumC16163bk = null;
                }
            }
            String string = cursor.getString(cursor.getColumnIndexOrThrow(this.f47278e));
            Long lValueOf2 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f47277d)));
            Long lValueOf3 = Long.valueOf(cursor.getLong(cursor.getColumnIndexOrThrow(this.f47279f)));
            if (cursor.getInt(cursor.getColumnIndexOrThrow(this.f47281h)) != 1) {
                z11 = false;
            }
            return new C16600t7(lValueOf, enumC16163bk, string, new C16575s7(lValueOf2, lValueOf3, Boolean.valueOf(z11)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0063 A[PHI: r2 r12
  0x0063: PHI (r2v4 android.database.sqlite.SQLiteDatabase) = (r2v2 android.database.sqlite.SQLiteDatabase), (r2v6 android.database.sqlite.SQLiteDatabase) binds: [B:31:0x0061, B:50:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x0063: PHI (r12v7 android.database.Cursor) = (r12v2 android.database.Cursor), (r12v8 android.database.Cursor) binds: [B:31:0x0061, B:50:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    @Override // io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void runScript(@org.jetbrains.annotations.NotNull android.database.sqlite.SQLiteDatabase r12) throws android.database.SQLException {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            java.lang.String r3 = r11.f47274a     // Catch: java.lang.Throwable -> L5e
            int r2 = r11.f47275b     // Catch: java.lang.Throwable -> L5e
            java.lang.String r10 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L5e
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r12
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5c
        L19:
            boolean r3 = r12.moveToNext()     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L63
            io.appmetrica.analytics.impl.t7 r3 = r11.m54547a(r12)     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L19
            java.lang.Long r4 = r3.f48611a     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5a
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L19
            io.appmetrica.analytics.impl.bk r4 = r3.f48612b     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L19
            java.lang.String r4 = r3.f48613c     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L19
            int r4 = r4.length()     // Catch: java.lang.Throwable -> L5a
            if (r4 != 0) goto L42
            goto L19
        L42:
            io.appmetrica.analytics.impl.s7 r4 = r3.f48614d     // Catch: java.lang.Throwable -> L5a
            java.lang.Long r4 = r4.f48526a     // Catch: java.lang.Throwable -> L5a
            if (r4 == 0) goto L19
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L5a
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 <= 0) goto L19
            io.appmetrica.analytics.impl.u7 r4 = r11.f47282i     // Catch: java.lang.Throwable -> L5a
            android.content.ContentValues r3 = r4.fromModel(r3)     // Catch: java.lang.Throwable -> L5a
            r0.add(r3)     // Catch: java.lang.Throwable -> L5a
            goto L19
        L5a:
            goto L61
        L5c:
            goto L60
        L5e:
            r2 = r12
            goto L5c
        L60:
            r12 = r1
        L61:
            if (r12 == 0) goto L66
        L63:
            r12.close()
        L66:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r3 = "DROP TABLE IF EXISTS "
            r12.<init>(r3)
            java.lang.String r3 = r11.f47274a
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            r2.execSQL(r12)
            java.lang.String r12 = "CREATE TABLE IF NOT EXISTS sessions (id INTEGER,type INTEGER,report_request_parameters TEXT,session_description BLOB )"
            r2.execSQL(r12)
            java.util.Iterator r12 = r0.iterator()
        L82:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r12.next()
            android.content.ContentValues r0 = (android.content.ContentValues) r0
            java.lang.String r3 = "sessions"
            r2.insertOrThrow(r3, r1, r0)     // Catch: java.lang.Throwable -> L94
            goto L82
        L94:
            goto L82
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16122a5.runScript(android.database.sqlite.SQLiteDatabase):void");
    }
}
