package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;

/* renamed from: com.my.tracker.obfuscated.c0 */
/* loaded from: classes.dex */
final class C12646c0 {

    /* renamed from: v */
    static long f37915v = -1;

    /* renamed from: b */
    private final SQLiteDatabase f37917b;

    /* renamed from: d */
    private final SQLiteStatement f37919d;

    /* renamed from: e */
    private final SQLiteStatement f37920e;

    /* renamed from: f */
    private final SQLiteStatement f37921f;

    /* renamed from: g */
    private final SQLiteStatement f37922g;

    /* renamed from: h */
    private final SQLiteStatement f37923h;

    /* renamed from: i */
    private final SQLiteStatement f37924i;

    /* renamed from: j */
    private final SQLiteStatement f37925j;

    /* renamed from: k */
    private final SQLiteStatement f37926k;

    /* renamed from: l */
    private final SQLiteStatement f37927l;

    /* renamed from: m */
    private final SQLiteStatement f37928m;

    /* renamed from: n */
    private final SQLiteStatement f37929n;

    /* renamed from: o */
    private final SQLiteStatement f37930o;

    /* renamed from: p */
    private final SQLiteStatement f37931p;

    /* renamed from: q */
    private final SQLiteStatement f37932q;

    /* renamed from: r */
    private final SQLiteStatement f37933r;

    /* renamed from: s */
    private final SQLiteStatement f37934s;

    /* renamed from: t */
    private final SQLiteStatement f37935t;

    /* renamed from: u */
    private final SQLiteStatement f37936u;

    /* renamed from: a */
    private final String[] f37916a = new String[1];

    /* renamed from: c */
    private final g f37918c = new g();

    /* renamed from: com.my.tracker.obfuscated.c0$a */
    /* loaded from: classes5.dex */
    public static abstract class a implements Closeable {

        /* renamed from: a */
        final Cursor f37937a;

        public a(Cursor cursor) {
            this.f37937a = cursor;
        }

        /* renamed from: a */
        public final boolean m45977a() {
            return this.f37937a.moveToNext();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            try {
                this.f37937a.close();
            } catch (Throwable th2) {
                C12728v0.m46444b("AbstractReader error: error while closing cursor", th2);
            }
        }

