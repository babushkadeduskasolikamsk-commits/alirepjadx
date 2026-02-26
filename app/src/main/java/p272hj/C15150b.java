package p272hj;

import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.C11124a;
import com.google.android.play.core.appupdate.InterfaceC11126b;
import i10.InterfaceC15260e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hj.b */
/* loaded from: classes4.dex */
public final class C15150b implements InterfaceC15149a {

    /* renamed from: a */
    public final InterfaceC11126b f44781a;

    /* renamed from: hj.b$a */
    public static final class a implements InterfaceC15260e {

        /* renamed from: b */
        public final /* synthetic */ Continuation f44783b;

        public a(Continuation continuation) {
            this.f44783b = continuation;
        }

        @Override // i10.InterfaceC15260e
        public final void onComplete(Task it) {
            Object objM74317constructorimpl;
            Intrinsics.checkNotNullParameter(it, "it");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl((C11124a) it.mo37729m());
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            Continuation continuation = this.f44783b;
            if (Result.m74324isSuccessimpl(objM74317constructorimpl)) {
                continuation.resumeWith(Result.m74317constructorimpl((C11124a) objM74317constructorimpl));
            }
            Continuation continuation2 = this.f44783b;
            if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
                continuation2.resumeWith(Result.m74317constructorimpl(null));
            }
        }
    }

    public C15150b(InterfaceC11126b appUpdatesManager) {
        Intrinsics.checkNotNullParameter(appUpdatesManager, "appUpdatesManager");
        this.f44781a = appUpdatesManager;
    }

    @Override // p272hj.InterfaceC15149a
    /* renamed from: a */
    public Object mo52885a(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        this.f44781a.mo40392b().mo37719c(new a(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
