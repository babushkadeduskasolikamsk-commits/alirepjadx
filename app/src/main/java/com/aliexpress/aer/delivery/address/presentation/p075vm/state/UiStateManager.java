package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import com.aliexpress.aer.delivery.address.domain.C5388h;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5390j;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.GeoAddress;
import com.aliexpress.aer.delivery.address.presentation.p075vm.C5444b;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5465a;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5467c;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5468d;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5470f;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5472h;
import com.aliexpress.aer.login.user.data.C7039f;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p746xi.InterfaceC23008c;
import p764y.C23082f;
import p782yi.C23226c;
import p782yi.InterfaceC23227d;
import p817zi.InterfaceC23419b;

/* loaded from: classes4.dex */
public final class UiStateManager {

    /* renamed from: n */
    public static final C5464a f18720n = new C5464a(null);

    /* renamed from: a */
    public final InterfaceC23008c f18721a;

    /* renamed from: b */
    public final InterfaceC23227d f18722b;

    /* renamed from: c */
    public final InterfaceC23419b f18723c;

    /* renamed from: d */
    public final InterfaceC5477m f18724d;

    /* renamed from: e */
    public final InterfaceC5477m f18725e;

    /* renamed from: f */
    public final InterfaceC5390j f18726f;

    /* renamed from: g */
    public final C5388h f18727g;

    /* renamed from: h */
    public final MapDeliveryAddressAnalytics f18728h;

    /* renamed from: i */
    public final C5444b f18729i;

    /* renamed from: j */
    public final InterfaceC18369w0 f18730j;

    /* renamed from: k */
    public final InterfaceC18308h1 f18731k;

    /* renamed from: l */
    public InterfaceC5467c.a f18732l;

    /* renamed from: m */
    public boolean f18733m;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {69}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nUiStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,394:1\n49#2:395\n51#2:399\n46#3:396\n51#3:398\n105#4:397\n*S KotlinDebug\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$1\n*L\n68#1:395\n68#1:399\n68#1:396\n68#1:398\n68#1:397\n*E\n"})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1 */
    public static final class C54601 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ UiStateManager f18750a;

