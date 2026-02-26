package com.fusion.engine;

import com.alibaba.wireless.security.SecExceptionCode;
import com.fusion.engine.network.InterfaceC8648a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import py.C20302a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lpy/a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lpy/a;"}, m57992k = 3, m57993mv = {1, 9, 0})
@DebugMetadata(m58028c = "com.fusion.engine.FusionEngine$getMoleculeAsync$2$3", m58029f = "FusionEngine.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class FusionEngine$getMoleculeAsync$2$3 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C20302a>, Object> {
    final /* synthetic */ String $moleculeUrl;
    int label;
    final /* synthetic */ FusionEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FusionEngine$getMoleculeAsync$2$3(FusionEngine fusionEngine, String str, Continuation<? super FusionEngine$getMoleculeAsync$2$3> continuation) {
        super(2, continuation);
        this.this$0 = fusionEngine;
        this.$moleculeUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FusionEngine$getMoleculeAsync$2$3(this.this$0, this.$moleculeUrl, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC8648a interfaceC8648a = this.this$0.f26652d;
            String str = this.$moleculeUrl;
            this.label = 1;
            obj = interfaceC8648a.mo32755a(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return this.this$0.m32550B(this.$moleculeUrl, (byte[]) obj);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super C20302a> continuation) {
        return ((FusionEngine$getMoleculeAsync$2$3) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
