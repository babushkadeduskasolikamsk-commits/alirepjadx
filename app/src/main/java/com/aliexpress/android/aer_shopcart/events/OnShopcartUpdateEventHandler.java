package com.aliexpress.android.aer_shopcart.events;

import com.aliexpress.android.aerShopcartService.AerShopcartService;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import zd0.InterfaceC23395a;

/* loaded from: classes4.dex */
public final class OnShopcartUpdateEventHandler implements InterfaceC23395a {

    /* renamed from: a */
    public final AerShopcartService f23702a;

    /* renamed from: b */
    public final InterfaceC18448n0 f23703b;

    /* renamed from: c */
    public final AbstractC18385i0 f23704c;

    /* renamed from: d */
    public final String f23705d;

    /* renamed from: e */
    public final String f23706e;

    /* renamed from: f */
    public final KClass f23707f;

    /* renamed from: g */
    public final String f23708g;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.events.OnShopcartUpdateEventHandler$onEvent$1", m58029f = "OnShopcartUpdateEventHandler.kt", m58030i = {}, m58031l = {23}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.android.aer_shopcart.events.OnShopcartUpdateEventHandler$onEvent$1 */
    public static final class C76621 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C76621(Continuation<? super C76621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnShopcartUpdateEventHandler.this.new C76621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                AerShopcartService aerShopcartService = OnShopcartUpdateEventHandler.this.f23702a;
                this.label = 1;
                if (aerShopcartService.updateShopcartCount(this) == coroutine_suspended) {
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
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C76621) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OnShopcartUpdateEventHandler(AerShopcartService cartService, InterfaceC18448n0 coroutineScope, AbstractC18385i0 coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(cartService, "cartService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.f23702a = cartService;
        this.f23703b = coroutineScope;
        this.f23704c = coroutineDispatcher;
        this.f23705d = "onShopcartUpdateEvent";
        this.f23706e = "ShopcartScreen_" + getKey();
        this.f23707f = Reflection.getOrCreateKotlinClass(Object.class);
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f23707f;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f23708g;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return this.f23706e;
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f23705d;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC18431j.m59116d(this.f23703b, this.f23704c, null, new C76621(null), 2, null);
    }

    public /* synthetic */ OnShopcartUpdateEventHandler(AerShopcartService aerShopcartService, InterfaceC18448n0 interfaceC18448n0, AbstractC18385i0 abstractC18385i0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aerShopcartService, interfaceC18448n0, (i11 & 4) != 0 ? C18527z0.m59437b() : abstractC18385i0);
    }
}
