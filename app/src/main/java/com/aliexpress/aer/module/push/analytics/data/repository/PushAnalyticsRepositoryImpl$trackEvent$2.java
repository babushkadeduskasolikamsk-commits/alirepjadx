package com.aliexpress.aer.module.push.analytics.data.repository;

import com.aliexpress.aer.module.push.analytics.presentation.model.pojo.MobilePushTrack;
import io.appmetrica.analytics.impl.C16177c9;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Object;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl$trackEvent$2", m58029f = "PushAnalyticsRepositoryImpl.kt", m58030i = {1}, m58031l = {28, 34, C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {"newCountConnect"}, m58034s = {"I$0"})
/* loaded from: classes4.dex */
public final class PushAnalyticsRepositoryImpl$trackEvent$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Object>, Object> {
    final /* synthetic */ int $countConnect;
    final /* synthetic */ List<MobilePushTrack> $mobilePushTrack;
    int I$0;
    int label;
    final /* synthetic */ PushAnalyticsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushAnalyticsRepositoryImpl$trackEvent$2(PushAnalyticsRepositoryImpl pushAnalyticsRepositoryImpl, List<MobilePushTrack> list, int i11, Continuation<? super PushAnalyticsRepositoryImpl$trackEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = pushAnalyticsRepositoryImpl;
        this.$mobilePushTrack = list;
        this.$countConnect = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushAnalyticsRepositoryImpl$trackEvent$2(this.this$0, this.$mobilePushTrack, this.$countConnect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Object> continuation) {
        return invoke2(interfaceC18448n0, (Continuation<Object>) continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r7.m26892i(r2, r1, r6) != r0) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 3
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L27
            if (r1 == r2) goto L21
            if (r1 != r3) goto L19
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L16
            goto L9e
        L16:
            r7 = move-exception
            goto La9
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            int r1 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L16
            goto L8c
        L27:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L16
            goto L44
        L2b:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r7 = r6.this$0     // Catch: java.lang.Throwable -> L16
            com.aliexpress.aer.module.push.analytics.data.PushRealtimeAnalyticsTrackerService r7 = com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl.m26884a(r7)     // Catch: java.lang.Throwable -> L16
            com.aliexpress.aer.module.push.analytics.data.model.pojo.PushRealtimeAnalyticsBody r1 = new com.aliexpress.aer.module.push.analytics.data.model.pojo.PushRealtimeAnalyticsBody     // Catch: java.lang.Throwable -> L16
            java.util.List<com.aliexpress.aer.module.push.analytics.presentation.model.pojo.MobilePushTrack> r5 = r6.$mobilePushTrack     // Catch: java.lang.Throwable -> L16
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L16
            r6.label = r4     // Catch: java.lang.Throwable -> L16
            java.lang.Object r7 = r7.track(r1, r6)     // Catch: java.lang.Throwable -> L16
            if (r7 != r0) goto L44
            goto L98
        L44:
            retrofit2.u r7 = (retrofit2.C20800u) r7     // Catch: java.lang.Throwable -> L16
            int r1 = r7.m66601b()     // Catch: java.lang.Throwable -> L16
            r5 = 200(0xc8, float:2.8E-43)
            if (r1 != r5) goto L6e
            java.lang.String r0 = "PushRealtimeAnalyticsTracker"
            int r7 = r7.m66601b()     // Catch: java.lang.Throwable -> L16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L16
            r1.<init>()     // Catch: java.lang.Throwable -> L16
            java.lang.String r2 = "Request succeed, code = "
            r1.append(r2)     // Catch: java.lang.Throwable -> L16
            r1.append(r7)     // Catch: java.lang.Throwable -> L16
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Throwable -> L16
            int r7 = android.util.Log.i(r0, r7)     // Catch: java.lang.Throwable -> L16
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)     // Catch: java.lang.Throwable -> L16
            return r7
        L6e:
            r5 = 500(0x1f4, float:7.0E-43)
            if (r5 > r1) goto La1
            r5 = 600(0x258, float:8.41E-43)
            if (r1 >= r5) goto La1
            int r1 = r6.$countConnect     // Catch: java.lang.Throwable -> L16
            if (r1 >= r3) goto L99
            int r1 = r1 + r4
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r7 = r6.this$0     // Catch: java.lang.Throwable -> L16
            long r4 = com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl.m26887d(r7, r1)     // Catch: java.lang.Throwable -> L16
            r6.I$0 = r1     // Catch: java.lang.Throwable -> L16
            r6.label = r2     // Catch: java.lang.Throwable -> L16
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.m58190b(r4, r6)     // Catch: java.lang.Throwable -> L16
            if (r7 != r0) goto L8c
            goto L98
        L8c:
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r7 = r6.this$0     // Catch: java.lang.Throwable -> L16
            java.util.List<com.aliexpress.aer.module.push.analytics.presentation.model.pojo.MobilePushTrack> r2 = r6.$mobilePushTrack     // Catch: java.lang.Throwable -> L16
            r6.label = r3     // Catch: java.lang.Throwable -> L16
            java.lang.Object r7 = r7.m26892i(r2, r1, r6)     // Catch: java.lang.Throwable -> L16
            if (r7 != r0) goto L9e
        L98:
            return r0
        L99:
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r0 = r6.this$0     // Catch: java.lang.Throwable -> L16
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl.m26886c(r0, r7)     // Catch: java.lang.Throwable -> L16
        L9e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            return r7
        La1:
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r0 = r6.this$0     // Catch: java.lang.Throwable -> L16
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl.m26886c(r0, r7)     // Catch: java.lang.Throwable -> L16
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L16
            return r7
        La9:
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl r0 = r6.this$0
            com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl.m26885b(r0, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.module.push.analytics.data.repository.PushAnalyticsRepositoryImpl$trackEvent$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(InterfaceC18448n0 interfaceC18448n0, Continuation<Object> continuation) {
        return ((PushAnalyticsRepositoryImpl$trackEvent$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
