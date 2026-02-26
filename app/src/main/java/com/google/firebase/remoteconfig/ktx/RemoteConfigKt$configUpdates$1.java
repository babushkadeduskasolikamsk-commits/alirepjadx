package com.google.firebase.remoteconfig.ktx;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.firebase.remoteconfig.AbstractC12240b;
import com.google.firebase.remoteconfig.C12254k;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.InterfaceC12241c;
import com.google.firebase.remoteconfig.InterfaceC12242d;
import com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.channels.AbstractC18215l;
import kotlinx.coroutines.channels.InterfaceC18219p;
import kotlinx.coroutines.channels.ProduceKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/channels/p;", "Lcom/google/firebase/remoteconfig/b;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/p;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
@DebugMetadata(m58028c = "com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1", m58029f = "RemoteConfig.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes5.dex */
final class RemoteConfigKt$configUpdates$1 extends SuspendLambda implements Function2<InterfaceC18219p, Continuation<? super Unit>, Object> {
    final /* synthetic */ C12254k $this_configUpdates;
    private /* synthetic */ Object L$0;
    int label;

    /* renamed from: com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1$a */
    public static final class C12256a implements InterfaceC12241c {

        /* renamed from: a */
        public final /* synthetic */ C12254k f36852a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC18219p f36853b;

        public C12256a(C12254k c12254k, InterfaceC18219p interfaceC18219p) {
            this.f36852a = c12254k;
            this.f36853b = interfaceC18219p;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public static final void m44302d(InterfaceC18219p $this$callbackFlow, AbstractC12240b configUpdate) {
            Intrinsics.checkNotNullParameter($this$callbackFlow, "$$this$callbackFlow");
            Intrinsics.checkNotNullParameter(configUpdate, "$configUpdate");
            AbstractC18215l.m58596w($this$callbackFlow, configUpdate);
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: a */
        public void mo44138a(final AbstractC12240b configUpdate) {
            Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
            C12254k c12254k = this.f36852a;
            final InterfaceC18219p interfaceC18219p = this.f36853b;
            c12254k.m44297v(new Runnable() { // from class: com.google.firebase.remoteconfig.ktx.a
                @Override // java.lang.Runnable
                public final void run() {
                    RemoteConfigKt$configUpdates$1.C12256a.m44302d(interfaceC18219p, configUpdate);
                }
            });
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: b */
        public void mo44139b(FirebaseRemoteConfigException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            AbstractC18452o0.m59182c(this.f36853b, "Error listening for config updates.", error);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteConfigKt$configUpdates$1(C12254k c12254k, Continuation<? super RemoteConfigKt$configUpdates$1> continuation) {
        super(2, continuation);
        this.$this_configUpdates = c12254k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RemoteConfigKt$configUpdates$1 remoteConfigKt$configUpdates$1 = new RemoteConfigKt$configUpdates$1(this.$this_configUpdates, continuation);
        remoteConfigKt$configUpdates$1.L$0 = obj;
        return remoteConfigKt$configUpdates$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18219p interfaceC18219p = (InterfaceC18219p) this.L$0;
            C12254k c12254k = this.$this_configUpdates;
            final InterfaceC12242d interfaceC12242dM44286h = c12254k.m44286h(new C12256a(c12254k, interfaceC18219p));
            Intrinsics.checkNotNullExpressionValue(interfaceC12242dM44286h, "FirebaseRemoteConfig.con…      }\n        }\n      )");
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.google.firebase.remoteconfig.ktx.RemoteConfigKt$configUpdates$1.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    interfaceC12242dM44286h.remove();
                }
            };
            this.label = 1;
            if (ProduceKt.m58525a(interfaceC18219p, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull InterfaceC18219p interfaceC18219p, @Nullable Continuation<? super Unit> continuation) {
        return ((RemoteConfigKt$configUpdates$1) create(interfaceC18219p, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
