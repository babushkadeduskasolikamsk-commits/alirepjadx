package androidx.room.coroutines;

import android.database.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import p032b4.AbstractC3282a;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3284c;
import p803z3.AbstractC23318d;

/* loaded from: classes3.dex */
public final class ConnectionPoolImpl implements ConnectionPool {

    /* renamed from: a */
    public final InterfaceC3284c f9702a;

    /* renamed from: b */
    public final Pool f9703b;

    /* renamed from: c */
    public final Pool f9704c;

    /* renamed from: d */
    public final ThreadLocal f9705d;

    /* renamed from: e */
    public final AtomicBoolean f9706e;

    /* renamed from: f */
    public long f9707f;

    /* renamed from: g */
    public boolean f9708g;

    public ConnectionPoolImpl(final InterfaceC3284c driver, final String fileName) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.f9705d = new ThreadLocal();
        this.f9706e = new AtomicBoolean(false);
        Duration.Companion companion = Duration.INSTANCE;
        this.f9707f = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.f9702a = driver;
        Pool pool = new Pool(1, new Function0() { // from class: androidx.room.coroutines.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConnectionPoolImpl.m12777g(driver, fileName);
            }
        });
        this.f9703b = pool;
        this.f9704c = pool;
    }

    /* renamed from: g */
    public static final InterfaceC3283b m12777g(InterfaceC3284c interfaceC3284c, String str) {
        return interfaceC3284c.mo12753a(str);
    }

    /* renamed from: h */
    public static final InterfaceC3283b m12778h(InterfaceC3284c interfaceC3284c, String str) throws Exception {
        InterfaceC3283b interfaceC3283bMo12753a = interfaceC3284c.mo12753a(str);
        AbstractC3282a.m14926a(interfaceC3283bMo12753a, "PRAGMA query_only = 1");
        return interfaceC3283bMo12753a;
    }

    /* renamed from: i */
    public static final InterfaceC3283b m12779i(InterfaceC3284c interfaceC3284c, String str) {
        return interfaceC3284c.mo12753a(str);
    }

    /* renamed from: m */
    public static final Unit m12780m(ConnectionPoolImpl connectionPoolImpl, boolean z11) {
        connectionPoolImpl.m12782k(z11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012c A[Catch: all -> 0x0167, TRY_LEAVE, TryCatch #2 {all -> 0x0167, blocks: (B:63:0x0111, B:68:0x0121, B:70:0x012c, B:80:0x016c, B:81:0x0173, B:59:0x00ec), top: B:98:0x00ec }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0155 A[Catch: all -> 0x0166, TRY_LEAVE, TryCatch #1 {all -> 0x0166, blocks: (B:74:0x014f, B:76:0x0155), top: B:96:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016c A[Catch: all -> 0x0167, TRY_ENTER, TryCatch #2 {all -> 0x0167, blocks: (B:63:0x0111, B:68:0x0121, B:70:0x012c, B:80:0x016c, B:81:0x0173, B:59:0x00ec), top: B:98:0x00ec }] */
    /* JADX WARN: Type inference failed for: r13v14, types: [T, androidx.room.coroutines.PooledConnectionImpl] */
    @Override // androidx.room.coroutines.ConnectionPool
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo12772L(final boolean r13, kotlin.jvm.functions.Function2 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.ConnectionPoolImpl.mo12772L(boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.room.coroutines.ConnectionPool, java.lang.AutoCloseable
    public void close() {
        if (this.f9706e.compareAndSet(false, true)) {
            this.f9703b.m12786c();
            this.f9704c.m12786c();
        }
    }

    public final boolean isClosed() {
        return this.f9706e.get();
    }

    /* renamed from: j */
    public final CoroutineContext m12781j(PooledConnectionImpl pooledConnectionImpl) {
        return new C2655b(pooledConnectionImpl).plus(AbstractC23318d.m73776a(this.f9705d, pooledConnectionImpl));
    }

    /* renamed from: k */
    public final void m12782k(boolean z11) {
        String str = z11 ? "reader" : "writer";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Timed out attempting to acquire a " + str + " connection.");
        sb2.append('\n');
        sb2.append('\n');
        sb2.append("Writer pool:");
        sb2.append('\n');
        this.f9704c.m12787d(sb2);
        sb2.append("Reader pool:");
        sb2.append('\n');
        this.f9703b.m12787d(sb2);
        try {
            AbstractC3282a.m14927b(5, sb2.toString());
            throw new KotlinNothingValueException();
        } catch (SQLException e11) {
            if (this.f9708g) {
                throw e11;
            }
            e11.printStackTrace();
        }
    }

    public ConnectionPoolImpl(final InterfaceC3284c driver, final String fileName, int i11, int i12) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.f9705d = new ThreadLocal();
        this.f9706e = new AtomicBoolean(false);
        Duration.Companion companion = Duration.INSTANCE;
        this.f9707f = DurationKt.toDuration(30, DurationUnit.SECONDS);
        if (i11 <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i12 > 0) {
            this.f9702a = driver;
            this.f9703b = new Pool(i11, new Function0() { // from class: androidx.room.coroutines.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ConnectionPoolImpl.m12778h(driver, fileName);
                }
            });
            this.f9704c = new Pool(i12, new Function0() { // from class: androidx.room.coroutines.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ConnectionPoolImpl.m12779i(driver, fileName);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
