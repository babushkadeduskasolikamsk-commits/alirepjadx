package ch0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import hh0.AbstractC15131a;
import java.util.Locale;

/* renamed from: ch0.b */
/* loaded from: classes6.dex */
public final class C3693b extends SQLiteOpenHelper {

    /* renamed from: a */
    public static final String f12585a;

    /* renamed from: b */
    public static final String f12586b;

    /* renamed from: c */
    public static final String f12587c;

    /* renamed from: d */
    public static final String f12588d;

    /* renamed from: e */
    public static final String f12589e;

    /* renamed from: f */
    public static final String f12590f;

    /* renamed from: g */
    public static final String f12591g;

    /* renamed from: h */
    public static String f12592h;

    /* renamed from: i */
    public static String f12593i;

    /* renamed from: ch0.b$a */
    public class a implements DatabaseErrorHandler {
        @Override // android.database.DatabaseErrorHandler
        public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
            AbstractC15131a.m52857f("SmsDbHelper", "sms db has been corrupted");
        }
    }

    static {
        Locale locale = Locale.US;
        f12585a = "INSERT INTO dialog (name) VALUES (?)";
        f12586b = "UPDATE dialog SET last_timestamp = ?, last_text = ?, has_unread = ? WHERE _id = ?";
        f12587c = "DELETE FROM dialog WHERE _id = ?";
        f12588d = "UPDATE dialog SET has_unread = 0 WHERE _id = ?";
        f12589e = "INSERT INTO sms (timestamp, server_timestamp, dialog_id, text) VALUES (?, ?, ?, ?)";
        f12590f = "DELETE FROM sms WHERE dialog_id = ?";
        f12591g = "DELETE FROM sms WHERE _id = ?";
        f12592h = "SELECT * FROM dialog";
        f12593i = "SELECT * FROM sms WHERE _id < ? AND dialog_id = ? ORDER BY server_timestamp DESC LIMIT ?";
    }

    public C3693b(Context context) {
        super(context, "verifications.db", null, 1, new a());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final synchronized void close() {
        super.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("CREATE TABLE sms (_id INTEGER PRIMARY KEY NOT NULL, timestamp INTEGER NOT NULL, server_timestamp INTEGER NOT NULL, dialog_id INTEGER NOT NULL, text TEXT, CONSTRAINT server_id UNIQUE (server_timestamp, dialog_id) )");
        sQLiteDatabase.execSQL("CREATE TABLE dialog (_id INTEGER PRIMARY KEY NOT NULL, name TEXT NOT NULL, last_timestamp INTEGER, last_text TEXT, has_unread INTEGER )");
        AbstractC15131a.m52853b("SmsDbHelper", "sms db created");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