            public a(UiStateManager uiStateManager) {
                this.f18750a = uiStateManager;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5472h interfaceC5472h, Continuation continuation) {
                this.f18750a.f18730j.setValue(interfaceC5472h);
                return Unit.INSTANCE;
            }
        }

        public C54601(Continuation<? super C54601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiStateManager.this.new C54601(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                final InterfaceC18308h1 state = UiStateManager.this.f18721a.getState();
                final UiStateManager uiStateManager = UiStateManager.this;
                InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1

                    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2 */
                    public static final class C54562 implements InterfaceC18297e {

                        /* renamed from: a */
                        public final /* synthetic */ InterfaceC18297e f18736a;

                        /* renamed from: b */
                        public final /* synthetic */ UiStateManager f18737b;

                        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                        @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C54562.this.emit(null, this);
                            }
                        }

                        public C54562(InterfaceC18297e interfaceC18297e, UiStateManager uiStateManager) {
                            this.f18736a = interfaceC18297e;
                            this.f18737b = uiStateManager;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.InterfaceC18297e
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1.C54562.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1.C54562.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L47
                            L29:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L31:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.e r6 = r4.f18736a
                                com.aliexpress.aer.delivery.address.presentation.vm.state.d r5 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5468d) r5
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager r5 = r4.f18737b
                                com.aliexpress.aer.delivery.address.presentation.vm.state.h r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager.m22042a(r5)
                                r0.label = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L47
                                return r1
                            L47:
                                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$1$invokeSuspend$$inlined$map$1.C54562.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC18294d
                    /* renamed from: a */
                    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                        Object objMo7947a = state.mo7947a(new C54562(interfaceC18297e, uiStateManager), continuation);
                        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                    }
                };
                a aVar = new a(UiStateManager.this);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54601) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {78}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nUiStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,394:1\n49#2:395\n51#2:399\n46#3:396\n51#3:398\n105#4:397\n*S KotlinDebug\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$2\n*L\n77#1:395\n77#1:399\n77#1:396\n77#1:398\n77#1:397\n*E\n"})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2 */
    public static final class C54612 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ UiStateManager f18751a;

            public a(UiStateManager uiStateManager) {
                this.f18751a = uiStateManager;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5472h interfaceC5472h, Continuation continuation) {
                this.f18751a.f18730j.setValue(interfaceC5472h);
                return Unit.INSTANCE;
            }
        }

        public C54612(Continuation<? super C54612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiStateManager.this.new C54612(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                final InterfaceC18294d interfaceC18294dM58832s = AbstractC18300f.m58832s(UiStateManager.this.f18722b.getState(), 100L);
                final UiStateManager uiStateManager = UiStateManager.this;
                InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1

                    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2 */
                    public static final class C54572 implements InterfaceC18297e {

                        /* renamed from: a */
                        public final /* synthetic */ InterfaceC18297e f18740a;

                        /* renamed from: b */
                        public final /* synthetic */ UiStateManager f18741b;

                        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                        @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C54572.this.emit(null, this);
                            }
                        }

                        public C54572(InterfaceC18297e interfaceC18297e, UiStateManager uiStateManager) {
                            this.f18740a = interfaceC18297e;
                            this.f18741b = uiStateManager;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.InterfaceC18297e
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1.C54572.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1.C54572.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L47
                            L29:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L31:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.e r6 = r4.f18740a
                                yi.c r5 = (p782yi.C23226c) r5
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager r5 = r4.f18741b
                                com.aliexpress.aer.delivery.address.presentation.vm.state.h r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager.m22042a(r5)
                                r0.label = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L47
                                return r1
                            L47:
                                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$2$invokeSuspend$$inlined$map$1.C54572.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC18294d
                    /* renamed from: a */
                    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                        Object objMo7947a = interfaceC18294dM58832s.mo7947a(new C54572(interfaceC18297e, uiStateManager), continuation);
                        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                    }
                };
                a aVar = new a(UiStateManager.this);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54612) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {86}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nUiStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$3\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,394:1\n49#2:395\n51#2:399\n46#3:396\n51#3:398\n105#4:397\n*S KotlinDebug\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$3\n*L\n85#1:395\n85#1:399\n85#1:396\n85#1:398\n85#1:397\n*E\n"})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3 */
    public static final class C54623 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ UiStateManager f18752a;

            public a(UiStateManager uiStateManager) {
                this.f18752a = uiStateManager;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5472h interfaceC5472h, Continuation continuation) {
                this.f18752a.f18730j.setValue(interfaceC5472h);
                return Unit.INSTANCE;
            }
        }

        public C54623(Continuation<? super C54623> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiStateManager.this.new C54623(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                final InterfaceC18308h1 state = UiStateManager.this.f18724d.getState();
                final UiStateManager uiStateManager = UiStateManager.this;
                InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1

                    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2 */
                    public static final class C54582 implements InterfaceC18297e {

                        /* renamed from: a */
                        public final /* synthetic */ InterfaceC18297e f18744a;

                        /* renamed from: b */
                        public final /* synthetic */ UiStateManager f18745b;

                        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                        @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C54582.this.emit(null, this);
                            }
                        }

                        public C54582(InterfaceC18297e interfaceC18297e, UiStateManager uiStateManager) {
                            this.f18744a = interfaceC18297e;
                            this.f18745b = uiStateManager;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.InterfaceC18297e
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1.C54582.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1.C54582.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L47
                            L29:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L31:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.e r6 = r4.f18744a
                                com.aliexpress.aer.delivery.address.presentation.vm.state.RequestState r5 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.RequestState) r5
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager r5 = r4.f18745b
                                com.aliexpress.aer.delivery.address.presentation.vm.state.h r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager.m22042a(r5)
                                r0.label = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L47
                                return r1
                            L47:
                                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$3$invokeSuspend$$inlined$map$1.C54582.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC18294d
                    /* renamed from: a */
                    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                        Object objMo7947a = state.mo7947a(new C54582(interfaceC18297e, uiStateManager), continuation);
                        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                    }
                };
                a aVar = new a(UiStateManager.this);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54623) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {94}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nUiStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$4\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,394:1\n49#2:395\n51#2:399\n46#3:396\n51#3:398\n105#4:397\n*S KotlinDebug\n*F\n+ 1 UiStateManager.kt\ncom/aliexpress/aer/delivery/address/presentation/vm/state/UiStateManager$4\n*L\n93#1:395\n93#1:399\n93#1:396\n93#1:398\n93#1:397\n*E\n"})
    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4 */
    public static final class C54634 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ UiStateManager f18753a;

            public a(UiStateManager uiStateManager) {
                this.f18753a = uiStateManager;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC5472h interfaceC5472h, Continuation continuation) {
                this.f18753a.f18730j.setValue(interfaceC5472h);
                return Unit.INSTANCE;
            }
        }

        public C54634(Continuation<? super C54634> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UiStateManager.this.new C54634(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                final InterfaceC18308h1 state = UiStateManager.this.f18725e.getState();
                final UiStateManager uiStateManager = UiStateManager.this;
                InterfaceC18294d interfaceC18294d = new InterfaceC18294d() { // from class: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1

                    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2 */
                    public static final class C54592 implements InterfaceC18297e {

                        /* renamed from: a */
                        public final /* synthetic */ InterfaceC18297e f18748a;

                        /* renamed from: b */
                        public final /* synthetic */ UiStateManager f18749b;

                        @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                        @DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2", m58029f = "UiStateManager.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                        /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return C54592.this.emit(null, this);
                            }
                        }

                        public C54592(InterfaceC18297e interfaceC18297e, UiStateManager uiStateManager) {
                            this.f18748a = interfaceC18297e;
                            this.f18749b = uiStateManager;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.InterfaceC18297e
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1.C54592.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r6
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1.C54592.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L18:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L47
                            L29:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L31:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.e r6 = r4.f18748a
                                com.aliexpress.aer.delivery.address.presentation.vm.state.RequestState r5 = (com.aliexpress.aer.delivery.address.presentation.p075vm.state.RequestState) r5
                                com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager r5 = r4.f18749b
                                com.aliexpress.aer.delivery.address.presentation.vm.state.h r5 = com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager.m22042a(r5)
                                r0.label = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L47
                                return r1
                            L47:
                                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.presentation.p075vm.state.UiStateManager$4$invokeSuspend$$inlined$map$1.C54592.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC18294d
                    /* renamed from: a */
                    public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                        Object objMo7947a = state.mo7947a(new C54592(interfaceC18297e, uiStateManager), continuation);
                        return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
                    }
                };
                a aVar = new a(UiStateManager.this);
                this.label = 1;
                if (interfaceC18294d.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C54634) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.UiStateManager$a */
    public static final class C5464a {
        public /* synthetic */ C5464a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5464a() {
        }
    }

    public UiStateManager(InterfaceC23008c addressStateSupplier, InterfaceC23227d mapStateSupplier, InterfaceC23419b screenState, InterfaceC5477m savingRequestStateSupplier, InterfaceC5477m updatingRequestStateSupplier, InterfaceC5390j serviceAreaManager, C5388h jvCountryManager, MapDeliveryAddressAnalytics analytics, C5444b localAnalytics, InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(addressStateSupplier, "addressStateSupplier");
        Intrinsics.checkNotNullParameter(mapStateSupplier, "mapStateSupplier");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        Intrinsics.checkNotNullParameter(savingRequestStateSupplier, "savingRequestStateSupplier");
        Intrinsics.checkNotNullParameter(updatingRequestStateSupplier, "updatingRequestStateSupplier");
        Intrinsics.checkNotNullParameter(serviceAreaManager, "serviceAreaManager");
        Intrinsics.checkNotNullParameter(jvCountryManager, "jvCountryManager");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(localAnalytics, "localAnalytics");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f18721a = addressStateSupplier;
        this.f18722b = mapStateSupplier;
        this.f18723c = screenState;
        this.f18724d = savingRequestStateSupplier;
        this.f18725e = updatingRequestStateSupplier;
        this.f18726f = serviceAreaManager;
        this.f18727g = jvCountryManager;
        this.f18728h = analytics;
        this.f18729i = localAnalytics;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new InterfaceC5472h.a(new C5478n(null, true), false, InterfaceC5465a.b.f18755a, false, false, new InterfaceC5467c.a(null, null, null), null));
        this.f18730j = interfaceC18369w0M58842a;
        this.f18731k = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f18733m = true;
        AbstractC18431j.m59116d(coroutineScope, null, null, new C54601(null), 3, null);
        AbstractC18431j.m59116d(coroutineScope, null, null, new C54612(null), 3, null);
        AbstractC18431j.m59116d(coroutineScope, null, null, new C54623(null), 3, null);
        AbstractC18431j.m59116d(coroutineScope, null, null, new C54634(null), 3, null);
    }

    /* renamed from: g */
    public final FieldErrorType m22048g(GeoAddress geoAddress, boolean z11) {
        if (z11) {
            if (geoAddress.getCity() == null && geoAddress.getSettlement() == null) {
                return FieldErrorType.NO_CITY;
            }
            if (geoAddress.getHouse() == null) {
                return FieldErrorType.NO_HOUSE;
            }
            boolean z12 = geoAddress.getRegion() == null && geoAddress.getProvince() == null && geoAddress.getState() == null;
            if (!m22058q(geoAddress) && z12) {
                return FieldErrorType.NO_PROVINCE;
            }
        }
        return null;
    }

    /* renamed from: h */
    public final InterfaceC5472h m22049h() {
        InterfaceC5468d interfaceC5468d = (InterfaceC5468d) this.f18721a.getState().getValue();
        if (!(interfaceC5468d instanceof InterfaceC5468d.c)) {
            if (interfaceC5468d instanceof InterfaceC5468d.b) {
                return m22063v((InterfaceC5468d.b) interfaceC5468d);
            }
            if (interfaceC5468d instanceof InterfaceC5468d.a) {
                return m22050i((InterfaceC5468d.a) interfaceC5468d);
            }
            if (interfaceC5468d instanceof InterfaceC5468d.d) {
                return m22066y((InterfaceC5468d.d) interfaceC5468d);
            }
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC5468d.c cVar = (InterfaceC5468d.c) interfaceC5468d;
        InterfaceC5472h interfaceC5472hM22065x = m22065x(cVar.m22078a());
        Intrinsics.checkNotNull(interfaceC5472hM22065x, "null cannot be cast to non-null type com.aliexpress.aer.delivery.address.presentation.vm.state.MapDeliveryAddressUiState.Default");
        InterfaceC5472h.a aVar = (InterfaceC5472h.a) interfaceC5472hM22065x;
        InterfaceC5467c interfaceC5467cM22085b = aVar.m22085b();
        Intrinsics.checkNotNull(interfaceC5467cM22085b, "null cannot be cast to non-null type com.aliexpress.aer.delivery.address.presentation.vm.state.AddressForm.Content");
        InterfaceC5467c.a aVar2 = (InterfaceC5467c.a) interfaceC5467cM22085b;
        if (this.f18733m) {
            this.f18733m = false;
            this.f18732l = aVar2;
            Pair pairM57998to = TuplesKt.m57998to(MapDeliveryAddressAnalytics.AddressField.ADDRESS, aVar2.m22075a());
            MapDeliveryAddressAnalytics.AddressField addressField = MapDeliveryAddressAnalytics.AddressField.ZIP_CODE;
            C5466b c5466bM22076b = aVar2.m22076b();
            Pair pairM57998to2 = TuplesKt.m57998to(addressField, c5466bM22076b != null ? c5466bM22076b.m22073b() : null);
            MapDeliveryAddressAnalytics.AddressField addressField2 = MapDeliveryAddressAnalytics.AddressField.APARTMENT;
            C5466b c5466bM22076b2 = aVar2.m22076b();
            Map mapMapOf = MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to(addressField2, c5466bM22076b2 != null ? c5466bM22076b2.m22072a() : null));
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapMapOf.size()));
            for (Map.Entry entry : mapMapOf.entrySet()) {
                Object key = entry.getKey();
                CharSequence charSequence = (CharSequence) entry.getValue();
                linkedHashMap.put(key, Boolean.valueOf(!(charSequence == null || charSequence.length() == 0)));
            }
            this.f18729i.m22026c(m22052k(cVar.m22078a().getGeoAddress()), linkedHashMap);
            this.f18728h.mo21940d(cVar.m22078a());
        }
        return aVar;
    }

    /* renamed from: i */
    public final InterfaceC5472h m22050i(InterfaceC5468d.a aVar) {
        return new InterfaceC5472h.a(new C5478n(null, true), true, InterfaceC5465a.b.f18755a, false, m22061t(), InterfaceC5467c.b.f18762a, null);
    }

    /* renamed from: j */
    public final C5466b m22051j(GeoAddress geoAddress, String str, boolean z11) {
        String house;
        C5466b c5466b = new C5466b(geoAddress.getZipCode(), m22067z(geoAddress, z11), str);
        String strM22073b = c5466b.m22073b();
        if ((strM22073b == null || StringsKt.isBlank(strM22073b)) && c5466b.m22074c() == null && c5466b.m22072a() == null && ((house = geoAddress.getHouse()) == null || StringsKt.isBlank(house))) {
            return null;
        }
        return c5466b;
    }

    /* renamed from: k */
    public final String m22052k(GeoAddress geoAddress) {
        String country = geoAddress.getCountry();
        if (country != null) {
            return this.f18727g.m21806a(country);
        }
        return null;
    }

    /* renamed from: l */
    public final InterfaceC5470f m22053l(GeoAddress geoAddress) {
        if (m22059r(geoAddress)) {
            this.f18728h.mo21945i();
            return InterfaceC5470f.b.f18776a;
        }
        if (m22062u(geoAddress)) {
            return InterfaceC5470f.a.f18775a;
        }
        return null;
    }

    /* renamed from: m */
    public final InterfaceC5467c.a m22054m() {
        return this.f18732l;
    }

    /* renamed from: n */
    public InterfaceC18308h1 m22055n() {
        return this.f18731k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o */
    public final boolean m22056o(boolean z11, boolean z12, GeoAddress geoAddress) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        if (!z11) {
            String country = geoAddress.getCountry();
            if (country != null && !StringsKt.isBlank(country)) {
                String strM22052k = m22052k(geoAddress);
                if (!Intrinsics.areEqual(strM22052k, "RU") && !Intrinsics.areEqual(strM22052k, "UZ")) {
                    return true;
                }
                String city = geoAddress.getCity();
                if (city != null && !StringsKt.isBlank(city)) {
                    return true;
                }
            }
            return false;
        }
        String[] strArr = new String[3];
        Iterator it = CollectionsKt.listOf((Object[]) new String[]{geoAddress.getCity(), geoAddress.getSettlement()}).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            if (!(str == null || StringsKt.isBlank(str))) {
                break;
            }
        }
        strArr[0] = next;
        Iterator it2 = CollectionsKt.listOf(geoAddress.getZipCode()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            String str2 = (String) next2;
            if (!(str2 == null || StringsKt.isBlank(str2))) {
                break;
            }
        }
        strArr[1] = next2;
        Iterator it3 = CollectionsKt.listOf(geoAddress.getHouse()).iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            String str3 = (String) next3;
            if (!(str3 == null || StringsKt.isBlank(str3))) {
                break;
            }
        }
        strArr[2] = next3;
        List listMutableListOf = CollectionsKt.mutableListOf(strArr);
        if (!z12) {
            Iterator it4 = CollectionsKt.listOf((Object[]) new String[]{geoAddress.getRegion(), geoAddress.getProvince(), geoAddress.getState()}).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next4 = it4.next();
                String str4 = (String) next4;
                if (!(str4 == null || StringsKt.isBlank(str4))) {
                    obj = next4;
                    break;
                }
            }
            listMutableListOf.add(obj);
        }
        List list = listMutableListOf;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            if (((String) it5.next()) == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p */
    public final boolean m22057p() {
        return ((C23226c) this.f18722b.getState().getValue()).m73581b() >= 18.0f;
    }

    /* renamed from: q */
    public final boolean m22058q(GeoAddress geoAddress) {
        return (geoAddress != null ? geoAddress.getCountry() : null) != null && this.f18726f.mo21802b(geoAddress.getCountry());
    }

    /* renamed from: r */
    public final boolean m22059r(GeoAddress geoAddress) {
        return (geoAddress != null ? geoAddress.getCountry() : null) != null && this.f18726f.mo21801a(geoAddress.getCountry());
    }

    /* renamed from: s */
    public final boolean m22060s(boolean z11, boolean z12, GeoAddress geoAddress) {
        String strM22052k;
        return ((geoAddress != null ? geoAddress.getCountry() : null) == null || (strM22052k = m22052k(geoAddress)) == null || strM22052k.length() == 0 || !m22056o(z11, z12, geoAddress)) ? false : true;
    }

    /* renamed from: t */
    public final boolean m22061t() {
        Object value = this.f18724d.getState().getValue();
        RequestState requestState = RequestState.IN_PROGRESS;
        return value == requestState || this.f18725e.getState().getValue() == requestState;
    }

    /* renamed from: u */
    public final boolean m22062u(GeoAddress geoAddress) {
        if (geoAddress == null) {
            return false;
        }
        String house = geoAddress.getHouse();
        return (house == null || StringsKt.isBlank(house)) && m22057p();
    }

    /* renamed from: v */
    public final InterfaceC5472h m22063v(InterfaceC5468d.b bVar) {
        return new InterfaceC5472h.a(new C5478n(null, true), true, InterfaceC5465a.b.f18755a, false, m22061t(), InterfaceC5467c.c.f18763a, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final String m22064w(GeoAddress geoAddress) {
        List listListOf;
        Object next;
        if (geoAddress.getCity() != null) {
            String[] strArr = new String[3];
            strArr[0] = geoAddress.getCity();
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{geoAddress.getStreet(), geoAddress.getSettlement()}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = (String) next;
                if (!(str == null || StringsKt.isBlank(str))) {
                    break;
                }
            }
            strArr[1] = next;
            strArr[2] = geoAddress.getHouse();
            listListOf = CollectionsKt.listOf((Object[]) strArr);
        } else {
            listListOf = CollectionsKt.listOf((Object[]) new String[]{geoAddress.getCountry(), geoAddress.getStreet()});
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            String str2 = (String) obj;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null);
    }

    /* renamed from: x */
    public final InterfaceC5472h m22065x(Address address) {
        GeoAddress geoAddress = address.getGeoAddress();
        String apartment = address.getApartment();
        boolean zMo26839a = C7039f.f22165a.mo26839a();
        boolean z11 = zMo26839a && m22058q(geoAddress);
        boolean z12 = (geoAddress.getCountry() == null || m22059r(geoAddress) || z11) ? false : true;
        if (geoAddress.getHouse() != null) {
            this.f18728h.mo21946j(geoAddress.getZipCode() != null);
        }
        return new InterfaceC5472h.a(new C5478n(new C5469e(geoAddress.getLocation(), ((C23226c) this.f18722b.getState().getValue()).m73581b(), !this.f18723c.isInitialized()), true), z12, z11 ? InterfaceC5465a.a.f18754a : InterfaceC5465a.b.f18755a, m22060s(zMo26839a, z11, geoAddress), m22061t(), new InterfaceC5467c.a(m22064w(geoAddress), m22048g(geoAddress, zMo26839a), m22051j(geoAddress, apartment, zMo26839a)), m22053l(geoAddress));
    }

    /* renamed from: y */
    public final InterfaceC5472h m22066y(InterfaceC5468d.d dVar) {
        return new InterfaceC5472h.a(new C5478n(null, true), false, InterfaceC5465a.b.f18755a, false, m22061t(), new InterfaceC5467c.a(null, null, null), null);
    }

    /* renamed from: z */
    public final FieldErrorType m22067z(GeoAddress geoAddress, boolean z11) {
        if (z11 && geoAddress.getHouse() != null && geoAddress.getZipCode() == null) {
            return FieldErrorType.NO_ZIP_CODE;
        }
        return null;
    }
}
