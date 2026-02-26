package p037b9;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import p326j9.AbstractC17461k;
import p326j9.C17475y;

/* renamed from: b9.d */
/* loaded from: classes4.dex */
public class C3333d extends SQLiteOpenHelper {

    /* renamed from: e */
    public static boolean f11838e = false;

    /* renamed from: f */
    public static DatabaseErrorHandler f11839f = new a();

    /* renamed from: a */
    public AtomicInteger f11840a;

    /* renamed from: b */
    public SQLiteDatabase f11841b;

    /* renamed from: c */
    public b f11842c;

    /* renamed from: d */
    public Future f11843d;

    /* renamed from: b9.d$a */
    public static class a implements DatabaseErrorHandler {
        @Override // android.database.DatabaseErrorHandler
        public void onCorruption(SQLiteDatabase sQLiteDatabase) {
            AbstractC17461k.m57063t("SqliteHelper", "DatabaseErrorHandler onCorruption");
            boolean unused = C3333d.f11838e = true;
        }
    }

    /* renamed from: b9.d$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C3333d.this) {
                try {
                    if (C3333d.this.f11840a.get() == 0 && C3333d.this.f11841b != null) {
                        C3333d.this.f11841b.close();
                        C3333d.this.f11841b = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C3333d(Context context, String str) {
        super(context, str, null, 2, f11839f);
        this.f11840a = new AtomicInteger();
        this.f11842c = new b();
    }

    /* renamed from: g */
    public void m15090g(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        try {
            if (this.f11841b == null) {
                if (f11838e) {
                    return null;
                }
                this.f11841b = super.getWritableDatabase();
            }
            this.f11840a.incrementAndGet();
        } finally {
            return this.f11841b;
        }
        return this.f11841b;
    }

    /* renamed from: h */
    public synchronized void m15091h(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            if (this.f11840a.decrementAndGet() == 0) {
                Future future = this.f11843d;
                if (future != null) {
                    future.cancel(false);
                }
                this.f11843d = C17475y.m57107c().m57108d(null, this.f11842c, 30000L);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
        } catch (Throwable unused) {
        }
        m15090g(cursorRawQuery);
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
