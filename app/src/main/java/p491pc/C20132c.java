package p491pc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import nc.C19424c;
import p551rc.AbstractC20728d;

/* renamed from: pc.c */
/* loaded from: classes4.dex */
public class C20132c extends SQLiteOpenHelper {
    public C20132c(Context context) {
        super(context, "ut-abtest-v2.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC20728d.m66348f("ABDatabaseHelper", "onCreate, db=" + sQLiteDatabase);
        try {
            C19424c.m62291k(sQLiteDatabase, true);
        } catch (Exception e11) {
            AbstractC20728d.m66351i("ABDatabaseHelper", "Failed to create database tables", e11);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        AbstractC20728d.m66348f("ABDatabaseHelper", "onUpgrade, db=" + sQLiteDatabase + ", oldVersion=" + i11 + ", newVersion=" + i12);
        try {
            C19424c.m62292l(sQLiteDatabase, true);
            onCreate(sQLiteDatabase);
        } catch (Exception e11) {
            AbstractC20728d.m66351i("ABDatabaseHelper", "Failed to change database tables", e11);
        }
    }
}
