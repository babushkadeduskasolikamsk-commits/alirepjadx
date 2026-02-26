package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript;
import java.io.Closeable;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Y6 */
/* loaded from: classes6.dex */
public final class C16075Y6 extends SQLiteOpenHelper implements Closeable {

    /* renamed from: a */
    public final String f47130a;

    /* renamed from: b */
    public final C16408lf f47131b;

    /* renamed from: c */
    public final C16540qm f47132c;

    public C16075Y6(Context context, String str, C16540qm c16540qm, C16408lf c16408lf) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, AbstractC15540C5.f45959b);
        this.f47132c = c16540qm;
        this.f47130a = str;
        this.f47131b = c16408lf;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th2) {
            this.f47131b.m54085a(th2, "Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f47130a);
            C16437mj c16437mj = AbstractC15824Ni.f46606a;
            c16437mj.getClass();
            c16437mj.m55109a(new C16412lj("db_read_error", th2));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th2) {
            this.f47131b.m54085a(th2, "Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.f47130a);
            C16437mj c16437mj = AbstractC15824Ni.f46606a;
            c16437mj.getClass();
            c16437mj.m55109a(new C16412lj("db_write_error", th2));
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f47132c.f48442a.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        C16540qm c16540qm = this.f47132c;
        if (i11 <= i12) {
            c16540qm.getClass();
            return;
        }
        try {
            c16540qm.f48443b.runScript(sQLiteDatabase);
        } catch (Throwable unused) {
        }
        try {
            c16540qm.f48442a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        C16540qm c16540qm = this.f47132c;
        c16540qm.getClass();
        try {
            C16565rm c16565rm = c16540qm.f48445d;
            if (c16565rm == null || c16565rm.m55367a(sQLiteDatabase)) {
                return;
            }
            try {
                c16540qm.f48443b.runScript(sQLiteDatabase);
            } catch (Throwable unused) {
            }
            c16540qm.f48442a.runScript(sQLiteDatabase);
        } catch (Throwable unused2) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        boolean z11;
        C16540qm c16540qm = this.f47132c;
        c16540qm.getClass();
        if (i12 > i11) {
            for (int i13 = i11 + 1; i13 <= i12; i13++) {
                try {
                    Collection collection = (Collection) c16540qm.f48444c.f47904a.get(Integer.valueOf(i13));
                    if (collection != null) {
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            ((DatabaseScript) it.next()).runScript(sQLiteDatabase);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11 || (!c16540qm.f48445d.m55367a(sQLiteDatabase))) {
            try {
                c16540qm.f48443b.runScript(sQLiteDatabase);
            } catch (Throwable unused2) {
            }
            try {
                c16540qm.f48442a.runScript(sQLiteDatabase);
            } catch (Throwable unused3) {
            }
        }
    }
}
