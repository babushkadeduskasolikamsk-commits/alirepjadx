package com.aliexpress.aer.reviews.fileUpload.common;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.InterfaceC18219p;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/channels/p;", "Lxm/a;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.fileUpload.common.MediaUploadRepositoryImpl$uploadFile$1", m58029f = "MediaUploadRepository.kt", m58030i = {0, 1}, m58031l = {23, 24}, m58032m = "invokeSuspend", m58033n = {"$this$callbackFlow", "$this$callbackFlow"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class MediaUploadRepositoryImpl$uploadFile$1 extends SuspendLambda implements Function2<InterfaceC18219p, Continuation<? super Unit>, Object> {
    final /* synthetic */ C7250a $media;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MediaUploadRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaUploadRepositoryImpl$uploadFile$1(MediaUploadRepositoryImpl mediaUploadRepositoryImpl, C7250a c7250a, Continuation<? super MediaUploadRepositoryImpl$uploadFile$1> continuation) {
        super(2, continuation);
        this.this$0 = mediaUploadRepositoryImpl;
        this.$media = c7250a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MediaUploadRepositoryImpl$uploadFile$1 mediaUploadRepositoryImpl$uploadFile$1 = new MediaUploadRepositoryImpl$uploadFile$1(this.this$0, this.$media, continuation);
        mediaUploadRepositoryImpl$uploadFile$1.L$0 = obj;
        return mediaUploadRepositoryImpl$uploadFile$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (r14 == r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.channels.p] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.channels.r] */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlinx.coroutines.channels.r] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L2e
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r0 = r13.L$0
            r1 = r0
            kotlinx.coroutines.channels.p r1 = (kotlinx.coroutines.channels.InterfaceC18219p) r1
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            goto L63
        L18:
            r0 = move-exception
            r14 = r0
            goto L81
        L1b:
            r0 = move-exception
            r14 = r0
            goto L70
        L1e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L26:
            java.lang.Object r1 = r13.L$0
            kotlinx.coroutines.channels.p r1 = (kotlinx.coroutines.channels.InterfaceC18219p) r1
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            goto L50
        L2e:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            r1 = r14
            kotlinx.coroutines.channels.p r1 = (kotlinx.coroutines.channels.InterfaceC18219p) r1
            xm.a$b r5 = new xm.a$b     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r11 = 4
            r12 = 0
            r6 = 0
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r10 = 0
            r5.<init>(r6, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r13.L$0 = r1     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r13.label = r3     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            java.lang.Object r14 = r1.mo11151B(r5, r13)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            if (r14 != r0) goto L50
            goto L62
        L50:
            com.aliexpress.aer.reviews.fileUpload.common.MediaUploadRepositoryImpl r14 = r13.this$0     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRepository r14 = com.aliexpress.aer.reviews.fileUpload.common.MediaUploadRepositoryImpl.m27567b(r14)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            com.aliexpress.aer.reviews.fileUpload.common.a r5 = r13.$media     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r13.L$0 = r1     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r13.label = r2     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            java.lang.Object r14 = r14.m27574c(r5, r4, r13)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            if (r14 != r0) goto L63
        L62:
            return r0
        L63:
            xm.a r14 = (p750xm.AbstractC23018a) r14     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
            r1.mo58426f(r14)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1b
        L68:
            kotlinx.coroutines.channels.r r14 = r1.mo58601e()
            kotlinx.coroutines.channels.InterfaceC18221r.a.m58603a(r14, r4, r3, r4)
            goto L7e
        L70:
            xm.a$a r0 = new xm.a$a     // Catch: java.lang.Throwable -> L18
            com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultUserException r2 = new com.aliexpress.aer.reviews.fileUpload.filebroker.UploadResultUserException     // Catch: java.lang.Throwable -> L18
            r2.<init>(r14)     // Catch: java.lang.Throwable -> L18
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L18
            r1.mo58426f(r0)     // Catch: java.lang.Throwable -> L18
            goto L68
        L7e:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L81:
            kotlinx.coroutines.channels.r r0 = r1.mo58601e()
            kotlinx.coroutines.channels.InterfaceC18221r.a.m58603a(r0, r4, r3, r4)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.fileUpload.common.MediaUploadRepositoryImpl$uploadFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18219p interfaceC18219p, Continuation<? super Unit> continuation) {
        return ((MediaUploadRepositoryImpl$uploadFile$1) create(interfaceC18219p, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
