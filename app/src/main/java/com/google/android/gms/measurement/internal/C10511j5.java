package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.AbstractC9229b1;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.j5 */
/* loaded from: classes5.dex */
public final class C10511j5 extends AbstractC9229b1 {

    /* renamed from: a */
    public final /* synthetic */ C10543l5 f31840a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10511j5(C10543l5 c10543l5, Context context, String str) {
        super(context, "google_app_measurement_local.db", null, 1);
        Objects.requireNonNull(c10543l5);
        this.f31840a = c10543l5;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e11) {
            throw e11;
        } catch (SQLiteException unused) {
            C10433e7 c10433e7 = this.f31840a.f31753a;
            c10433e7.mo36887a().m37580o().m37556a("Opening the local database failed, dropping and recreating it");
            c10433e7.m36904w();
            if (!c10433e7.mo36890d().getDatabasePath("google_app_measurement_local.db").delete()) {
                c10433e7.mo36887a().m37580o().m37557b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e12) {
                this.f31840a.f31753a.mo36887a().m37580o().m37557b("Failed to open local database. Events will bypass local storage", e12);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC10665t.m37565b(this.f31840a.f31753a.mo36887a(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
        AbstractC10665t.m37564a(this.f31840a.f31753a.mo36887a(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", C10543l5.f31898e);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
    }
}
