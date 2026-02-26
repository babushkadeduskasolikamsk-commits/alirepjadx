package androidx.room.driver;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.room.driver.a */
/* loaded from: classes3.dex */
public final class C2667a implements InterfaceC3283b {

    /* renamed from: a */
    public final InterfaceC3594d f9777a;

    public C2667a(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        this.f9777a = db2;
    }

    /* renamed from: a */
    public final InterfaceC3594d m12836a() {
        return this.f9777a;
    }

    @Override // p032b4.InterfaceC3283b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC2670d mo12822b2(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return AbstractC2670d.f9780d.m12846a(this.f9777a, sql);
    }

    @Override // p032b4.InterfaceC3283b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9777a.close();
    }
}
