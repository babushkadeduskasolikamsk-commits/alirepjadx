package com.aliexpress.aer.core.redirect;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processLink$2", m58029f = "RedirectHandler.kt", m58030i = {}, m58031l = {113, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AdjustRedirectHandler$processLink$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super String>, Object> {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ AdjustRedirectHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustRedirectHandler$processLink$2(AdjustRedirectHandler adjustRedirectHandler, String str, Continuation<? super AdjustRedirectHandler$processLink$2> continuation) {
        super(2, continuation);
        this.this$0 = adjustRedirectHandler;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdjustRedirectHandler$processLink$2(this.this$0, this.$url, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r5 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = p364kf.C17759a.m57831a()
            if (r5 == 0) goto L37
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler r5 = r4.this$0
            java.lang.String r1 = r4.$url
            r4.label = r3
            java.lang.Object r5 = com.aliexpress.aer.core.redirect.AdjustRedirectHandler.m21333b(r5, r1, r4)
            if (r5 != r0) goto L34
            goto L43
        L34:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        L37:
            com.aliexpress.aer.core.redirect.AdjustRedirectHandler r5 = r4.this$0
            java.lang.String r1 = r4.$url
            r4.label = r2
            java.lang.Object r5 = com.aliexpress.aer.core.redirect.AdjustRedirectHandler.m21334c(r5, r1, r4)
            if (r5 != r0) goto L44
        L43:
            return r0
        L44:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.AdjustRedirectHandler$processLink$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super String> continuation) {
        return ((AdjustRedirectHandler$processLink$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
