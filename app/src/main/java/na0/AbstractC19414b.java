package na0;

import com.google.android.gms.tasks.Task;
import i10.C15254b;
import i10.InterfaceC15260e;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;

/* renamed from: na0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC19414b {

    /* renamed from: na0.b$a */
    public static final class a implements InterfaceC15260e {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f56958a;

        public a(InterfaceC18443m interfaceC18443m) {
            this.f56958a = interfaceC18443m;
        }

        @Override // i10.InterfaceC15260e
        public final void onComplete(Task task) {
            Exception excMo37728l = task.mo37728l();
            if (excMo37728l != null) {
                InterfaceC18443m interfaceC18443m = this.f56958a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(excMo37728l)));
            } else {
                if (task.mo37731o()) {
                    InterfaceC18443m.a.m59136a(this.f56958a, null, 1, null);
                    return;
                }
                InterfaceC18443m interfaceC18443m2 = this.f56958a;
                Result.Companion companion2 = Result.INSTANCE;
                interfaceC18443m2.resumeWith(Result.m74317constructorimpl(task.mo37729m()));
            }
        }
    }

    /* renamed from: na0.b$b */
    public static final class b implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ C15254b f56959a;

        public b(C15254b c15254b) {
            this.f56959a = c15254b;
        }

        /* renamed from: a */
        public final void m62230a(Throwable th2) {
            this.f56959a.m53159a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m62230a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: a */
    public static final Object m62228a(Task task, Continuation continuation) {
        return m62229b(task, null, continuation);
    }

    /* renamed from: b */
    public static final Object m62229b(Task task, C15254b c15254b, Continuation continuation) throws Exception {
        if (!task.mo37732p()) {
            C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
            c18451o.m59156I();
            task.mo37720d(ExecutorC19413a.f56957a, new a(c18451o));
            if (c15254b != null) {
                c18451o.mo59129l(new b(c15254b));
            }
            Object objM59153B = c18451o.m59153B();
            if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objM59153B;
        }
        Exception excMo37728l = task.mo37728l();
        if (excMo37728l != null) {
            throw excMo37728l;
        }
        if (!task.mo37731o()) {
            return task.mo37729m();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
