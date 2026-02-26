package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$load$1", m58029f = "PreloaderDataSource.kt", m58030i = {0, 0}, m58031l = {60}, m58032m = "invokeSuspend", m58033n = {"$this$launch", "$this$withLock_u24default$iv"}, m58034s = {"L$0", "L$1"})
@SourceDebugExtension({"SMAP\nPreloaderDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreloaderDataSource.kt\ncom/aliexpress/aer/core/mixer/experimental/data/datasource/MixerTemplatePreloader$load$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,54:1\n116#2,11:55\n*S KotlinDebug\n*F\n+ 1 PreloaderDataSource.kt\ncom/aliexpress/aer/core/mixer/experimental/data/datasource/MixerTemplatePreloader$load$1\n*L\n45#1:55,11\n*E\n"})
/* loaded from: classes4.dex */
public final class MixerTemplatePreloader$load$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $path;
    final /* synthetic */ Function1<Continuation<? super C20919c>, Object> $request;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MixerTemplatePreloader$load$1(String str, Function1<? super Continuation<? super C20919c>, ? extends Object> function1, Continuation<? super MixerTemplatePreloader$load$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$request = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MixerTemplatePreloader$load$1 mixerTemplatePreloader$load$1 = new MixerTemplatePreloader$load$1(this.$path, this.$request, continuation);
        mixerTemplatePreloader$load$1.L$0 = obj;
        return mixerTemplatePreloader$load$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC18448n0 interfaceC18448n0;
        String str;
        InterfaceC18492a interfaceC18492a;
        Function1<Continuation<? super C20919c>, Object> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            InterfaceC18492a interfaceC18492a2 = MixerTemplatePreloader.f17544b;
            str = this.$path;
            Function1<Continuation<? super C20919c>, Object> function12 = this.$request;
            this.L$0 = interfaceC18448n0;
            this.L$1 = interfaceC18492a2;
            this.L$2 = str;
            this.L$3 = function12;
            this.label = 1;
            if (interfaceC18492a2.mo12825g(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            interfaceC18492a = interfaceC18492a2;
            function1 = function12;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) this.L$3;
            str = (String) this.L$2;
            interfaceC18492a = (InterfaceC18492a) this.L$1;
            interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            MixerTemplatePreloader.f17545c.put(str, AbstractC18431j.m59114b(interfaceC18448n0, C18527z0.m59437b(), null, new MixerTemplatePreloader$load$1$1$1(function1, null), 2, null));
            Unit unit = Unit.INSTANCE;
            interfaceC18492a.mo12826h(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC18492a.mo12826h(null);
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerTemplatePreloader$load$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
