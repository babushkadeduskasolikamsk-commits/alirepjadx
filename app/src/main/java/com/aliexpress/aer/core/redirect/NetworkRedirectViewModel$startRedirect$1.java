package com.aliexpress.aer.core.redirect;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;
import p745xh.C22991a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$startRedirect$1", m58029f = "NetworkRedirectViewModel.kt", m58030i = {2, 3, 3}, m58031l = {73, 77, 85, 86, 94, 97, 101}, m58032m = "invokeSuspend", m58033n = {"currentUrl", "currentUrl", "processed"}, m58034s = {"L$0", "L$0", "L$1"})
/* loaded from: classes4.dex */
public final class NetworkRedirectViewModel$startRedirect$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $url;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NetworkRedirectViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$startRedirect$1$1", m58029f = "NetworkRedirectViewModel.kt", m58030i = {}, m58031l = {79}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$startRedirect$1$1 */
    public static final class C52441 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C52441(Continuation<? super C52441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C52441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 != 0 && i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (!C22991a.f68269m.m72878M()) {
                this.label = 1;
                if (DelayKt.m58190b(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C52441) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRedirectViewModel$startRedirect$1(NetworkRedirectViewModel networkRedirectViewModel, String str, Continuation<? super NetworkRedirectViewModel$startRedirect$1> continuation) {
        super(2, continuation);
        this.this$0 = networkRedirectViewModel;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkRedirectViewModel$startRedirect$1(this.this$0, this.$url, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f4, code lost:
    
        if (r10.emit(r1, r9) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011c, code lost:
    
        if (r1.emit(r2, r9) != r0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:7:0x001b, B:12:0x002b, B:37:0x00a5, B:26:0x006a, B:30:0x007d, B:32:0x0081, B:34:0x008b, B:38:0x00a9, B:40:0x00b1, B:43:0x00d9, B:15:0x0035, B:16:0x003a, B:25:0x0068, B:22:0x0057), top: B:51:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9 A[Catch: Exception -> 0x0020, TRY_LEAVE, TryCatch #0 {Exception -> 0x0020, blocks: (B:7:0x001b, B:12:0x002b, B:37:0x00a5, B:26:0x006a, B:30:0x007d, B:32:0x0081, B:34:0x008b, B:38:0x00a9, B:40:0x00b1, B:43:0x00d9, B:15:0x0035, B:16:0x003a, B:25:0x0068, B:22:0x0057), top: B:51:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00a1 -> B:13:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.NetworkRedirectViewModel$startRedirect$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NetworkRedirectViewModel$startRedirect$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
