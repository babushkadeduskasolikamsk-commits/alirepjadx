package vn;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vn.d */
/* loaded from: classes.dex */
public final class C22559d implements InterfaceC22558c {

    /* renamed from: a */
    public final a f67096a;

    /* renamed from: b */
    public final long f67097b;

    /* renamed from: vn.d$a */
    public final class a extends SQLiteOpenHelper {

        /* renamed from: a */
        public final String f67098a;

        /* renamed from: b */
        public final /* synthetic */ C22559d f67099b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C22559d c22559d, Context context, String name, SQLiteDatabase.CursorFactory cursorFactory, int i11, String tableName) {
            super(context, name, cursorFactory, i11);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            this.f67099b = c22559d;
            this.f67098a = tableName;
            try {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                Intrinsics.checkNotNull(writableDatabase);
                onCreate(writableDatabase);
                writableDatabase.close();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: a */
        public final void m71920a(String key) {
            SQLiteDatabase writableDatabase;
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized ("dblock") {
                try {
                    writableDatabase = getWritableDatabase();
                    try {
                        writableDatabase.delete(this.f67098a, "key=?", new String[]{key});
                        writableDatabase.close();
                    } catch (Throwable th2) {
                        th = th2;
                        if (writableDatabase != null) {
                            writableDatabase.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    writableDatabase = null;
                }
            }
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x0052: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:83), block:B:15:0x0051 */
        /* JADX WARN: Removed duplicated region for block: B:31:0x006e A[Catch: all -> 0x004d, TRY_ENTER, TryCatch #4 {, blocks: (B:9:0x0048, B:18:0x0057, B:31:0x006e, B:32:0x0071, B:27:0x0067), top: B:38:0x0009 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:? A[Catch: all -> 0x004d, SYNTHETIC, TRY_LEAVE, TryCatch #4 {, blocks: (B:9:0x0048, B:18:0x0057, B:31:0x006e, B:32:0x0071, B:27:0x0067), top: B:38:0x0009 }] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final vn.C22557b m71921b(java.lang.String r12) {
            /*
                r11 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                java.lang.String r1 = "dblock"
                monitor-enter(r1)
                r2 = 0
                android.database.sqlite.SQLiteDatabase r3 = r11.getReadableDatabase()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                java.lang.String r0 = "getReadableDatabase(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                java.lang.String r4 = r11.f67098a     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                java.lang.String r0 = "value"
                java.lang.String r5 = "cacheTime"
                java.lang.String[] r5 = new java.lang.String[]{r0, r5}     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                java.lang.String r6 = "key=?"
                java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                r9 = 0
                r10 = 0
                r8 = 0
                android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
                boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                if (r0 == 0) goto L57
                java.lang.String r0 = "value"
                int r0 = r3.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                java.lang.String r0 = r3.getString(r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                java.lang.String r4 = "cacheTime"
                int r4 = r3.getColumnIndexOrThrow(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                long r4 = r3.getLong(r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                vn.b r6 = new vn.b     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                r6.<init>(r12, r0, r4)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
                r3.close()     // Catch: java.lang.Throwable -> L4d
                monitor-exit(r1)
                return r6
            L4d:
                r0 = move-exception
                r12 = r0
                goto L72
            L50:
                r0 = move-exception
                r12 = r0
                r2 = r3
                goto L6c
            L54:
                r0 = move-exception
                r12 = r0
                goto L62
            L57:
                r3.close()     // Catch: java.lang.Throwable -> L4d
                monitor-exit(r1)
                return r2
            L5c:
                r0 = move-exception
                r12 = r0
                goto L6c
            L5f:
                r0 = move-exception
                r12 = r0
                r3 = r2
            L62:
                r12.printStackTrace()     // Catch: java.lang.Throwable -> L50
                if (r3 == 0) goto L6a
                r3.close()     // Catch: java.lang.Throwable -> L4d
            L6a:
                monitor-exit(r1)
                return r2
            L6c:
                if (r2 == 0) goto L71
                r2.close()     // Catch: java.lang.Throwable -> L4d
            L71:
                throw r12     // Catch: java.lang.Throwable -> L4d
            L72:
                monitor-exit(r1)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: vn.C22559d.a.m71921b(java.lang.String):vn.b");
        }

        /* renamed from: c */
        public final ArrayList m71922c() {
            synchronized ("dblock") {
                ArrayList arrayList = new ArrayList();
                Cursor cursorRawQuery = null;
                try {
                    try {
                        SQLiteDatabase readableDatabase = getReadableDatabase();
                        Intrinsics.checkNotNullExpressionValue(readableDatabase, "getReadableDatabase(...)");
                        cursorRawQuery = readableDatabase.rawQuery("select key,value,cacheTime from " + this.f67098a, null);
                        if (cursorRawQuery.moveToFirst()) {
                            while (!cursorRawQuery.isAfterLast()) {
                                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow(ExperimentGroupDO.COLUMN_KEY));
                                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndexOrThrow("value"));
                                long j11 = cursorRawQuery.getLong(cursorRawQuery.getColumnIndexOrThrow("cacheTime"));
                                Intrinsics.checkNotNull(string);
                                arrayList.add(new C22557b(string, string2, j11));
                                cursorRawQuery.moveToNext();
                            }
                            cursorRawQuery.close();
                            return arrayList;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        if (cursorRawQuery != null) {
                        }
                    }
                    cursorRawQuery.close();
                    return new ArrayList();
                } catch (Throwable th2) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    throw th2;
                }
            }
        }

        /* renamed from: e */
        public final void m71923e(String key, String str) {
            SQLiteDatabase writableDatabase;
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized ("dblock") {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    writableDatabase = getWritableDatabase();
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(ExperimentGroupDO.COLUMN_KEY, key);
                    contentValues.put("value", str);
                    contentValues.put("cacheTime", Long.valueOf(System.currentTimeMillis()));
                    writableDatabase.insert(this.f67098a, null, contentValues);
                    writableDatabase.close();
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabase = writableDatabase;
                    if (sQLiteDatabase != null) {
                        sQLiteDatabase.close();
                    }
                    throw th;
                }
            }
        }

        /* renamed from: g */
        public final void m71924g(String key, String str) {
            SQLiteDatabase writableDatabase;
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized ("dblock") {
                try {
                    writableDatabase = getWritableDatabase();
                } catch (Throwable th2) {
                    th = th2;
                    writableDatabase = null;
                }
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("value", str);
                    contentValues.put("cacheTime", Long.valueOf(System.currentTimeMillis()));
                    writableDatabase.update(this.f67098a, contentValues, "key=?", new String[]{key});
                    writableDatabase.close();
                } catch (Throwable th3) {
                    th = th3;
                    if (writableDatabase != null) {
                        writableDatabase.close();
                    }
                    throw th;
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db2) throws SQLException {
            Intrinsics.checkNotNullParameter(db2, "db");
            db2.execSQL("create table if not exists " + this.f67098a + "(key varchar(128) primary key,value varchar(4096),cacheTime long)");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db2, int i11, int i12) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }
    }

