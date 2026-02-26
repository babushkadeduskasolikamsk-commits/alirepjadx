package androidx.view;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18199c2;
import kotlinx.coroutines.C18527z0;

/* renamed from: androidx.lifecycle.k */
/* loaded from: classes.dex */
public final class C2156k {

    /* renamed from: b */
    public boolean f7835b;

    /* renamed from: c */
    public boolean f7836c;

    /* renamed from: a */
    public boolean f7834a = true;

    /* renamed from: d */
    public final Queue f7837d = new ArrayDeque();

    /* renamed from: d */
    public static final void m10377d(C2156k this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        this$0.m10381f(runnable);
    }

    /* renamed from: b */
    public final boolean m10378b() {
        return this.f7835b || !this.f7834a;
    }

    /* renamed from: c */
    public final void m10379c(CoroutineContext context, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC18199c2 abstractC18199c2Mo57683w0 = C18527z0.m59438c().mo57683w0();
        if (abstractC18199c2Mo57683w0.mo10333r0(context) || m10378b()) {
            abstractC18199c2Mo57683w0.mo10332i0(context, new Runnable() { // from class: androidx.lifecycle.j
                @Override // java.lang.Runnable
                public final void run() {
                    C2156k.m10377d(this.f7825a, runnable);
                }
            });
        } else {
            m10381f(runnable);
        }
    }

    /* renamed from: e */
    public final void m10380e() {
        if (this.f7836c) {
            return;
        }
        try {
            this.f7836c = true;
            while (!this.f7837d.isEmpty() && m10378b()) {
                Runnable runnable = (Runnable) this.f7837d.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
        } finally {
            this.f7836c = false;
        }
    }

    /* renamed from: f */
    public final void m10381f(Runnable runnable) {
        if (!this.f7837d.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        m10380e();
    }

    /* renamed from: g */
    public final void m10382g() {
        this.f7835b = true;
        m10380e();
    }

    /* renamed from: h */
    public final void m10383h() {
        this.f7834a = true;
    }

    /* renamed from: i */
    public final void m10384i() {
        if (this.f7834a) {
            if (this.f7835b) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.f7834a = false;
            m10380e();
        }
    }
}