        public void finalize() throws Throwable {
            super.finalize();
            close();
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$b */
    /* loaded from: classes5.dex */
    public static final class b extends a {
        public b(Cursor cursor) {
            super(cursor);
        }

        /* renamed from: b */
        public byte[] m45978b() {
            return this.f37937a.getBlob(3);
        }

        /* renamed from: c */
        public long m45979c() {
            return this.f37937a.getLong(0);
        }

        /* renamed from: d */
        public long m45980d() {
            return this.f37937a.getLong(4);
        }

        /* renamed from: e */
        public long m45981e() {
            return this.f37937a.getLong(1);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$c */
    /* loaded from: classes5.dex */
    public static final class c extends a {
        public c(Cursor cursor) {
            super(cursor);
        }

        /* renamed from: b */
        public long m45982b() {
            return this.f37937a.getLong(1);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$d */
    /* loaded from: classes5.dex */
    public static final class d extends a {
        public d(Cursor cursor) {
            super(cursor);
        }

        /* renamed from: b */
        public String m45983b() {
            return this.f37937a.getString(1);
        }

        /* renamed from: c */
        public long m45984c() {
            return this.f37937a.getLong(0);
        }

        /* renamed from: d */
        public String m45985d() {
            return this.f37937a.getString(2);
        }

        /* renamed from: e */
        public long m45986e() {
            return this.f37937a.getLong(3);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$e */
    /* loaded from: classes5.dex */
    public static final class e extends a {
        public e(Cursor cursor) {
            super(cursor);
        }

        /* renamed from: b */
        public long m45987b() {
            return this.f37937a.getLong(0);
        }

        /* renamed from: c */
        public String m45988c() {
            return this.f37937a.getString(1);
        }

        /* renamed from: d */
        public long m45989d() {
            return this.f37937a.isNull(2) ? C12646c0.f37915v : this.f37937a.getLong(2);
        }

        /* renamed from: e */
        public long m45990e() {
            return this.f37937a.getLong(3);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$f */
    /* loaded from: classes5.dex */
    public static final class f extends a {
        public f(Cursor cursor) {
            super(cursor);
        }

        /* renamed from: b */
        public long m45991b() {
            return this.f37937a.getLong(2);
        }

        /* renamed from: c */
        public long m45992c() {
            return this.f37937a.getLong(1);
        }

        /* renamed from: d */
        public boolean m45993d() {
            return this.f37937a.isNull(2);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.c0$g */
    public static final class g implements SQLiteDatabase.CursorFactory {

        /* renamed from: a */
        long f37938a;

        /* renamed from: b */
        byte[] f37939b;

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            sQLiteQuery.bindLong(1, this.f37938a);
            sQLiteQuery.bindBlob(2, this.f37939b);
            return new SQLiteCursor(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    private C12646c0(SQLiteDatabase sQLiteDatabase) {
        this.f37917b = sQLiteDatabase;
        this.f37919d = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_events(type, major, body) VALUES (?, ?, ?)");
        this.f37920e = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_events_timestamps(eid, ts) VALUES (?, ?)");
        this.f37921f = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_sessions(name, ts_start) VALUES (?, ?)");
        this.f37922g = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_sessions_timestamps(sid, ts_start, ts_end) VALUES (?, ?, ?)");
        this.f37923h = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_params(key, value) VALUES (?, ?)");
        this.f37924i = sQLiteDatabase.compileStatement("INSERT OR IGNORE INTO table_raw_purchases(data, signature, ts) VALUES (?, ?, ?)");
        this.f37925j = sQLiteDatabase.compileStatement("UPDATE table_events SET ts_skipped=?  WHERE id=?");
        this.f37926k = sQLiteDatabase.compileStatement("UPDATE table_sessions SET ts_start=?, ts_skipped=?  WHERE id=?");
        this.f37927l = sQLiteDatabase.compileStatement("UPDATE table_params SET value=?  WHERE key=?");
        this.f37928m = sQLiteDatabase.compileStatement("UPDATE table_sessions SET ts_skipped=0");
        this.f37929n = sQLiteDatabase.compileStatement("DELETE FROM table_events");
        this.f37933r = sQLiteDatabase.compileStatement("DELETE FROM table_events_timestamps WHERE rowid IN (SELECT rowid FROM table_events_timestamps WHERE eid=?  ORDER BY ts LIMIT ?)");
        this.f37930o = sQLiteDatabase.compileStatement("DELETE FROM table_events_timestamps");
        this.f37931p = sQLiteDatabase.compileStatement("DELETE FROM table_sessions WHERE ts_start IS NULL");
        this.f37934s = sQLiteDatabase.compileStatement("DELETE FROM table_sessions_timestamps WHERE rowid IN (SELECT rowid FROM table_sessions_timestamps WHERE sid=?  ORDER BY ts_start LIMIT ?)");
        this.f37932q = sQLiteDatabase.compileStatement("DELETE FROM table_sessions_timestamps");
        this.f37935t = sQLiteDatabase.compileStatement("DELETE FROM table_params WHERE key=?");
        this.f37936u = sQLiteDatabase.compileStatement("DELETE FROM table_raw_purchases WHERE id=?");
    }

    /* renamed from: a */
    public long m45948a(int i11, byte[] bArr, boolean z11) {
        this.f37919d.bindLong(1, i11);
        this.f37919d.bindLong(2, z11 ? 1L : 0L);
        this.f37919d.bindBlob(3, bArr);
        return this.f37919d.executeInsert();
    }

    /* renamed from: b */
    public long m45959b(long j11) {
        this.f37916a[0] = String.valueOf(j11);
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT COUNT(*) FROM table_events_timestamps WHERE eid=?", this.f37916a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j12 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j12;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public c m45964c(long j11) {
        this.f37916a[0] = String.valueOf(j11);
        return new c(this.f37917b.rawQuery("SELECT eid, ts FROM table_events_timestamps WHERE eid=?", this.f37916a));
    }

    /* renamed from: d */
    public long m45967d(long j11) {
        this.f37916a[0] = String.valueOf(j11);
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT COUNT(*)  FROM table_events WHERE type=?", this.f37916a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j12 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j12;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: e */
    public long m45970e(long j11) {
        this.f37916a[0] = String.valueOf(j11);
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT COUNT(*) FROM table_sessions_timestamps WHERE sid=?", this.f37916a);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j12 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j12;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: f */
    public b m45972f() {
        return new b(this.f37917b.rawQuery("SELECT id, type, major, body, ts_skipped FROM table_events", null));
    }

    /* renamed from: g */
    public long m45974g() {
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT COUNT(*)  FROM table_events WHERE major=1", null);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j11 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j11;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: h */
    public long m45975h() {
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT COUNT(*) FROM table_raw_purchases", null);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return 0L;
            }
            long j11 = cursorRawQuery.getLong(0);
            cursorRawQuery.close();
            return j11;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: i */
    public d m45976i() {
        return new d(this.f37917b.rawQuery("SELECT id, data, signature, ts FROM table_raw_purchases", null));
    }

    /* renamed from: a */
    public long m45949a(long j11, long j12) {
        this.f37933r.bindLong(1, j11);
        this.f37933r.bindLong(2, j12);
        return this.f37933r.executeUpdateDelete();
    }

    /* renamed from: b */
    public long m45960b(long j11, long j12) {
        this.f37934s.bindLong(1, j11);
        this.f37934s.bindLong(2, j12);
        return this.f37934s.executeUpdateDelete();
    }

    /* renamed from: c */
    public void m45965c() {
        this.f37930o.execute();
    }

    /* renamed from: d */
    public void m45968d() {
        this.f37931p.execute();
    }

    /* renamed from: e */
    public void m45971e() {
        this.f37932q.execute();
    }

    /* renamed from: f */
    public f m45973f(long j11) {
        this.f37916a[0] = String.valueOf(j11);
        return new f(this.f37917b.rawQuery("SELECT sid, ts_start, ts_end FROM table_sessions_timestamps WHERE sid=?", this.f37916a));
    }

    /* renamed from: a */
    public long m45950a(long j11, byte[] bArr) {
        g gVar = this.f37918c;
        gVar.f37938a = j11;
        gVar.f37939b = bArr;
        Cursor cursorRawQueryWithFactory = this.f37917b.rawQueryWithFactory(gVar, "SELECT COUNT(*)  FROM table_events WHERE type=?  AND body=?", null, null);
        try {
            if (!cursorRawQueryWithFactory.moveToNext()) {
                cursorRawQueryWithFactory.close();
                return 0L;
            }
            long j12 = cursorRawQueryWithFactory.getLong(0);
            cursorRawQueryWithFactory.close();
            return j12;
        } catch (Throwable th2) {
            if (cursorRawQueryWithFactory != null) {
                try {
                    cursorRawQueryWithFactory.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: b */
    public b m45961b(long j11, byte[] bArr) {
        g gVar = this.f37918c;
        gVar.f37938a = j11;
        gVar.f37939b = bArr;
        return new b(this.f37917b.rawQueryWithFactory(gVar, "SELECT id, type, major, body, ts_skipped FROM table_events WHERE type=?  AND body=?  LIMIT 1", null, null));
    }

    /* renamed from: c */
    public void m45966c(long j11, long j12) {
        this.f37920e.bindLong(1, j11);
        this.f37920e.bindLong(2, j12);
        this.f37920e.execute();
    }

    /* renamed from: d */
    public void m45969d(long j11, long j12) {
        this.f37925j.bindLong(1, j12);
        this.f37925j.bindLong(2, j11);
        this.f37925j.execute();
    }

    /* renamed from: a */
    public long m45951a(String str, long j11) {
        this.f37921f.bindString(1, str);
        this.f37921f.bindLong(2, j11);
        return this.f37921f.executeInsert();
    }

    /* renamed from: b */
    public Long m45962b(String str) {
        String[] strArr = this.f37916a;
        strArr[0] = str;
        Cursor cursorRawQuery = this.f37917b.rawQuery("SELECT value FROM table_params WHERE key=?", strArr);
        try {
            if (!cursorRawQuery.moveToNext()) {
                cursorRawQuery.close();
                return null;
            }
            Long lValueOf = Long.valueOf(cursorRawQuery.getLong(0));
            cursorRawQuery.close();
            return lValueOf;
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public long m45952a(String str, String str2, long j11) {
        this.f37924i.bindString(1, str);
        this.f37924i.bindString(2, str2);
        this.f37924i.bindLong(3, j11);
        return this.f37924i.executeInsert();
    }

    /* renamed from: b */
    public void m45963b() {
        this.f37929n.execute();
    }

    /* renamed from: a */
    public e m45953a(String str) {
        String[] strArr = this.f37916a;
        strArr[0] = str;
        return new e(this.f37917b.rawQuery("SELECT id, name, ts_start, ts_skipped FROM table_sessions WHERE name=?  LIMIT 1", strArr));
    }

    /* renamed from: a */
    public static C12646c0 m45947a(String str, Context context) {
        try {
            String str2 = "mytracker_" + str + ".db";
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase(str2, 0, null);
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                C12728v0.m46443b("MyTrackerDatabase error: can't open database");
                return null;
            }
            if (sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 8) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
                context.deleteDatabase(str2);
                sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase(str2, 0, null);
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(8);
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_events(id INTEGER PRIMARY KEY AUTOINCREMENT, type INTEGER NOT NULL, major INTEGER NOT NULL, body BLOB NOT NULL, ts_skipped INTEGER NOT NULL DEFAULT 0, UNIQUE(type, body))");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_eventsmajor ON table_events(major)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_events_timestamps(eid INTEGER NOT NULL, ts INTEGER NOT NULL)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_events_timestampseid ON table_events_timestamps(eid)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_params(key TEXT PRIMARY KEY, value INTEGER)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_paramskey ON table_params(key)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_sessions(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL UNIQUE, ts_start INTEGER, ts_skipped INTEGER NOT NULL DEFAULT 0)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_sessionsname ON table_sessions(name)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_sessions_timestamps(sid INTEGER NOT NULL, ts_start INTEGER NOT NULL, ts_end INTEGER)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE INDEX IF NOT EXISTS table_sessions_timestampssid ON table_sessions_timestamps(sid)");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS table_raw_purchases(id INTEGER PRIMARY KEY AUTOINCREMENT, data TEXT NOT NULL, signature TEXT NOT NULL, ts INTEGER NOT NULL )");
            }
            return new C12646c0(sQLiteDatabaseOpenOrCreateDatabase);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerDatabase error: exception occurred while initialization database", th2);
            return null;
        }
    }

    /* renamed from: a */
    public void m45954a() {
        this.f37928m.execute();
    }

    /* renamed from: a */
    public void m45955a(long j11) {
        this.f37936u.bindLong(1, j11);
        this.f37936u.execute();
    }

    /* renamed from: a */
    public void m45956a(long j11, long j12, long j13) {
        if (j12 != f37915v) {
            this.f37926k.bindLong(1, j12);
        } else {
            this.f37926k.bindNull(1);
        }
        this.f37926k.bindLong(2, j13);
        this.f37926k.bindLong(3, j11);
        this.f37926k.execute();
    }

    /* renamed from: a */
    public void m45957a(long j11, long j12, boolean z11, long j13) {
        this.f37922g.bindLong(1, j11);
        this.f37922g.bindLong(2, j12);
        SQLiteStatement sQLiteStatement = this.f37922g;
        if (z11) {
            sQLiteStatement.bindNull(3);
        } else {
            sQLiteStatement.bindLong(3, j13);
        }
        this.f37922g.execute();
    }

    /* renamed from: a */
    public void m45958a(String str, Long l11) {
        SQLiteStatement sQLiteStatement;
        if (l11 == null) {
            this.f37935t.bindString(1, str);
            sQLiteStatement = this.f37935t;
        } else {
            long jLongValue = l11.longValue();
            this.f37923h.bindString(1, str);
            this.f37923h.bindLong(2, jLongValue);
            if (this.f37923h.executeInsert() != f37915v) {
                return;
            }
            this.f37927l.bindLong(1, jLongValue);
            this.f37927l.bindString(2, str);
            sQLiteStatement = this.f37927l;
        }
        sQLiteStatement.execute();
    }
}
