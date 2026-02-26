package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18468s0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p502q.InterfaceC20330q;

@Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/flow/e;", "Lcom/aliexpress/aer/notifications/settings/platform/data/model/SettingEvent;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {64}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationSettingsViewModel$debounceByCode$1 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18294d $this_debounceByCode;
    final /* synthetic */ long $waitMillis;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationSettingsViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {66}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1 */
    public static final class C71781 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC18297e $$this$flow;
        final /* synthetic */ InterfaceC18294d $this_debounceByCode;
        final /* synthetic */ long $waitMillis;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NotificationSettingsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C71781(InterfaceC18294d interfaceC18294d, NotificationSettingsViewModel notificationSettingsViewModel, long j11, InterfaceC18297e interfaceC18297e, Continuation<? super C71781> continuation) {
            super(2, continuation);
            this.$this_debounceByCode = interfaceC18294d;
            this.this$0 = notificationSettingsViewModel;
            this.$waitMillis = j11;
            this.$$this$flow = interfaceC18297e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C71781 c71781 = new C71781(this.$this_debounceByCode, this.this$0, this.$waitMillis, this.$$this$flow, continuation);
            c71781.L$0 = obj;
            return c71781;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                final InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
                final CoroutineContext coroutineContext = interfaceC18448n0.getCoroutineContext();
                InterfaceC18294d interfaceC18294d = this.$this_debounceByCode;
                final NotificationSettingsViewModel notificationSettingsViewModel = this.this$0;
                final long j11 = this.$waitMillis;
                final InterfaceC18297e interfaceC18297e = this.$$this$flow;
                InterfaceC18297e interfaceC18297e2 = new InterfaceC18297e() { // from class: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.debounceByCode.1.1.1

                    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
                    @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW, InterfaceC20330q.FROM_UC_WEBVIEW_E}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
                    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C236601 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
                        final /* synthetic */ InterfaceC18297e $$this$flow;
                        final /* synthetic */ int $code;
                        final /* synthetic */ CoroutineContext $context;
                        final /* synthetic */ SettingEvent $event;
                        final /* synthetic */ long $waitMillis;
                        int label;
                        final /* synthetic */ NotificationSettingsViewModel this$0;

                        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
                        @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {73}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
                        /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C236611 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
                            final /* synthetic */ InterfaceC18297e $$this$flow;
                            final /* synthetic */ int $code;
                            final /* synthetic */ SettingEvent $event;
                            int label;
                            final /* synthetic */ NotificationSettingsViewModel this$0;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C236611(NotificationSettingsViewModel notificationSettingsViewModel, int i11, InterfaceC18297e interfaceC18297e, SettingEvent settingEvent, Continuation<? super C236611> continuation) {
                                super(2, continuation);
                                this.this$0 = notificationSettingsViewModel;
                                this.$code = i11;
                                this.$$this$flow = interfaceC18297e;
                                this.$event = settingEvent;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new C236611(this.this$0, this.$code, this.$$this$flow, this.$event, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i11 = this.label;
                                if (i11 == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    this.this$0.f22565i.remove(Boxing.boxInt(this.$code));
                                    InterfaceC18297e interfaceC18297e = this.$$this$flow;
                                    SettingEvent settingEvent = this.$event;
                                    this.label = 1;
                                    if (interfaceC18297e.emit(settingEvent, this) == coroutine_suspended) {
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
                                return ((C236611) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C236601(long j11, CoroutineContext coroutineContext, NotificationSettingsViewModel notificationSettingsViewModel, int i11, InterfaceC18297e interfaceC18297e, SettingEvent settingEvent, Continuation<? super C236601> continuation) {
                            super(2, continuation);
                            this.$waitMillis = j11;
                            this.$context = coroutineContext;
                            this.this$0 = notificationSettingsViewModel;
                            this.$code = i11;
                            this.$$this$flow = interfaceC18297e;
                            this.$event = settingEvent;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C236601(this.$waitMillis, this.$context, this.this$0, this.$code, this.$$this$flow, this.$event, continuation);
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
                        
                            if (kotlinx.coroutines.AbstractC18380h.m58946g(r10, r3, r9) == r0) goto L15;
                         */
                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                            /*
                                r9 = this;
                                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r1 = r9.label
                                r2 = 2
                                r3 = 1
                                if (r1 == 0) goto L1e
                                if (r1 == r3) goto L1a
                                if (r1 != r2) goto L12
                                kotlin.ResultKt.throwOnFailure(r10)
                                goto L45
                            L12:
                                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r10.<init>(r0)
                                throw r10
                            L1a:
                                kotlin.ResultKt.throwOnFailure(r10)
                                goto L2c
                            L1e:
                                kotlin.ResultKt.throwOnFailure(r10)
                                long r4 = r9.$waitMillis
                                r9.label = r3
                                java.lang.Object r10 = kotlinx.coroutines.DelayKt.m58190b(r4, r9)
                                if (r10 != r0) goto L2c
                                goto L44
                            L2c:
                                kotlin.coroutines.CoroutineContext r10 = r9.$context
                                com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1$1 r3 = new com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1$1$1$1$1
                                com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r4 = r9.this$0
                                int r5 = r9.$code
                                kotlinx.coroutines.flow.e r6 = r9.$$this$flow
                                com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent r7 = r9.$event
                                r8 = 0
                                r3.<init>(r4, r5, r6, r7, r8)
                                r9.label = r2
                                java.lang.Object r10 = kotlinx.coroutines.AbstractC18380h.m58946g(r10, r3, r9)
                                if (r10 != r0) goto L45
                            L44:
                                return r0
                            L45:
                                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                                return r10
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$debounceByCode$1.C71781.AnonymousClass1.C236601.invokeSuspend(java.lang.Object):java.lang.Object");
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                            return ((C236601) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    @Override // kotlinx.coroutines.flow.InterfaceC18297e
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(SettingEvent settingEvent, Continuation continuation) {
                        int subscriptionCode = settingEvent.getSubscriptionCode();
                        InterfaceC18468s0 interfaceC18468s0 = (InterfaceC18468s0) notificationSettingsViewModel.f22565i.get(Boxing.boxInt(subscriptionCode));
                        if (interfaceC18468s0 != null) {
                            InterfaceC18512v1.a.m59396a(interfaceC18468s0, null, 1, null);
                        }
                        notificationSettingsViewModel.f22565i.put(Boxing.boxInt(subscriptionCode), AbstractC18431j.m59114b(interfaceC18448n0, C18527z0.m59436a(), null, new C236601(j11, coroutineContext, notificationSettingsViewModel, subscriptionCode, interfaceC18297e, settingEvent, null), 2, null));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (interfaceC18294d.mo7947a(interfaceC18297e2, this) == coroutine_suspended) {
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
            return ((C71781) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSettingsViewModel$debounceByCode$1(InterfaceC18294d interfaceC18294d, NotificationSettingsViewModel notificationSettingsViewModel, long j11, Continuation<? super NotificationSettingsViewModel$debounceByCode$1> continuation) {
        super(2, continuation);
        this.$this_debounceByCode = interfaceC18294d;
        this.this$0 = notificationSettingsViewModel;
        this.$waitMillis = j11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotificationSettingsViewModel$debounceByCode$1 notificationSettingsViewModel$debounceByCode$1 = new NotificationSettingsViewModel$debounceByCode$1(this.$this_debounceByCode, this.this$0, this.$waitMillis, continuation);
        notificationSettingsViewModel$debounceByCode$1.L$0 = obj;
        return notificationSettingsViewModel$debounceByCode$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            C71781 c71781 = new C71781(this.$this_debounceByCode, this.this$0, this.$waitMillis, (InterfaceC18297e) this.L$0, null);
            this.label = 1;
            if (AbstractC18452o0.m59185f(c71781, this) == coroutine_suspended) {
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
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((NotificationSettingsViewModel$debounceByCode$1) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
