package com.aliexpress.android.aer_shopcart.service;

import android.app.Application;
import androidx.view.C2141c0;
import androidx.view.LiveData;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import nr.C19505a;
import nr.InterfaceC19506b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p473ou.InterfaceC19972b;
import ro.InterfaceC20853a;

@Metadata(m57990d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 42\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\f2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u001bJ\u0010\u0010\u0017\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0017\u0010\u0007J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R*\u00103\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00058V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b2\u0010\u0003\u001a\u0004\b/\u00100\"\u0004\b1\u0010\u001e¨\u00066"}, m57991d2 = {"Lcom/aliexpress/android/aer_shopcart/service/AerShopcartServiceImpl;", "Lcom/aliexpress/android/aerShopcartService/AerShopcartService;", "<init>", "()V", "Lkotlin/Result;", "", "getUpdatedCartItemCount-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUpdatedCartItemCount", "", "", "configMap", "", "processShopCartConfigChanged", "(Ljava/util/Map;)V", "notifyShopcartChanged", "notifyShopcartCountChanged", "Landroid/app/Application;", "p0", UCCore.LEGACY_EVENT_INIT, "(Landroid/app/Application;)V", "Lou/b;", "callback", "updateShopcartCount", "(Lou/b;)V", "Lkotlinx/coroutines/n0;", "coroutineScope", "(Lkotlinx/coroutines/n0;Lou/b;)V", "newValue", "setLocalShopcartCount", "(I)V", "", "addToCartNeedLogin", "()Z", "Z", "Landroidx/lifecycle/c0;", "countLiveData", "Landroidx/lifecycle/c0;", "Lro/a;", "shopcartRepository", "Lro/a;", "Landroidx/lifecycle/LiveData;", "shopcartCount", "Landroidx/lifecycle/LiveData;", "getShopcartCount", "()Landroidx/lifecycle/LiveData;", "i", "getShopCartCache", "()I", "setShopCartCache", "getShopCartCache$annotations", "shopCartCache", "Companion", "a", "module-aer-shopcart_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AerShopcartServiceImpl extends AerShopcartService {

    @NotNull
    private static final String CHECK_LOGIN = "add_cart_check_login";

    @NotNull
    private static final String TAG = "ShoppingCartDIServiceImpl";

    @NotNull
    private static final String nameSpace = "shop_cart_config";
    private boolean addToCartNeedLogin;

    @NotNull
    private final C2141c0 countLiveData;

    @NotNull
    private final LiveData shopcartCount;

    @NotNull
    private final InterfaceC20853a shopcartRepository;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1", m58029f = "AerShopcartServiceImpl.kt", m58030i = {}, m58031l = {85, 95}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1 */
    public static final class C76651 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC19972b $callback;
        int label;

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
        @DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1$1", m58029f = "AerShopcartServiceImpl.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
        /* renamed from: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
            final /* synthetic */ BusinessResult $businessResult;
            final /* synthetic */ InterfaceC19972b $callback;
            final /* synthetic */ int $itemCount;
            int label;
            final /* synthetic */ AerShopcartServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AerShopcartServiceImpl aerShopcartServiceImpl, int i11, InterfaceC19972b interfaceC19972b, BusinessResult businessResult, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aerShopcartServiceImpl;
                this.$itemCount = i11;
                this.$callback = interfaceC19972b;
                this.$businessResult = businessResult;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$itemCount, this.$callback, this.$businessResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.countLiveData.mo10283o(Boxing.boxInt(this.$itemCount));
                InterfaceC19972b interfaceC19972b = this.$callback;
                if (interfaceC19972b != null) {
                    interfaceC19972b.mo29843Z(this.$businessResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C76651(InterfaceC19972b interfaceC19972b, Continuation<? super C76651> continuation) {
            super(2, continuation);
            this.$callback = interfaceC19972b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AerShopcartServiceImpl.this.new C76651(this.$callback, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
        
            if (kotlinx.coroutines.AbstractC18380h.m58946g(r11, r4, r10) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r11)
                goto L7b
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1a:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlin.Result r11 = (kotlin.Result) r11
                java.lang.Object r11 = r11.getValue()
                goto L32
            L24:
                kotlin.ResultKt.throwOnFailure(r11)
                com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl r11 = com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.this
                r10.label = r3
                java.lang.Object r11 = com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.m74274access$getUpdatedCartItemCountIoAF18A(r11, r10)
                if (r11 != r0) goto L32
                goto L7a
            L32:
                boolean r1 = kotlin.Result.m74323isFailureimpl(r11)
                if (r1 == 0) goto L3a
                r1 = 0
                goto L3b
            L3a:
                r1 = r11
            L3b:
                java.lang.Integer r1 = (java.lang.Integer) r1
                r3 = 0
                if (r1 == 0) goto L46
                int r1 = r1.intValue()
                r6 = r1
                goto L47
            L46:
                r6 = 0
            L47:
                com.aliexpress.service.task.task.BusinessResult r8 = new com.aliexpress.service.task.task.BusinessResult
                r1 = 403(0x193, float:5.65E-43)
                r8.<init>(r1)
                r8.mResultCode = r3
                com.aliexpress.framework.api.pojo.ShopcartCountResult r1 = new com.aliexpress.framework.api.pojo.ShopcartCountResult
                r1.<init>()
                boolean r11 = kotlin.Result.m74324isSuccessimpl(r11)
                r1.isSuccess = r11
                r1.count = r6
                r8.setData(r1)
                kotlinx.coroutines.c2 r11 = kotlinx.coroutines.C18527z0.m59438c()
                kotlinx.coroutines.c2 r11 = r11.mo57683w0()
                com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1$1 r4 = new com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$1$1
                com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl r5 = com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.this
                ou.b r7 = r10.$callback
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9)
                r10.label = r2
                java.lang.Object r11 = kotlinx.coroutines.AbstractC18380h.m58946g(r11, r4, r10)
                if (r11 != r0) goto L7b
            L7a:
                return r0
            L7b:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.C76651.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C76651) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl", m58029f = "AerShopcartServiceImpl.kt", m58030i = {}, m58031l = {103}, m58032m = "updateShopcartCount", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$2 */
    public static final class C76662 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C76662(Continuation<? super C76662> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AerShopcartServiceImpl.this.updateShopcartCount(this);
        }
    }

    public AerShopcartServiceImpl() {
        processShopCartConfigChanged(C19505a.m62524b(nameSpace, new InterfaceC19506b() { // from class: com.aliexpress.android.aer_shopcart.service.a
            @Override // nr.InterfaceC19506b
            public final void onConfigUpdate(String str, Map map) {
                this.f23717a.processShopCartConfigChanged(map);
            }
        }));
        C2141c0 c2141c0 = new C2141c0();
        this.countLiveData = c2141c0;
        this.shopcartRepository = new AerShopcartRepositoryImpl(AbstractC4595a.m19235a(C4603d.f16735t.m19289l()));
        this.shopcartCount = c2141c0;
    }

    @Deprecated(message = "use shopcartCount liveData")
    public static /* synthetic */ void getShopCartCache$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: getUpdatedCartItemCount-IoAF18A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m74275getUpdatedCartItemCountIoAF18A(kotlin.coroutines.Continuation<? super kotlin.Result<java.lang.Integer>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$getUpdatedCartItemCount$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$getUpdatedCartItemCount$1 r0 = (com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$getUpdatedCartItemCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$getUpdatedCartItemCount$1 r0 = new com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$getUpdatedCartItemCount$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L2f
            kotlin.Result r5 = (kotlin.Result) r5     // Catch: java.lang.Exception -> L2f
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Exception -> L2f
            goto L47
        L2f:
            r5 = move-exception
            goto L51
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L39:
            kotlin.ResultKt.throwOnFailure(r5)
            ro.a r5 = r4.shopcartRepository     // Catch: java.lang.Exception -> L2f
            r0.label = r3     // Catch: java.lang.Exception -> L2f
            java.lang.Object r5 = r5.mo29087a(r0)     // Catch: java.lang.Exception -> L2f
            if (r5 != r1) goto L47
            return r1
        L47:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Exception -> L2f
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L2f
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)     // Catch: java.lang.Exception -> L2f
            return r5
        L51:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.m74275getUpdatedCartItemCountIoAF18A(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processShopCartConfigChanged(Map<String, String> configMap) {
        if (configMap == null || !configMap.containsKey(CHECK_LOGIN)) {
            return;
        }
        try {
            this.addToCartNeedLogin = Boolean.parseBoolean(configMap.get(CHECK_LOGIN));
        } catch (Exception e11) {
            AbstractC8190i.m30866d(TAG, e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    /* renamed from: addToCartNeedLogin, reason: from getter */
    public boolean getAddToCartNeedLogin() {
        return this.addToCartNeedLogin;
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    public int getShopCartCache() {
        Integer num = (Integer) this.countLiveData.mo3271f();
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    @NotNull
    public LiveData getShopcartCount() {
        return this.shopcartCount;
    }

    @Override // p548r9.AbstractC20694c
    public void init(@Nullable Application p02) {
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    public void notifyShopcartChanged() {
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("ShopCartEvent", 101)));
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    public void notifyShopcartCountChanged() {
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("ChangeShoppingCartCount", 100)));
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    public void setLocalShopcartCount(int newValue) {
        this.countLiveData.mo10281m(Integer.valueOf(newValue));
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    public void setShopCartCache(int i11) {
        this.countLiveData.mo10283o(Integer.valueOf(i11));
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    @Deprecated(message = "Use suspend version")
    public void updateShopcartCount(@Nullable InterfaceC19972b callback) {
        updateShopcartCount(C18457p1.f53675a, callback);
    }

    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    @Deprecated(message = "Use suspend version")
    public void updateShopcartCount(@NotNull InterfaceC18448n0 coroutineScope, @Nullable InterfaceC19972b callback) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        AbstractC18431j.m59116d(coroutineScope, C18527z0.m59437b(), null, new C76651(callback, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.android.aerShopcartService.AerShopcartService
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object updateShopcartCount(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.C76662
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$2 r0 = (com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.C76662) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$2 r0 = new com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl$updateShopcartCount$2
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result r5 = (kotlin.Result) r5
            java.lang.Object r5 = r5.getValue()
            goto L43
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = r4.m74275getUpdatedCartItemCountIoAF18A(r0)
            if (r5 != r1) goto L43
            return r1
        L43:
            boolean r0 = kotlin.Result.m74323isFailureimpl(r5)
            if (r0 == 0) goto L4a
            r5 = 0
        L4a:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L53
            int r5 = r5.intValue()
            goto L54
        L53:
            r5 = 0
        L54:
            r4.setLocalShopcartCount(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl.updateShopcartCount(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
