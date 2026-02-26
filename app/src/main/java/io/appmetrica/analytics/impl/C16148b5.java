package io.appmetrica.analytics.impl;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.b5 */
/* loaded from: classes6.dex */
public final class C16148b5 extends DatabaseScript {

    /* renamed from: a */
    public final C16122a5 f47362a = new C16122a5();

    /* renamed from: b */
    public final C16097Z4 f47363b = new C16097Z4();

    @Override // io.appmetrica.analytics.coreapi.internal.p302db.DatabaseScript
    public final void runScript(@NotNull SQLiteDatabase sQLiteDatabase) throws SQLException {
        this.f47362a.runScript(sQLiteDatabase);
        this.f47363b.runScript(sQLiteDatabase);
    }
}
