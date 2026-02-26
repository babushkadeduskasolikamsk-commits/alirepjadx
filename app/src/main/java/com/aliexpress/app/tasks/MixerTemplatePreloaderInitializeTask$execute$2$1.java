package com.aliexpress.app.tasks;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import p764y.C23082f;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource;

@Metadata(m57990d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/c;", "<anonymous>", "()Lru/aliexpress/mixer/experimental/data/dataSources/c;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$execute$2$1", m58029f = "MixerTemplatePreloaderInitializeTask.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerTemplatePreloaderInitializeTask$execute$2$1 extends SuspendLambda implements Function1<Continuation<? super C20919c>, Object> {
    final /* synthetic */ OnlineDataSource $dataSource;
    final /* synthetic */ String $path;
    int label;
    final /* synthetic */ MixerTemplatePreloaderInitializeTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerTemplatePreloaderInitializeTask$execute$2$1(MixerTemplatePreloaderInitializeTask mixerTemplatePreloaderInitializeTask, OnlineDataSource onlineDataSource, String str, Continuation<? super MixerTemplatePreloaderInitializeTask$execute$2$1> continuation) {
        super(1, continuation);
        this.this$0 = mixerTemplatePreloaderInitializeTask;
        this.$dataSource = onlineDataSource;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MixerTemplatePreloaderInitializeTask$execute$2$1(this.this$0, this.$dataSource, this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        MixerTemplatePreloaderInitializeTask mixerTemplatePreloaderInitializeTask = this.this$0;
        OnlineDataSource onlineDataSource = this.$dataSource;
        String str = this.$path;
        this.label = 1;
        Object objM29409i = mixerTemplatePreloaderInitializeTask.m29409i(onlineDataSource, str, this);
        return objM29409i == coroutine_suspended ? coroutine_suspended : objM29409i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C20919c> continuation) {
        return ((MixerTemplatePreloaderInitializeTask$execute$2$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
