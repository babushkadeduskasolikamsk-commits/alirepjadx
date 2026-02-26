package io.appmetrica.analytics.impl;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.zk */
/* loaded from: classes6.dex */
public final class C16763zk implements InterfaceC16749z6 {

    /* renamed from: a */
    public final C16075Y6 f48935a;

    public C16763zk(C16075Y6 c16075y6) {
        this.f48935a = c16075y6;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16749z6
    /* renamed from: a */
    public final void mo53987a(@Nullable SQLiteDatabase sQLiteDatabase) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16749z6
    @Nullable
    /* renamed from: a */
    public final SQLiteDatabase mo53986a() {
        try {
            return this.f48935a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }
}
