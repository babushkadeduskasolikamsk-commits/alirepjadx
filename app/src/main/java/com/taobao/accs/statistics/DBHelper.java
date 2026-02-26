package com.taobao.accs.statistics;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.accs.common.Constants;
import com.taobao.accs.p119ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UtilityImpl;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class DBHelper extends SQLiteOpenHelper {
    private static final int MAX_DB_COUNT = 4000;
    private static final int MAX_SQL_NUM = 5;
    private static final String TAG = "DBHelper";
    private static final Lock lock = new ReentrantLock();
    private static volatile DBHelper sInstance;
    LinkedList<SQLObject> cachedSql;
    public int curLogsCount;
    private Context mContext;

    /* loaded from: classes5.dex */
    public class SQLObject {
        Object[] args;
        String sql;

        private SQLObject(String str, Object[] objArr) {
            this.sql = str;
            this.args = objArr;
        }
    }

    private DBHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i11) {
        super(context, str, cursorFactory, i11);
        this.curLogsCount = 0;
        this.cachedSql = new LinkedList<>();
        this.mContext = context;
    }

    private synchronized boolean checkTrafficsExist(String str, String str2, String str3, boolean z11, long j11, String str4) {
        SQLiteDatabase writableDatabase;
        Cursor cursorQuery = null;
        try {
            try {
                writableDatabase = getWritableDatabase();
            } catch (Exception e11) {
                ALog.m46599w(TAG, e11.toString(), new Object[0]);
                if (cursorQuery != null) {
                }
            }
            if (writableDatabase == null) {
                return false;
            }
            cursorQuery = writableDatabase.query("traffic", new String[]{"_id", "date", Constants.KEY_HOST, "serviceid", "bid", "isbackground", "size"}, "date=? AND host=? AND bid=? AND isbackground=?", new String[]{str4, str, str3, String.valueOf(z11)}, null, null, null, String.valueOf(100));
            if (cursorQuery != null) {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.close();
                    return true;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return false;
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        com.taobao.accs.utl.ALog.m46593d(com.taobao.accs.statistics.DBHelper.TAG, "db is full!", new java.lang.Object[0]);
        onUpgrade(r5, 0, 1);
        r4.curLogsCount = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void execSQL(java.lang.String r5, java.lang.Object[] r6, boolean r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            java.util.LinkedList<com.taobao.accs.statistics.DBHelper$SQLObject> r1 = r4.cachedSql     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            com.taobao.accs.statistics.DBHelper$SQLObject r2 = new com.taobao.accs.statistics.DBHelper$SQLObject     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            r3 = 0
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            r1.add(r2)     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            java.util.LinkedList<com.taobao.accs.statistics.DBHelper$SQLObject> r5 = r4.cachedSql     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            int r5 = r5.size()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            r6 = 5
            if (r5 > r6) goto L18
            if (r7 == 0) goto L7a
        L18:
            android.database.sqlite.SQLiteDatabase r5 = r4.getWritableDatabase()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            if (r5 != 0) goto L20
            monitor-exit(r4)
            return
        L20:
            java.util.LinkedList<com.taobao.accs.statistics.DBHelper$SQLObject> r6 = r4.cachedSql     // Catch: java.lang.Throwable -> L3a
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L3a
            if (r6 <= 0) goto L63
            java.util.LinkedList<com.taobao.accs.statistics.DBHelper$SQLObject> r6 = r4.cachedSql     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r6 = r6.removeFirst()     // Catch: java.lang.Throwable -> L3a
            com.taobao.accs.statistics.DBHelper$SQLObject r6 = (com.taobao.accs.statistics.DBHelper.SQLObject) r6     // Catch: java.lang.Throwable -> L3a
            java.lang.Object[] r7 = r6.args     // Catch: java.lang.Throwable -> L3a
            if (r7 == 0) goto L3c
            java.lang.String r1 = r6.sql     // Catch: java.lang.Throwable -> L3a
            r5.execSQL(r1, r7)     // Catch: java.lang.Throwable -> L3a
            goto L41
        L3a:
            r6 = move-exception
            goto L6b
        L3c:
            java.lang.String r7 = r6.sql     // Catch: java.lang.Throwable -> L3a
            r5.execSQL(r7)     // Catch: java.lang.Throwable -> L3a
        L41:
            java.lang.String r6 = r6.sql     // Catch: java.lang.Throwable -> L3a
            java.lang.String r7 = "INSERT"
            boolean r6 = r6.contains(r7)     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L20
            int r6 = r4.curLogsCount     // Catch: java.lang.Throwable -> L3a
            r7 = 1
            int r6 = r6 + r7
            r4.curLogsCount = r6     // Catch: java.lang.Throwable -> L3a
            r1 = 4000(0xfa0, float:5.605E-42)
            if (r6 <= r1) goto L20
            java.lang.String r6 = "DBHelper"
            java.lang.String r1 = "db is full!"
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L3a
            com.taobao.accs.utl.ALog.m46593d(r6, r1, r2)     // Catch: java.lang.Throwable -> L3a
            r4.onUpgrade(r5, r0, r7)     // Catch: java.lang.Throwable -> L3a
            r4.curLogsCount = r0     // Catch: java.lang.Throwable -> L3a
        L63:
            r5.close()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            goto L7a
        L67:
            r5 = move-exception
            goto L7c
        L69:
            r5 = move-exception
            goto L6f
        L6b:
            r5.close()     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
            throw r6     // Catch: java.lang.Throwable -> L67 java.lang.Exception -> L69
        L6f:
            java.lang.String r6 = "DBHelper"
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L67
            java.lang.Object[] r7 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L67
            com.taobao.accs.utl.ALog.m46593d(r6, r5, r7)     // Catch: java.lang.Throwable -> L67
        L7a:
            monitor-exit(r4)
            return
        L7c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L67
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.statistics.DBHelper.execSQL(java.lang.String, java.lang.Object[], boolean):void");
    }

    public static DBHelper getInstance(Context context) {
        if (sInstance == null) {
            synchronized (DBHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new DBHelper(context, Constants.DB_NAME, null, 3);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void clearTraffics() {
        execSQL("DELETE FROM traffic", null, true);
    }

    public List<TrafficsMonitor.TrafficInfo> getTraffics(boolean z11) {
        SQLiteDatabase writableDatabase;
        synchronized (this) {
            ArrayList arrayList = new ArrayList();
            Cursor cursor = null;
            try {
                try {
                    writableDatabase = getWritableDatabase();
                } catch (Exception e11) {
                    e = e11;
                }
                if (writableDatabase != null) {
                    Cursor cursorQuery = z11 ? writableDatabase.query("traffic", new String[]{"_id", "date", Constants.KEY_HOST, "serviceid", "bid", "isbackground", "size"}, "date=?", new String[]{UtilityImpl.formatDay(System.currentTimeMillis())}, null, null, null, String.valueOf(100)) : writableDatabase.query("traffic", new String[]{"_id", "date", Constants.KEY_HOST, "serviceid", "bid", "isbackground", "size"}, null, null, null, null, null, String.valueOf(100));
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    String string = cursorQuery.getString(1);
                                    String string2 = cursorQuery.getString(2);
                                    String string3 = cursorQuery.getString(3);
                                    String string4 = cursorQuery.getString(4);
                                    boolean zBooleanValue = Boolean.valueOf(cursorQuery.getString(5)).booleanValue();
                                    long j11 = cursorQuery.getLong(6);
                                    if (string4 != null && j11 > 0) {
                                        arrayList.add(new TrafficsMonitor.TrafficInfo(string, string4, string3, zBooleanValue, string2, j11));
                                    }
                                } while (cursorQuery.moveToNext());
                            }
                            cursorQuery.close();
                        } catch (Exception e12) {
                            e = e12;
                            cursor = cursorQuery;
                            ALog.m46599w(TAG, e.toString(), new Object[0]);
                            if (cursor != null) {
                                cursor.close();
                            }
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                            Throwable th3 = th;
                            if (cursor == null) {
                                throw th3;
                            }
                            cursor.close();
                            throw th3;
                        }
                        return arrayList;
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
                return null;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), 102400)) {
            return super.getWritableDatabase();
        }
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            Lock lock2 = lock;
            if (lock2.tryLock()) {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS traffic(_id INTEGER PRIMARY KEY AUTOINCREMENT, date TEXT, host TEXT,serviceid TEXT, bid TEXT, isbackground TEXT, size TEXT)");
            }
            lock2.unlock();
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public void onTraffics(String str, String str2, String str3, boolean z11, long j11, String str4) {
        if (checkTrafficsExist(str, str2, str3, z11, j11, str4)) {
            execSQL("UPDATE traffic SET size=? WHERE date=? AND host=? AND bid=? AND isbackground=?", new Object[]{Long.valueOf(j11), str4, str, str3, String.valueOf(z11)}, true);
        } else {
            execSQL("INSERT INTO traffic VALUES(null,?,?,?,?,?,?)", new Object[]{str4, str, str2, str3, String.valueOf(z11), Long.valueOf(j11)}, true);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) throws SQLException {
        if (i11 < i12) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS service");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS network");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ping");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS msg");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ack");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS election");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindApp");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS bindUser");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS traffic");
            onCreate(sQLiteDatabase);
        }
    }
}
