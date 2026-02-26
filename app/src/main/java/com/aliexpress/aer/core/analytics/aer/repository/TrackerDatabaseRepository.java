package com.aliexpress.aer.core.analytics.aer.repository;

import com.aliexpress.aer.core.analytics.aer.C4739m;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4738l;
import com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao;
import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p764y.C23082f;
import re.C20770c;
import re.InterfaceC20768a;

/* loaded from: classes.dex */
public final class TrackerDatabaseRepository implements InterfaceC4755b {

    /* renamed from: a */
    public final AerEventDao f17114a;

    /* renamed from: b */
    public final int f17115b;

    /* renamed from: c */
    public final InterfaceC20768a f17116c;

    /* renamed from: d */
    public final InterfaceC4738l f17117d;

    /* renamed from: e */
    public final long f17118e;

    /* renamed from: f */
    public final InterfaceC18492a f17119f;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$1", m58029f = "TrackerDatabaseRepository.kt", m58030i = {}, m58031l = {C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$1 */
    public static final class C47531 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C47531(Continuation<? super C47531> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TrackerDatabaseRepository.this.new C47531(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                TrackerDatabaseRepository trackerDatabaseRepository = TrackerDatabaseRepository.this;
                this.label = 1;
                if (trackerDatabaseRepository.m19877j(this) == coroutine_suspended) {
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
            return ((C47531) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public TrackerDatabaseRepository(AerEventDao aerEventsDao, int i11, InterfaceC20768a entityMapper, InterfaceC4738l analyticsLogger, long j11, InterfaceC18448n0 scope) {
        Intrinsics.checkNotNullParameter(aerEventsDao, "aerEventsDao");
        Intrinsics.checkNotNullParameter(entityMapper, "entityMapper");
        Intrinsics.checkNotNullParameter(analyticsLogger, "analyticsLogger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f17114a = aerEventsDao;
        this.f17115b = i11;
        this.f17116c = entityMapper;
        this.f17117d = analyticsLogger;
        this.f17118e = j11;
        AbstractC18431j.m59116d(scope, null, null, new C47531(null), 3, null);
        this.f17119f = MutexKt.m59323b(false, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19871a(int r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEvents$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEvents$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.sync.a r8 = (kotlinx.coroutines.sync.InterfaceC18492a) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L31
            goto L6a
        L31:
            r9 = move-exception
            goto L7a
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            int r8 = r0.I$0
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.InterfaceC18492a) r2
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r2
            goto L58
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.a r9 = r7.f17119f
            r0.L$0 = r9
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r2 = r9.mo12825g(r5, r0)
            if (r2 != r1) goto L58
            goto L66
        L58:
            com.aliexpress.aer.core.analytics.aer.db.AerEventDao r2 = r7.f17114a     // Catch: java.lang.Throwable -> L76
            int r4 = r7.f17115b     // Catch: java.lang.Throwable -> L76
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L76
            r0.label = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r8 = r2.mo19723d(r4, r8, r0)     // Catch: java.lang.Throwable -> L76
            if (r8 != r1) goto L67
        L66:
            return r1
        L67:
            r6 = r9
            r9 = r8
            r8 = r6
        L6a:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Throwable -> L31
            re.a r0 = r7.f17116c     // Catch: java.lang.Throwable -> L31
            java.util.List r9 = re.AbstractC20769b.m66505a(r0, r9)     // Catch: java.lang.Throwable -> L31
            r8.mo12826h(r5)
            return r9
        L76:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L7a:
            r8.mo12826h(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.mo19871a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19872b(pe.AbstractC20164a r5, kotlin.coroutines.Continuation r6) throws java.lang.Exception {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$saveEvent$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$saveEvent$1 r0 = (com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$saveEvent$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$saveEvent$1 r0 = new com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$saveEvent$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L29
            goto L47
        L29:
            r5 = move-exception
            goto L4a
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            re.a r6 = r4.f17116c     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.core.analytics.aer.db.EventEntity r5 = r6.mo66503a(r5)     // Catch: java.lang.Exception -> L29
            com.aliexpress.aer.core.analytics.aer.db.AerEventDao r6 = r4.f17114a     // Catch: java.lang.Exception -> L29
            r0.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r5 = r6.mo19728i(r5, r0)     // Catch: java.lang.Exception -> L29
            if (r5 != r1) goto L47
            return r1
        L47:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L4a:
            com.aliexpress.aer.core.analytics.aer.l r6 = r4.f17117d
            r6.mo19796e(r5)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.mo19872b(pe.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19873c(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$clearAllEvents$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$clearAllEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$clearAllEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$clearAllEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$clearAllEvents$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.analytics.aer.db.AerEventDao r6 = r4.f17114a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.mo19726g(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.aliexpress.aer.core.analytics.aer.l r0 = r4.f17117d
            r0.mo19793b(r6, r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.mo19873c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba A[LOOP:0: B:33:0x00b4->B:35:0x00ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19874d(java.util.List r13, java.lang.String r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.mo19874d(java.util.List, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b
    /* renamed from: e */
    public InterfaceC18294d mo19875e(int i11) {
        final InterfaceC18294d interfaceC18294dM58786J = AbstractC18300f.m58786J(new TrackerDatabaseRepository$getEventsFlow$1(this, i11, null));
        return AbstractC18300f.m58821j(new InterfaceC18294d() { // from class: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1

            /* renamed from: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2 */
            public static final class C47522 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f17121a;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2", m58029f = "TrackerDatabaseRepository.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C47522.this.emit(null, this);
                    }
                }

                public C47522(InterfaceC18297e interfaceC18297e) {
                    this.f17121a = interfaceC18297e;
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
                        boolean r0 = r6 instanceof com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1.C47522.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2$1 r0 = (com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1.C47522.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2$1 r0 = new com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.e r6 = r4.f17121a
                        r2 = r5
                        java.util.List r2 = (java.util.List) r2
                        java.util.Collection r2 = (java.util.Collection) r2
                        boolean r2 = r2.isEmpty()
                        if (r2 != 0) goto L4a
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$$inlined$filter$1.C47522.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation) {
                Object objMo7947a = interfaceC18294dM58786J.mo7947a(new C47522(interfaceC18297e), continuation);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        }, new TrackerDatabaseRepository$getEventsFlow$3(this, null));
    }

    /* renamed from: i */
    public final void m19876i(Throwable th2) {
        this.f17117d.mo19795d(th2);
    }

    /* renamed from: j */
    public final Object m19877j(Continuation continuation) {
        Object objMo19729j = this.f17114a.mo19729j(EventEntity.State.PROCESSING, EventEntity.State.NEW, continuation);
        return objMo19729j == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo19729j : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m19878k(java.util.List r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$updateStateToNew$1
            if (r0 == 0) goto L14
            r0 = r11
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$updateStateToNew$1 r0 = (com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$updateStateToNew$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$updateStateToNew$1 r0 = new com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$updateStateToNew$1
            r0.<init>(r9, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r5.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r8 = 1
            if (r1 == 0) goto L37
            if (r1 != r8) goto L2f
            java.lang.Object r10 = r5.L$0
            java.util.List r10 = (java.util.List) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto La2
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r11 = new java.util.ArrayList
            r1 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, r1)
            r11.<init>(r2)
            java.util.Iterator r2 = r10.iterator()
        L4b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L63
            java.lang.Object r3 = r2.next()
            pe.a r3 = (pe.AbstractC20164a) r3
            long r3 = r3.getId$core_analytics_release()
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            r11.add(r3)
            goto L4b
        L63:
            com.aliexpress.aer.core.analytics.aer.l r2 = r9.f17117d
            r3 = 0
            r2.mo19792a(r3, r11)
            r2 = 10
            com.aliexpress.aer.core.analytics.aer.db.AerEventDao r1 = r9.f17114a
            java.util.ArrayList r4 = new java.util.ArrayList
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r10, r2)
            r4.<init>(r2)
            java.util.Iterator r10 = r10.iterator()
        L7a:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L92
            java.lang.Object r2 = r10.next()
            pe.a r2 = (pe.AbstractC20164a) r2
            long r2 = r2.getId$core_analytics_release()
            java.lang.Long r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r2)
            r4.add(r2)
            goto L7a
        L92:
            r5.L$0 = r11
            r5.label = r8
            r2 = 0
            r3 = 0
            r6 = 3
            r7 = 0
            java.lang.Object r10 = com.aliexpress.aer.core.analytics.aer.db.AerEventDao.DefaultImpls.m19730a(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto La1
            return r0
        La1:
            r10 = r11
        La2:
            com.aliexpress.aer.core.analytics.aer.l r11 = r9.f17117d
            r11.mo19792a(r8, r10)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository.m19878k(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ TrackerDatabaseRepository(AerEventDao aerEventDao, int i11, InterfaceC20768a interfaceC20768a, InterfaceC4738l interfaceC4738l, long j11, InterfaceC18448n0 interfaceC18448n0, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aerEventDao, i11, (i12 & 4) != 0 ? new C20770c() : interfaceC20768a, (i12 & 8) != 0 ? C4739m.f17068a : interfaceC4738l, j11, interfaceC18448n0);
    }
}
