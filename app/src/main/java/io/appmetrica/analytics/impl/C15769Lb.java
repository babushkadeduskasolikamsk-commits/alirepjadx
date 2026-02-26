package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* renamed from: io.appmetrica.analytics.impl.Lb */
/* loaded from: classes6.dex */
public final class C15769Lb implements InterfaceC16749z6 {

    /* renamed from: a */
    public final Context f46445a;

    /* renamed from: b */
    public final String f46446b;

    /* renamed from: c */
    public final C16540qm f46447c;

    /* renamed from: d */
    public final C15934S9 f46448d;

    /* renamed from: e */
    public C16075Y6 f46449e;

    public C15769Lb(Context context, String str, @NonNull C16540qm c16540qm) {
        this(context, str, new C15934S9(str), c16540qm);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16749z6
    @Nullable
    @WorkerThread
    /* renamed from: a */
    public final synchronized SQLiteDatabase mo53986a() {
        C16075Y6 c16075y6;
        try {
            this.f46448d.m54224a();
            c16075y6 = new C16075Y6(this.f46445a, this.f46446b, this.f46447c, AbstractC15793Mb.m54011a());
            this.f46449e = c16075y6;
        } catch (Throwable unused) {
            return null;
        }
        return c16075y6.getWritableDatabase();
    }

    @VisibleForTesting
    public C15769Lb(@NonNull Context context, @NonNull String str, @NonNull C15934S9 c15934s9, @NonNull C16540qm c16540qm) {
        this.f46445a = context;
        this.f46446b = str;
        this.f46448d = c15934s9;
        this.f46447c = c16540qm;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16749z6
    @WorkerThread
    /* renamed from: a */
    public final synchronized void mo53987a(@Nullable SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        AbstractC16391kn.m55071a((Closeable) this.f46449e);
        this.f46448d.m54225b();
        this.f46449e = null;
    }
}