    public C22559d(Context context, String dbName, String tbName, int i11, long j11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        Intrinsics.checkNotNullParameter(tbName, "tbName");
        this.f67096a = new a(this, context, dbName, null, i11, tbName);
        this.f67097b = j11 <= 0 ? 31536000000L : j11;
    }

    @Override // vn.InterfaceC22558c
    /* renamed from: a */
    public String mo71918a(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        C22557b c22557bM71921b = this.f67096a.m71921b(key);
        if (c22557bM71921b == null) {
            this.f67096a.m71923e(key, str);
            return null;
        }
        String strM71917i = c22557bM71921b.m71917i();
        this.f67096a.m71924g(key, str);
        return strM71917i;
    }

    @Override // vn.InterfaceC22558c
    /* renamed from: b */
    public ArrayList mo71919b() {
        return this.f67096a.m71922c();
    }

    @Override // vn.InterfaceC22558c
    public void close() {
        this.f67096a.close();
    }

    @Override // vn.InterfaceC22558c
    public String remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        C22557b c22557bM71921b = this.f67096a.m71921b(key);
        if (c22557bM71921b == null) {
            return null;
        }
        String strM71917i = c22557bM71921b.m71917i();
        this.f67096a.m71920a(key);
        return strM71917i;
    }
}
