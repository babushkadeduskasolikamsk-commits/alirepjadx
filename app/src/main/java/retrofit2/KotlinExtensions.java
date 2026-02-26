package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public abstract class KotlinExtensions {

    /* renamed from: retrofit2.KotlinExtensions$a */
    public static final class C20776a implements InterfaceC20783d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f61375a;

        public C20776a(InterfaceC18443m interfaceC18443m) {
            this.f61375a = interfaceC18443m;
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: a */
        public void mo46662a(InterfaceC20781b call, Throwable t11) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t11, "t");
            InterfaceC18443m interfaceC18443m = this.f61375a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(t11)));
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: b */
        public void mo46663b(InterfaceC20781b call, C20800u response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.m66604f()) {
                InterfaceC18443m interfaceC18443m = this.f61375a;
                HttpException httpException = new HttpException(response);
                Result.Companion companion = Result.INSTANCE;
                interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(httpException)));
                return;
            }
            Object objM66600a = response.m66600a();
            if (objM66600a != null) {
                this.f61375a.resumeWith(Result.m74317constructorimpl(objM66600a));
                return;
            }
            Object objM63665k = call.mo66523b().m63665k(C20791l.class);
            if (objM63665k == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(objM63665k, "call.request().tag(Invocation::class.java)!!");
            Method method = ((C20791l) objM63665k).m66545a();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Response from ");
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            Class<?> declaringClass = method.getDeclaringClass();
            Intrinsics.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
            sb2.append(declaringClass.getName());
            sb2.append('.');
            sb2.append(method.getName());
            sb2.append(" was null but response body type was declared as non-null");
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
            InterfaceC18443m interfaceC18443m2 = this.f61375a;
            Result.Companion companion2 = Result.INSTANCE;
            interfaceC18443m2.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(kotlinNullPointerException)));
        }
    }

    /* renamed from: retrofit2.KotlinExtensions$b */
    public static final class C20777b implements InterfaceC20783d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f61376a;

        public C20777b(InterfaceC18443m interfaceC18443m) {
            this.f61376a = interfaceC18443m;
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: a */
        public void mo46662a(InterfaceC20781b call, Throwable t11) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t11, "t");
            InterfaceC18443m interfaceC18443m = this.f61376a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(t11)));
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: b */
        public void mo46663b(InterfaceC20781b call, C20800u response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.m66604f()) {
                this.f61376a.resumeWith(Result.m74317constructorimpl(response.m66600a()));
                return;
            }
            InterfaceC18443m interfaceC18443m = this.f61376a;
            HttpException httpException = new HttpException(response);
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(httpException)));
        }
    }

    /* renamed from: retrofit2.KotlinExtensions$c */
    public static final class C20778c implements InterfaceC20783d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18443m f61377a;

        public C20778c(InterfaceC18443m interfaceC18443m) {
            this.f61377a = interfaceC18443m;
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: a */
        public void mo46662a(InterfaceC20781b call, Throwable t11) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t11, "t");
            InterfaceC18443m interfaceC18443m = this.f61377a;
            Result.Companion companion = Result.INSTANCE;
            interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(t11)));
        }

        @Override // retrofit2.InterfaceC20783d
        /* renamed from: b */
        public void mo46663b(InterfaceC20781b call, C20800u response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            this.f61377a.resumeWith(Result.m74317constructorimpl(response));
        }
    }

    /* renamed from: retrofit2.KotlinExtensions$d */
    public static final class RunnableC20779d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Continuation f61378a;

        /* renamed from: b */
        public final /* synthetic */ Exception f61379b;

        public RunnableC20779d(Continuation continuation, Exception exc) {
            this.f61378a = continuation;
            this.f61379b = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Continuation continuationIntercepted = IntrinsicsKt.intercepted(this.f61378a);
            Exception exc = this.f61379b;
            Result.Companion companion = Result.INSTANCE;
            continuationIntercepted.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(exc)));
        }
    }

    /* renamed from: a */
    public static final Object m66509a(final InterfaceC20781b interfaceC20781b, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                interfaceC20781b.cancel();
            }
        });
        interfaceC20781b.mo66524d0(new C20776a(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: b */
    public static final Object m66510b(final InterfaceC20781b interfaceC20781b, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                interfaceC20781b.cancel();
            }
        });
        interfaceC20781b.mo66524d0(new C20777b(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* renamed from: c */
    public static final Object m66511c(final InterfaceC20781b interfaceC20781b, Continuation continuation) {
        C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: retrofit2.KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                interfaceC20781b.cancel();
            }
        });
        interfaceC20781b.mo66524d0(new C20778c(c18451o));
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m66512d(java.lang.Exception r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r0 = r5 instanceof retrofit2.KotlinExtensions$suspendAndThrow$1
            if (r0 == 0) goto L13
            r0 = r5
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = (retrofit2.KotlinExtensions$suspendAndThrow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            retrofit2.KotlinExtensions$suspendAndThrow$1 r0 = new retrofit2.KotlinExtensions$suspendAndThrow$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L5c
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.L$0 = r4
            r0.label = r3
            kotlinx.coroutines.i0 r5 = kotlinx.coroutines.C18527z0.m59436a()
            kotlin.coroutines.CoroutineContext r2 = r0.getContext()
            retrofit2.KotlinExtensions$d r3 = new retrofit2.KotlinExtensions$d
            r3.<init>(r0, r4)
            r5.mo10332i0(r2, r3)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L59
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)
        L59:
            if (r4 != r1) goto L5c
            return r1
        L5c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: retrofit2.KotlinExtensions.m66512d(java.lang.Exception, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
