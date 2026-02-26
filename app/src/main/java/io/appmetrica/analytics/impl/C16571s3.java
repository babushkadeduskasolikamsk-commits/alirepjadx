package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper;

/* renamed from: io.appmetrica.analytics.impl.s3 */
/* loaded from: classes6.dex */
public final class C16571s3 implements IBinaryDataHelper {

    /* renamed from: a */
    public final InterfaceC16749z6 f48520a;

    public C16571s3(C16763zk c16763zk) {
        this.f48520a = c16763zk;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[Catch: all -> 0x0045, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0045, blocks: (B:7:0x001b, B:9:0x0022, B:11:0x0028, B:15:0x003d), top: B:27:0x001b }] */
    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] get(java.lang.String r11) {
        /*
            r10 = this;
            r0 = 0
            io.appmetrica.analytics.impl.z6 r1 = r10.f48520a     // Catch: java.lang.Throwable -> L43
            android.database.sqlite.SQLiteDatabase r2 = r1.mo53986a()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L41
            java.lang.String r3 = "binary_data"
            java.lang.String r5 = "data_key = ?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L41
            r8 = 0
            r9 = 0
            r4 = 0
            r7 = 0
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L41
            if (r11 == 0) goto L3b
            int r1 = r11.getCount()     // Catch: java.lang.Throwable -> L45
            r3 = 1
            if (r1 != r3) goto L3b
            boolean r1 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L3b
            java.lang.String r1 = "value"
            int r1 = r11.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L45
            byte[] r0 = r11.getBlob(r1)     // Catch: java.lang.Throwable -> L45
            io.appmetrica.analytics.impl.AbstractC16391kn.m55070a(r11)
            io.appmetrica.analytics.impl.z6 r11 = r10.f48520a
            r11.mo53987a(r2)
            return r0
        L3b:
            if (r11 == 0) goto L45
            r11.getCount()     // Catch: java.lang.Throwable -> L45
            goto L45
        L41:
            r11 = r0
            goto L45
        L43:
            r11 = r0
            r2 = r11
        L45:
            io.appmetrica.analytics.impl.AbstractC16391kn.m55070a(r11)
            io.appmetrica.analytics.impl.z6 r11 = r10.f48520a
            r11.mo53987a(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16571s3.get(java.lang.String):byte[]");
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void insert(String str, byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseMo53986a;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseMo53986a = this.f48520a.mo53986a();
            if (sQLiteDatabaseMo53986a != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseMo53986a.insertWithOnConflict("binary_data", null, contentValues, 5);
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseMo53986a;
                    sQLiteDatabaseMo53986a = sQLiteDatabase;
                    this.f48520a.mo53987a(sQLiteDatabaseMo53986a);
                }
            }
        } catch (Throwable unused2) {
        }
        this.f48520a.mo53987a(sQLiteDatabaseMo53986a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.IBinaryDataHelper
    public final void remove(String str) {
        SQLiteDatabase sQLiteDatabaseMo53986a;
        try {
            sQLiteDatabaseMo53986a = this.f48520a.mo53986a();
            if (sQLiteDatabaseMo53986a != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseMo53986a.delete("binary_data", "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseMo53986a = null;
        }
        this.f48520a.mo53987a(sQLiteDatabaseMo53986a);
    }
}
