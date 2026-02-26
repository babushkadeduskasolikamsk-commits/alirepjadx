package p343ju;

import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.database.Cursor;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.AccsClientConfig;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p343ju.C17545a;

/* renamed from: ju.d */
/* loaded from: classes.dex */
public class C17548d {

    /* renamed from: a */
    public b f50698a;

    /* renamed from: ju.d$a */
    /* loaded from: classes4.dex */
    public static class a extends ContextWrapper {

        /* renamed from: a */
        public C17546b f50699a;

        public a(Context context, C17546b c17546b) {
            super(context);
            this.f50699a = c17546b;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public File getDatabasePath(String str) throws IOException {
            File file = new File(this.f50699a.m57322f());
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str);
            if (file2.exists()) {
                return file2;
            }
            try {
                file2.createNewFile();
                return file2;
            } catch (IOException e11) {
                AbstractC8190i.m30866d("DatabaseContext", e11, new Object[0]);
                return null;
            }
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public SQLiteDatabase openOrCreateDatabase(String str, int i11, SQLiteDatabase.CursorFactory cursorFactory) {
            return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public SQLiteDatabase openOrCreateDatabase(String str, int i11, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
            return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str), (SQLiteDatabase.CursorFactory) null);
        }
    }

    public C17548d(Context context, C17546b c17546b) {
        this.f50698a = null;
        if (c17546b.m57322f() != null) {
            this.f50698a = b.m57330a(new a(context, c17546b));
        } else {
            this.f50698a = b.m57330a(context);
        }
    }

    /* renamed from: a */
    public C17545a.c m57326a(String str, String str2) {
        Cursor cursor = null;
        try {
            Cursor cursorRawQuery = this.f50698a.getReadableDatabase().rawQuery("SELECT * FROM cache WHERE _group = ? AND key = ?", new String[]{str, str2});
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return null;
                }
                C17545a.c cVar = new C17545a.c();
                cVar.f50685a = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_group"));
                cVar.f50686b = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(ExperimentGroupDO.COLUMN_KEY));
                cVar.f50687c = cursorRawQuery.getBlob(cursorRawQuery.getColumnIndex("value"));
                cVar.f50688d = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_modified"));
                cVar.f50689e = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("last_accessed"));
                cursorRawQuery.close();
                return cVar;
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorRawQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public void m57327b(String str, long j11) {
        if (j11 > 0) {
            this.f50698a.getWritableDatabase().delete("cache", "_group=? AND last_modified<?", new String[]{str, String.valueOf(System.currentTimeMillis() - (j11 * 1000))});
        }
    }

    /* renamed from: c */
    public void m57328c(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        SQLiteDatabase writableDatabase = this.f50698a.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C17545a.c cVar = (C17545a.c) it.next();
                ContentValues contentValues = new ContentValues();
                String str = cVar.f50685a;
                if (str == null) {
                    str = AccsClientConfig.DEFAULT_CONFIGTAG;
                }
                contentValues.put("_group", str);
                contentValues.put(ExperimentGroupDO.COLUMN_KEY, cVar.f50686b);
                contentValues.put("value", cVar.f50687c);
                long jCurrentTimeMillis = cVar.f50688d;
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                contentValues.put("last_modified", Long.valueOf(jCurrentTimeMillis));
                writableDatabase.replace("cache", null, contentValues);
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (Throwable th2) {
            writableDatabase.endTransaction();
            throw th2;
        }
    }

    /* renamed from: d */
    public void m57329d(String str, String str2) {
        this.f50698a.getWritableDatabase().delete("cache", "_group=? AND key=?", new String[]{str, str2});
    }

    /* renamed from: ju.d$b */
    public static class b extends SQLiteOpenHelper {

        /* renamed from: a */
        public static b f50700a;

        public b(Context context) {
            super(context, "cache.db", (SQLiteDatabase.CursorFactory) null, 1);
        }

        /* renamed from: a */
        public static synchronized b m57330a(Context context) {
            try {
                if (f50700a == null) {
                    f50700a = new b(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return f50700a;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS cache (_group VARCHAR, key VARCHAR, value TEXT, last_modified long, last_accessed long, PRIMARY KEY ( _group, key))");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            super.onOpen(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        }
    }
}
