package androidx.work;

import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.InterfaceC18443m;

/* renamed from: androidx.work.k */
/* loaded from: classes3.dex */
public final class RunnableC2993k implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC18443m f10872a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceFutureC11769o f10873b;

    public RunnableC2993k(InterfaceC18443m interfaceC18443m, InterfaceFutureC11769o interfaceFutureC11769o) {
        this.f10872a = interfaceC18443m;
        this.f10873b = interfaceFutureC11769o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            InterfaceC18443m interfaceC18443m = this.f10872a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(this.f10873b.get()));
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                cause = th2;
            }
            if (th2 instanceof CancellationException) {
                this.f10872a.mo59133q(cause);
                return;
            }
            InterfaceC18443m interfaceC18443m2 = this.f10872a;
            Result.Companion companion2 = Result.INSTANCE;
            interfaceC18443m2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(cause)));
        }
    }
}
