package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p050c4.InterfaceC3598h;

/* renamed from: androidx.room.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC2678h0 {

    /* renamed from: a */
    public final RoomDatabase f9803a;

    /* renamed from: b */
    public final AtomicBoolean f9804b;

    /* renamed from: c */
    public final Lazy f9805c;

    public AbstractC2678h0(RoomDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f9803a = database;
        this.f9804b = new AtomicBoolean(false);
        this.f9805c = LazyKt.lazy(new Function0() { // from class: androidx.room.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC2678h0.m12890i(this.f9802a);
            }
        });
    }

    /* renamed from: i */
    public static final InterfaceC3598h m12890i(AbstractC2678h0 abstractC2678h0) {
        return abstractC2678h0.m12893d();
    }

    /* renamed from: b */
    public InterfaceC3598h m12891b() {
        m12892c();
        return m12896g(this.f9804b.compareAndSet(false, true));
    }

    /* renamed from: c */
    public void m12892c() {
        this.f9803a.m12636j();
    }

    /* renamed from: d */
    public final InterfaceC3598h m12893d() {
        return this.f9803a.m12639n(mo12894e());
    }

    /* renamed from: e */
    public abstract String mo12894e();

    /* renamed from: f */
    public final InterfaceC3598h m12895f() {
        return (InterfaceC3598h) this.f9805c.getValue();
    }

    /* renamed from: g */
    public final InterfaceC3598h m12896g(boolean z11) {
        return z11 ? m12895f() : m12893d();
    }

    /* renamed from: h */
    public void m12897h(InterfaceC3598h statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == m12895f()) {
            this.f9804b.set(false);
        }
    }
}
