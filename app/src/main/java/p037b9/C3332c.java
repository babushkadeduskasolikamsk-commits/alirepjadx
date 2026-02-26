package p037b9;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.io.FileFilter;
import p326j9.AbstractC17461k;

/* renamed from: b9.c */
/* loaded from: classes4.dex */
public class C3332c extends SQLiteOpenHelper {

    /* renamed from: a */
    public SQLiteDatabase f11836a;

    /* renamed from: b9.c$a */
    public static class a implements FileFilter {

        /* renamed from: a */
        public final /* synthetic */ String f11837a;

        public a(String str) {
            this.f11837a = str;
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().startsWith(this.f11837a);
        }
    }

    public C3332c(Context context, String str) {
        super(context, str, null, 2, null);
    }

    /* renamed from: e */
    public static boolean m15082e(File file) {
        if (file == null) {
            return false;
        }
        boolean zDelete = file.delete() | new File(file.getPath() + "-journal").delete() | new File(file.getPath() + "-shm").delete() | new File(file.getPath() + "-wal").delete();
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            File[] fileArrListFiles = parentFile.listFiles(new a(file.getName() + "-mj"));
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    zDelete |= file2.delete();
                }
            }
        }
        return zDelete;
    }

    /* renamed from: a */
    public void m15083a() {
        getWritableDatabase();
        m15085c();
    }

    /* renamed from: b */
    public final void m15084b(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m15085c() {
        SQLiteDatabase sQLiteDatabase = this.f11836a;
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            sQLiteDatabase.close();
        } catch (Throwable unused) {
        }
        this.f11836a = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        try {
        } finally {
            return this.f11836a;
        }
        if (this.f11836a == null) {
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            this.f11836a = writableDatabase;
            boolean zIsDatabaseIntegrityOk = writableDatabase.isDatabaseIntegrityOk();
            AbstractC17461k.m57049f("SQLiteCheckHelper", "isDatabaseIntegrityOk", Boolean.valueOf(zIsDatabaseIntegrityOk));
            if (!zIsDatabaseIntegrityOk) {
                AbstractC17461k.m57052i("SQLiteCheckHelper", "delete Database", Boolean.valueOf(m15082e(new File(this.f11836a.getPath()))));
            }
            AbstractC17461k.m57049f("SQLiteCheckHelper", "WritableDatabase", this.f11836a);
        }
        return this.f11836a;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=DELETE", null);
        } catch (Throwable unused) {
        }
        m15084b(cursorRawQuery);
        super.onOpen(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
