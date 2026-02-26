package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcel;
import org.android.agoo.common.Config;

/* renamed from: com.google.android.gms.measurement.internal.l5 */
/* loaded from: classes5.dex */
public final class C10543l5 extends AbstractC10367a5 {

    /* renamed from: e */
    public static final String[] f31898e = {Config.PROPERTY_APP_VERSION, "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* renamed from: c */
    public final C10511j5 f31899c;

    /* renamed from: d */
    public boolean f31900d;

    public C10543l5(C10433e7 c10433e7) {
        super(c10433e7);
        Context contextMo36890d = this.f31753a.mo36890d();
        this.f31753a.m36904w();
        this.f31899c = new C10511j5(this, contextMo36890d, "google_app_measurement_local.db");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return false;
    }

    /* renamed from: o */
    public final void m37176o() {
        int iDelete;
        mo36698h();
        try {
            SQLiteDatabase sQLiteDatabaseM37184w = m37184w();
            if (sQLiteDatabaseM37184w == null || (iDelete = sQLiteDatabaseM37184w.delete("messages", null, null)) <= 0) {
                return;
            }
            this.f31753a.mo36887a().m37588w().m37557b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Error resetting local analytics data. error", e11);
        }
    }

    /* renamed from: p */
    public final boolean m37177p(zzbg zzbgVar) {
        Parcel parcelObtain = Parcel.obtain();
        C10410d0.m36852a(zzbgVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m37186z(0, bArrMarshall);
        }
        this.f31753a.mo36887a().m37581p().m37556a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* renamed from: q */
    public final boolean m37178q(zzpk zzpkVar) {
        Parcel parcelObtain = Parcel.obtain();
        C10568me.m37259a(zzpkVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m37186z(1, bArrMarshall);
        }
        this.f31753a.mo36887a().m37581p().m37556a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* renamed from: r */
    public final boolean m37179r(zzah zzahVar) {
        C10433e7 c10433e7 = this.f31753a;
        byte[] bArrM37421T = c10433e7.m36874C().m37421T(zzahVar);
        if (bArrM37421T.length <= 131072) {
            return m37186z(2, bArrM37421T);
        }
        c10433e7.mo36887a().m37581p().m37556a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* renamed from: s */
    public final boolean m37180s(zzbe zzbeVar) {
        C10433e7 c10433e7 = this.f31753a;
        byte[] bArrM37421T = c10433e7.m36874C().m37421T(zzbeVar);
        if (bArrM37421T == null) {
            c10433e7.mo36887a().m37581p().m37556a("Null default event parameters; not writing to database");
            return false;
        }
        if (bArrM37421T.length <= 131072) {
            return m37186z(4, bArrM37421T);
        }
        c10433e7.mo36887a().m37581p().m37556a("Default event parameters too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0215 A[Catch: SQLiteDatabaseLockedException -> 0x011e, SQLiteException -> 0x01f2, SQLiteFullException -> 0x01f5, all -> 0x034a, TryCatch #27 {all -> 0x034a, blocks: (B:38:0x00de, B:40:0x00e4, B:42:0x00fc, B:54:0x0131, B:59:0x0149, B:61:0x014e, B:174:0x030f, B:176:0x0315, B:177:0x0318, B:184:0x033a, B:194:0x0356, B:76:0x0183, B:77:0x0186, B:75:0x017f, B:85:0x0199, B:87:0x01ad, B:94:0x01c8, B:95:0x01d1, B:96:0x01d4, B:92:0x01c2, B:99:0x01d8, B:103:0x01ee, B:117:0x0215, B:118:0x021f, B:119:0x0222, B:115:0x020f, B:122:0x0228, B:126:0x023c, B:140:0x0261, B:142:0x026b, B:143:0x026e, B:138:0x025b, B:146:0x0273, B:147:0x0283, B:149:0x02a5, B:151:0x02c2, B:152:0x02d1), top: B:228:0x030f }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0261 A[Catch: SQLiteException -> 0x0240, SQLiteFullException -> 0x0243, SQLiteDatabaseLockedException -> 0x0339, all -> 0x034a, TryCatch #27 {all -> 0x034a, blocks: (B:38:0x00de, B:40:0x00e4, B:42:0x00fc, B:54:0x0131, B:59:0x0149, B:61:0x014e, B:174:0x030f, B:176:0x0315, B:177:0x0318, B:184:0x033a, B:194:0x0356, B:76:0x0183, B:77:0x0186, B:75:0x017f, B:85:0x0199, B:87:0x01ad, B:94:0x01c8, B:95:0x01d1, B:96:0x01d4, B:92:0x01c2, B:99:0x01d8, B:103:0x01ee, B:117:0x0215, B:118:0x021f, B:119:0x0222, B:115:0x020f, B:122:0x0228, B:126:0x023c, B:140:0x0261, B:142:0x026b, B:143:0x026e, B:138:0x025b, B:146:0x0273, B:147:0x0283, B:149:0x02a5, B:151:0x02c2, B:152:0x02d1), top: B:228:0x030f }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0346 A[PHI: r11 r13 r17 r19 r21
  0x0346: PHI (r11v3 int) = (r11v1 int), (r11v1 int), (r11v4 int) binds: [B:180:0x032d, B:197:0x036b, B:188:0x0344] A[DONT_GENERATE, DONT_INLINE]
  0x0346: PHI (r13v9 android.database.sqlite.SQLiteDatabase) = 
  (r13v5 android.database.sqlite.SQLiteDatabase)
  (r13v7 android.database.sqlite.SQLiteDatabase)
  (r13v10 android.database.sqlite.SQLiteDatabase)
 binds: [B:180:0x032d, B:197:0x036b, B:188:0x0344] A[DONT_GENERATE, DONT_INLINE]
  0x0346: PHI (r17v8 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String), (r17v9 java.lang.String) binds: [B:180:0x032d, B:197:0x036b, B:188:0x0344] A[DONT_GENERATE, DONT_INLINE]
  0x0346: PHI (r19v8 java.lang.String) = (r19v3 java.lang.String), (r19v5 java.lang.String), (r19v9 java.lang.String) binds: [B:180:0x032d, B:197:0x036b, B:188:0x0344] A[DONT_GENERATE, DONT_INLINE]
  0x0346: PHI (r21v8 java.lang.String) = (r21v3 java.lang.String), (r21v5 java.lang.String), (r21v9 java.lang.String) binds: [B:180:0x032d, B:197:0x036b, B:188:0x0344] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x030f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x036e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x036e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x036e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37181t(int r30) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10543l5.m37181t(int):java.util.List");
    }

    /* renamed from: u */
    public final boolean m37182u() {
        return m37186z(3, new byte[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068 A[PHI: r4
  0x0068: PHI (r4v4 int) = (r4v2 int), (r4v1 int), (r4v1 int) binds: [B:28:0x0066, B:25:0x005f, B:32:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m37183v() {
        /*
            r10 = this;
            java.lang.String r0 = "Error deleting app launch break from local database"
            r10.mo36698h()
            boolean r1 = r10.f31900d
            r2 = 0
            if (r1 == 0) goto Lc
            goto L97
        Lc:
            boolean r1 = r10.m37185x()
            if (r1 == 0) goto L97
            r1 = 5
            r3 = 0
            r4 = 5
        L15:
            if (r3 >= r1) goto L88
            r5 = 0
            r6 = 1
            android.database.sqlite.SQLiteDatabase r5 = r10.m37184w()     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            if (r5 != 0) goto L23
            r10.f31900d = r6     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            goto L97
        L23:
            r5.beginTransaction()     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            java.lang.String r7 = "messages"
            java.lang.String r8 = "type == ?"
            r9 = 3
            java.lang.String r9 = java.lang.Integer.toString(r9)     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            java.lang.String[] r9 = new java.lang.String[]{r9}     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            r5.delete(r7, r8, r9)     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            r5.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            r5.endTransaction()     // Catch: java.lang.Throwable -> L40 android.database.sqlite.SQLiteException -> L42 android.database.sqlite.SQLiteDatabaseLockedException -> L60 android.database.sqlite.SQLiteFullException -> L6c
            r5.close()
            return r6
        L40:
            r0 = move-exception
            goto L82
        L42:
            r7 = move-exception
            if (r5 == 0) goto L4e
            boolean r8 = r5.inTransaction()     // Catch: java.lang.Throwable -> L40
            if (r8 == 0) goto L4e
            r5.endTransaction()     // Catch: java.lang.Throwable -> L40
        L4e:
            com.google.android.gms.measurement.internal.e7 r8 = r10.f31753a     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.measurement.internal.u5 r8 = r8.mo36887a()     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.measurement.internal.s5 r8 = r8.m37580o()     // Catch: java.lang.Throwable -> L40
            r8.m37557b(r0, r7)     // Catch: java.lang.Throwable -> L40
            r10.f31900d = r6     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L7f
            goto L68
        L60:
            long r6 = (long) r4     // Catch: java.lang.Throwable -> L40
            android.os.SystemClock.sleep(r6)     // Catch: java.lang.Throwable -> L40
            int r4 = r4 + 20
            if (r5 == 0) goto L7f
        L68:
            r5.close()
            goto L7f
        L6c:
            r7 = move-exception
            com.google.android.gms.measurement.internal.e7 r8 = r10.f31753a     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.measurement.internal.u5 r8 = r8.mo36887a()     // Catch: java.lang.Throwable -> L40
            com.google.android.gms.measurement.internal.s5 r8 = r8.m37580o()     // Catch: java.lang.Throwable -> L40
            r8.m37557b(r0, r7)     // Catch: java.lang.Throwable -> L40
            r10.f31900d = r6     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L7f
            goto L68
        L7f:
            int r3 = r3 + 1
            goto L15
        L82:
            if (r5 == 0) goto L87
            r5.close()
        L87:
            throw r0
        L88:
            com.google.android.gms.measurement.internal.e7 r0 = r10.f31753a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37583r()
            java.lang.String r1 = "Error deleting app launch break from local database in reasonable time"
            r0.m37556a(r1)
        L97:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10543l5.m37183v():boolean");
    }

    /* renamed from: w */
    public final SQLiteDatabase m37184w() {
        if (this.f31900d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f31899c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f31900d = true;
        return null;
    }

    /* renamed from: x */
    public final boolean m37185x() {
        C10433e7 c10433e7 = this.f31753a;
        Context contextMo36890d = c10433e7.mo36890d();
        c10433e7.m36904w();
        return contextMo36890d.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3 A[Catch: SQLiteException -> 0x0098, SQLiteDatabaseLockedException -> 0x009f, SQLiteFullException -> 0x00a3, all -> 0x0168, TRY_ENTER, TryCatch #3 {all -> 0x0168, blocks: (B:30:0x008d, B:32:0x0093, B:41:0x00b3, B:43:0x00d7, B:45:0x00e1, B:47:0x00e9, B:57:0x0108, B:71:0x0130, B:73:0x0136, B:74:0x0139, B:91:0x016f, B:81:0x0158), top: B:105:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0164 A[PHI: r8 r10
  0x0164: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:77:0x0150, B:94:0x0186, B:85:0x0162] A[DONT_GENERATE, DONT_INLINE]
  0x0164: PHI (r10v8 android.database.sqlite.SQLiteDatabase) = 
  (r10v6 android.database.sqlite.SQLiteDatabase)
  (r10v7 android.database.sqlite.SQLiteDatabase)
  (r10v9 android.database.sqlite.SQLiteDatabase)
 binds: [B:77:0x0150, B:94:0x0186, B:85:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0191  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m37186z(int r19, byte[] r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10543l5.m37186z(int, byte[]):boolean");
    }
}
