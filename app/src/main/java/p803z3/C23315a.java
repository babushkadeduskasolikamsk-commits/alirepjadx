package p803z3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: z3.a */
/* loaded from: classes3.dex */
public final class C23315a {

    /* renamed from: a */
    public final Function0 f69392a;

    /* renamed from: b */
    public final AtomicInteger f69393b;

    /* renamed from: c */
    public final AtomicBoolean f69394c;

    public C23315a(Function0 closeAction) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        this.f69392a = closeAction;
        this.f69393b = new AtomicInteger(0);
        this.f69394c = new AtomicBoolean(false);
    }

    /* renamed from: a */
    public final boolean m73765a() {
        synchronized (this) {
            if (m73766b()) {
                return false;
            }
            this.f69393b.incrementAndGet();
            return true;
        }
    }

    /* renamed from: b */
    public final boolean m73766b() {
        return this.f69394c.get();
    }

    /* renamed from: c */
    public final void m73767c() {
        synchronized (this) {
            this.f69393b.decrementAndGet();
            if (this.f69393b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
