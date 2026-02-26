package androidx.sqlite.p023db.framework;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3596f;

/* renamed from: androidx.sqlite.db.framework.j */
/* loaded from: classes.dex */
public class C2802j implements InterfaceC3596f {

    /* renamed from: a */
    public final SQLiteProgram f10037a;

    public C2802j(SQLiteProgram delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f10037a = delegate;
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: H */
    public void mo12680H(int i11, double d11) {
        this.f10037a.bindDouble(i11, d11);
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: S0 */
    public void mo12681S0(int i11, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f10037a.bindString(i11, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f10037a.close();
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: d */
    public void mo12684d(int i11, long j11) {
        this.f10037a.bindLong(i11, j11);
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: l1 */
    public void mo12688l1(int i11, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f10037a.bindBlob(i11, value);
    }

    @Override // p050c4.InterfaceC3596f
    /* renamed from: u */
    public void mo12689u(int i11) {
        this.f10037a.bindNull(i11);
    }
}
