package ka0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.AbstractC18520x1;
import kotlinx.coroutines.C18236f2;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18507u0;

/* renamed from: ka0.f */
/* loaded from: classes3.dex */
public final class C17715f extends AbstractC17716g implements InterfaceC18507u0 {

    /* renamed from: b */
    public final Handler f52566b;

    /* renamed from: c */
    public final String f52567c;

    /* renamed from: d */
    public final boolean f52568d;

    /* renamed from: e */
    public final C17715f f52569e;

    public C17715f(Handler handler, String str, boolean z11) {
        super(null);
        this.f52566b = handler;
        this.f52567c = str;
        this.f52568d = z11;
        this.f52569e = z11 ? this : new C17715f(handler, str, true);
    }

    /* renamed from: W0 */
    public static final void m57676W0(C17715f c17715f, Runnable runnable) {
        c17715f.f52566b.removeCallbacks(runnable);
    }

    /* renamed from: Y0 */
    public static final void m57677Y0(InterfaceC18443m interfaceC18443m, C17715f c17715f) {
        interfaceC18443m.mo59135x(c17715f, Unit.INSTANCE);
    }

    /* renamed from: Z0 */
    public static final Unit m57678Z0(C17715f c17715f, Runnable runnable, Throwable th2) {
        c17715f.f52566b.removeCallbacks(runnable);
        return Unit.INSTANCE;
    }

    /* renamed from: Q0 */
    public final void m57679Q0(CoroutineContext coroutineContext, Runnable runnable) {
        AbstractC18520x1.m59416c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C18527z0.m59437b().mo10332i0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.AbstractC18199c2
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public C17715f mo57683w0() {
        return this.f52569e;
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: e */
    public void mo57681e(long j11, final InterfaceC18443m interfaceC18443m) {
        final Runnable runnable = new Runnable() { // from class: ka0.d
            @Override // java.lang.Runnable
            public final void run() {
                C17715f.m57677Y0(interfaceC18443m, this);
            }
        };
        if (this.f52566b.postDelayed(runnable, RangesKt.coerceAtMost(j11, DurationKt.MAX_MILLIS))) {
            interfaceC18443m.mo59129l(new Function1() { // from class: ka0.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C17715f.m57678Z0(this.f52564a, runnable, (Throwable) obj);
                }
            });
        } else {
            m57679Q0(interfaceC18443m.getContext(), runnable);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C17715f)) {
            return false;
        }
        C17715f c17715f = (C17715f) obj;
        return c17715f.f52566b == this.f52566b && c17715f.f52568d == this.f52568d;
    }

    public int hashCode() {
        return System.identityHashCode(this.f52566b) ^ (this.f52568d ? 1231 : 1237);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f52566b.post(runnable)) {
            return;
        }
        m57679Q0(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.f52566b.postDelayed(runnable, RangesKt.coerceAtMost(j11, DurationKt.MAX_MILLIS))) {
            return new InterfaceC18193b1() { // from class: ka0.c
                @Override // kotlinx.coroutines.InterfaceC18193b1
                /* renamed from: a */
                public final void mo8036a() {
                    C17715f.m57676W0(this.f52560a, runnable);
                }
            };
        }
        m57679Q0(coroutineContext, runnable);
        return C18236f2.f53394a;
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: r0 */
    public boolean mo10333r0(CoroutineContext coroutineContext) {
        return (this.f52568d && Intrinsics.areEqual(Looper.myLooper(), this.f52566b.getLooper())) ? false : true;
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        String strM58330x0 = m58330x0();
        if (strM58330x0 != null) {
            return strM58330x0;
        }
        String string = this.f52567c;
        if (string == null) {
            string = this.f52566b.toString();
        }
        if (!this.f52568d) {
            return string;
        }
        return string + ".immediate";
    }

    public /* synthetic */ C17715f(Handler handler, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i11 & 2) != 0 ? null : str);
    }

    public C17715f(Handler handler, String str) {
        this(handler, str, false);
    }
}
