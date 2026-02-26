package p491pc;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.taobao.process.interaction.utils.MonitorContants;
import java.io.Closeable;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p551rc.AbstractC20728d;

/* renamed from: pc.e */
/* loaded from: classes4.dex */
public abstract class AbstractC20134e implements Closeable {

    /* renamed from: a */
    public final SQLiteOpenHelper f59070a;

    public AbstractC20134e(SQLiteOpenHelper sQLiteOpenHelper) {
        this.f59070a = sQLiteOpenHelper;
    }

    /* renamed from: a */
    public static String m64531a(int i11) {
        if (i11 == 0) {
            return "none";
        }
        if (i11 == 1) {
            return "rollback";
        }
        if (i11 == 2) {
            return "abort";
        }
        if (i11 == 3) {
            return MonitorContants.IpcPhaseFail;
        }
        if (i11 == 4) {
            return "ignore";
        }
        if (i11 == 5) {
            return "replace";
        }
        return "unknown (" + i11 + ')';
    }

    /* renamed from: b */
    public int m64532b(String str, String str2, String... strArr) {
        int iDelete;
        AbstractC20728d.m66348f("Database", "DELETE table: " + str + " whereClause: " + str2 + "  whereArgs: " + Arrays.toString(strArr));
        SQLiteDatabase sQLiteDatabaseM64535g = m64535g();
        if (sQLiteDatabaseM64535g.isDbLockedByCurrentThread()) {
            iDelete = sQLiteDatabaseM64535g.delete(str, str2, strArr);
        } else {
            sQLiteDatabaseM64535g.beginTransaction();
            try {
                iDelete = sQLiteDatabaseM64535g.delete(str, str2, strArr);
                sQLiteDatabaseM64535g.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseM64535g.endTransaction();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE affected ");
        sb2.append(iDelete);
        sb2.append(iDelete != 1 ? " rows" : " row");
        AbstractC20728d.m66348f("Database", sb2.toString());
        return iDelete;
    }

    /* renamed from: c */
    public final long[] m64533c(String str, int i11, List list) {
        AbstractC20728d.m66348f("Database", "INSERT in transaction. table: " + str + ", values: " + list + ", conflictAlgorithm: " + m64531a(i11));
        long[] jArr = new long[list.size()];
        SQLiteDatabase sQLiteDatabaseM64535g = m64535g();
        sQLiteDatabaseM64535g.beginTransaction();
        for (int i12 = 0; i12 < list.size(); i12++) {
            try {
                jArr[i12] = sQLiteDatabaseM64535g.insertWithOnConflict(str, null, (ContentValues) list.get(i12), i11);
            } catch (Throwable th2) {
                sQLiteDatabaseM64535g.endTransaction();
                throw th2;
            }
        }
        sQLiteDatabaseM64535g.setTransactionSuccessful();
        sQLiteDatabaseM64535g.endTransaction();
        AbstractC20728d.m66348f("Database", "INSERT ids: " + Arrays.toString(jArr));
        return jArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f59070a.close();
    }

    /* renamed from: e */
    public SQLiteDatabase m64534e() {
        return this.f59070a.getReadableDatabase();
    }

    /* renamed from: g */
    public SQLiteDatabase m64535g() {
        return this.f59070a.getWritableDatabase();
    }

    /* renamed from: h */
    public long[] m64536h(String str, int i11, List list) {
        return m64533c(str, i11, list);
    }

    /* renamed from: i */
    public Cursor m64537i(String str, String[] strArr, String str2, String str3, String str4, String str5, String str6, String... strArr2) {
        long jNanoTime = System.nanoTime();
        Cursor cursorQuery = m64534e().query(str, strArr, str6, strArr2, str2, str3, str4, str5);
        AbstractC20728d.m66348f("Database", "QUERY (" + TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime) + "ms) table: " + str + ", columns: " + Arrays.toString(strArr) + ", orderBy: " + str4 + ", limit: " + str5 + ", groupBy: " + str2 + ", having: " + str3 + ", whereClause: " + str6 + ", whereArgs: " + Arrays.toString(strArr2));
        return cursorQuery;
    }

    /* renamed from: j */
    public Cursor m64538j(String str, String[] strArr, String str2, String str3, String str4, String... strArr2) {
        return m64537i(str, strArr, null, null, str2, str3, str4, strArr2);
    }
}
