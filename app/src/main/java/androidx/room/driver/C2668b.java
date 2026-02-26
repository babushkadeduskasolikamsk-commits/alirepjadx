package androidx.room.driver;

import androidx.room.coroutines.ConnectionPool;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.room.driver.b */
/* loaded from: classes3.dex */
public final class C2668b implements ConnectionPool {

    /* renamed from: a */
    public final C2669c f9778a;

    public C2668b(C2669c supportDriver) {
        Intrinsics.checkNotNullParameter(supportDriver, "supportDriver");
        this.f9778a = supportDriver;
    }

    @Override // androidx.room.coroutines.ConnectionPool
    /* renamed from: L */
    public Object mo12772L(boolean z11, Function2 function2, Continuation continuation) {
        return function2.invoke(m12838a(), continuation);
    }

    /* renamed from: a */
    public final SupportSQLitePooledConnection m12838a() {
        String databaseName = this.f9778a.m12840b().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return new SupportSQLitePooledConnection(this.f9778a.mo12753a(databaseName));
    }

    /* renamed from: b */
    public final C2669c m12839b() {
        return this.f9778a;
    }

    @Override // androidx.room.coroutines.ConnectionPool, java.lang.AutoCloseable
    public void close() {
        this.f9778a.m12840b().close();
    }
}
