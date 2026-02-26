package com.google.firebase.sessions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p369io.encoding.Base64;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p502q.InterfaceC20330q;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", m58029f = "SessionFirelogPublisher.kt", m58030i = {2}, m58031l = {69, InterfaceC20330q.FROM_UC_WEBVIEW, Base64.mimeLineLength}, m58032m = "invokeSuspend", m58033n = {"installationId"}, m58034s = {"L$0"})
/* loaded from: classes5.dex */
public final class SessionFirelogPublisherImpl$logSession$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C12340y $sessionDetails;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ SessionFirelogPublisherImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionFirelogPublisherImpl$logSession$1(SessionFirelogPublisherImpl sessionFirelogPublisherImpl, C12340y c12340y, Continuation<? super SessionFirelogPublisherImpl$logSession$1> continuation) {
        super(2, continuation);
        this.this$0 = sessionFirelogPublisherImpl;
        this.$sessionDetails = c12340y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SessionFirelogPublisherImpl$logSession$1(this.this$0, this.$sessionDetails, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L45
            if (r1 == r4) goto L41
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            java.lang.Object r0 = r8.L$5
            com.google.firebase.sessions.settings.SessionsSettings r0 = (com.google.firebase.sessions.settings.SessionsSettings) r0
            java.lang.Object r1 = r8.L$4
            com.google.firebase.sessions.y r1 = (com.google.firebase.sessions.C12340y) r1
            java.lang.Object r2 = r8.L$3
            com.google.firebase.f r2 = (com.google.firebase.C12096f) r2
            java.lang.Object r3 = r8.L$2
            com.google.firebase.sessions.a0 r3 = (com.google.firebase.sessions.C12287a0) r3
            java.lang.Object r4 = r8.L$1
            com.google.firebase.sessions.SessionFirelogPublisherImpl r4 = (com.google.firebase.sessions.SessionFirelogPublisherImpl) r4
            java.lang.Object r5 = r8.L$0
            com.google.firebase.sessions.InstallationId r5 = (com.google.firebase.sessions.InstallationId) r5
            kotlin.ResultKt.throwOnFailure(r9)
            r7 = r3
            r3 = r0
            r0 = r7
            r7 = r2
            r2 = r1
            r1 = r7
        L32:
            r7 = r4
            goto L9d
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6c
        L41:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L53
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            com.google.firebase.sessions.SessionFirelogPublisherImpl r9 = r8.this$0
            r8.label = r4
            java.lang.Object r9 = com.google.firebase.sessions.SessionFirelogPublisherImpl.m44367f(r9, r8)
            if (r9 != r0) goto L53
            goto L95
        L53:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lb0
            com.google.firebase.sessions.InstallationId$Companion r9 = com.google.firebase.sessions.InstallationId.f36883c
            com.google.firebase.sessions.SessionFirelogPublisherImpl r1 = r8.this$0
            l40.g r1 = com.google.firebase.sessions.SessionFirelogPublisherImpl.m44365d(r1)
            r8.label = r3
            java.lang.Object r9 = r9.m44353a(r1, r8)
            if (r9 != r0) goto L6c
            goto L95
        L6c:
            r5 = r9
            com.google.firebase.sessions.InstallationId r5 = (com.google.firebase.sessions.InstallationId) r5
            com.google.firebase.sessions.SessionFirelogPublisherImpl r4 = r8.this$0
            com.google.firebase.sessions.a0 r3 = com.google.firebase.sessions.C12287a0.f36926a
            com.google.firebase.f r9 = com.google.firebase.sessions.SessionFirelogPublisherImpl.m44364c(r4)
            com.google.firebase.sessions.y r1 = r8.$sessionDetails
            com.google.firebase.sessions.SessionFirelogPublisherImpl r6 = r8.this$0
            com.google.firebase.sessions.settings.SessionsSettings r6 = com.google.firebase.sessions.SessionFirelogPublisherImpl.m44366e(r6)
            com.google.firebase.sessions.api.FirebaseSessionsDependencies r7 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.f36928a
            r8.L$0 = r5
            r8.L$1 = r4
            r8.L$2 = r3
            r8.L$3 = r9
            r8.L$4 = r1
            r8.L$5 = r6
            r8.label = r2
            java.lang.Object r2 = r7.m44411c(r8)
            if (r2 != r0) goto L96
        L95:
            return r0
        L96:
            r0 = r1
            r1 = r9
            r9 = r2
            r2 = r0
            r0 = r3
            r3 = r6
            goto L32
        L9d:
            r4 = r9
            java.util.Map r4 = (java.util.Map) r4
            r9 = r5
            java.lang.String r5 = r9.m44352b()
            java.lang.String r6 = r9.m44351a()
            com.google.firebase.sessions.z r9 = r0.m44404a(r1, r2, r3, r4, r5, r6)
            com.google.firebase.sessions.SessionFirelogPublisherImpl.m44363b(r7, r9)
        Lb0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
        return ((SessionFirelogPublisherImpl$logSession$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
