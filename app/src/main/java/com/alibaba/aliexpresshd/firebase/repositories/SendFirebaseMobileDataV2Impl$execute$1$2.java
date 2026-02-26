package com.alibaba.aliexpresshd.firebase.repositories;

import com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p364kf.C17759a;
import p709wh.AbstractC22757b;
import p745xh.C22991a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl$execute$1$2", m58029f = "SendFirebaseMobileDataV2Impl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nSendFirebaseMobileDataV2Impl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendFirebaseMobileDataV2Impl.kt\ncom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$execute$1$2\n+ 2 JsonDecoding.kt\ncom/aliexpress/aer/core/remote/config/core/json/kotlinx/JsonDecodingKt\n+ 3 SendFirebaseMobileDataV2Impl.kt\ncom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl\n*L\n1#1,131:1\n22#2:132\n75#3:133\n75#3:134\n*S KotlinDebug\n*F\n+ 1 SendFirebaseMobileDataV2Impl.kt\ncom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$execute$1$2\n*L\n41#1:132\n44#1:133\n46#1:134\n*E\n"})
/* loaded from: classes4.dex */
public final class SendFirebaseMobileDataV2Impl$execute$1$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $calledOnAppOpen;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SendFirebaseMobileDataV2Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SendFirebaseMobileDataV2Impl$execute$1$2(SendFirebaseMobileDataV2Impl sendFirebaseMobileDataV2Impl, boolean z11, Continuation<? super SendFirebaseMobileDataV2Impl$execute$1$2> continuation) {
        super(2, continuation);
        this.this$0 = sendFirebaseMobileDataV2Impl;
        this.$calledOnAppOpen = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SendFirebaseMobileDataV2Impl$execute$1$2 sendFirebaseMobileDataV2Impl$execute$1$2 = new SendFirebaseMobileDataV2Impl$execute$1$2(this.this$0, this.$calledOnAppOpen, continuation);
        sendFirebaseMobileDataV2Impl$execute$1$2.L$0 = obj;
        return sendFirebaseMobileDataV2Impl$execute$1$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM74317constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl((SendFirebaseMobileDataV2Impl.FirebaseDataSendSettings) AbstractC22757b.m72411b(C22991a.f68269m, "fb_data_send_settings", SendFirebaseMobileDataV2Impl.FirebaseDataSendSettings.INSTANCE.serializer()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        SendFirebaseMobileDataV2Impl.FirebaseDataSendSettings firebaseDataSendSettingsM17515h = (SendFirebaseMobileDataV2Impl.FirebaseDataSendSettings) objM74317constructorimpl;
        if (firebaseDataSendSettingsM17515h == null) {
            firebaseDataSendSettingsM17515h = this.this$0.m17515h();
        }
        this.this$0.m17516i(MobileStateV2Worker.class, "mobile-state", firebaseDataSendSettingsM17515h.getState());
        if (this.$calledOnAppOpen && !C17759a.m57830Z()) {
            this.this$0.m17516i(SaveLastOpenV2Worker.class, "save-last-open", firebaseDataSendSettingsM17515h.getLastOpen());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SendFirebaseMobileDataV2Impl$execute$1$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
