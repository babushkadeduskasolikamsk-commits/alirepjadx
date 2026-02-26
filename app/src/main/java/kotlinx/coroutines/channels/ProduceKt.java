package kotlinx.coroutines.channels;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18377g0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18448n0;

/* loaded from: classes6.dex */
public abstract class ProduceKt {

    /* renamed from: kotlinx.coroutines.channels.ProduceKt$a */
    public static final class C18202a implements Function1 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f53353a;

        public C18202a(InterfaceC18443m interfaceC18443m) {
            this.f53353a = interfaceC18443m;
        }

        /* renamed from: a */
        public final void m58530a(Throwable th2) {
            InterfaceC18443m interfaceC18443m = this.f53353a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(Unit.INSTANCE));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m58530a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m58525a(kotlinx.coroutines.channels.InterfaceC18219p r4, kotlin.jvm.functions.Function0 r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            if (r0 == 0) goto L13
            r0 = r6
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = (kotlinx.coroutines.channels.ProduceKt$awaitClose$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.channels.ProduceKt$awaitClose$1 r0 = new kotlinx.coroutines.channels.ProduceKt$awaitClose$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.L$1
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.channels.p r4 = (kotlinx.coroutines.channels.InterfaceC18219p) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r4 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.coroutines.CoroutineContext r6 = r0.get$context()
            kotlinx.coroutines.v1$b r2 = kotlinx.coroutines.InterfaceC18512v1.f53781m0
            kotlin.coroutines.CoroutineContext$Element r6 = r6.get(r2)
            if (r6 != r4) goto L7f
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L32
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L32
            r0.label = r3     // Catch: java.lang.Throwable -> L32
            kotlinx.coroutines.o r6 = new kotlinx.coroutines.o     // Catch: java.lang.Throwable -> L32
            kotlin.coroutines.Continuation r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.m59156I()     // Catch: java.lang.Throwable -> L32
            kotlinx.coroutines.channels.ProduceKt$a r2 = new kotlinx.coroutines.channels.ProduceKt$a     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.mo11153d(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.m59153B()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.invoke()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L7b:
            r5.invoke()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ProduceKt.m58525a(kotlinx.coroutines.channels.p, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final ReceiveChannel m58526b(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, int i11, Function2 function2) {
        return m58527c(interfaceC18448n0, coroutineContext, i11, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, function2);
    }

    /* renamed from: c */
    public static final ReceiveChannel m58527c(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1 function1, Function2 function2) {
        C18218o c18218o = new C18218o(AbstractC18377g0.m58914k(interfaceC18448n0, coroutineContext), AbstractC18212i.m58545b(i11, bufferOverflow, null, 4, null));
        if (function1 != null) {
            c18218o.mo58278s(function1);
        }
        c18218o.m58315d1(coroutineStart, c18218o, function2);
        return c18218o;
    }

    /* renamed from: d */
    public static /* synthetic */ ReceiveChannel m58528d(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, int i11, Function2 function2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m58526b(interfaceC18448n0, coroutineContext, i11, function2);
    }

    /* renamed from: e */
    public static /* synthetic */ ReceiveChannel m58529e(InterfaceC18448n0 interfaceC18448n0, CoroutineContext coroutineContext, int i11, BufferOverflow bufferOverflow, CoroutineStart coroutineStart, Function1 function1, Function2 function2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if ((i12 & 8) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i12 & 16) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        return m58527c(interfaceC18448n0, coroutineContext, i11, bufferOverflow, coroutineStart, function12, function2);
    }
}
