package com.aliexpress.aer.debug.mixerAbTests;

import com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p764y.C23082f;
import si.InterfaceC21547a;

/* loaded from: classes4.dex */
public final class MixerAbTestsRepositoryImpl implements InterfaceC5323a0 {

    /* renamed from: a */
    public final InterfaceC21547a f18399a;

    /* renamed from: b */
    public Map f18400b;

    /* renamed from: c */
    public Map f18401c;

    public MixerAbTestsRepositoryImpl(InterfaceC21547a database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f18399a = database;
        this.f18400b = new LinkedHashMap();
        this.f18401c = new LinkedHashMap();
    }

    /* renamed from: p */
    public static final Unit m21679p(MixerAbTestsRepositoryImpl mixerAbTestsRepositoryImpl, MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mixerAbTestsRepositoryImpl.f18400b.put(it.getAlias(), it);
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final Unit m21680q(MixerAbTestsRepositoryImpl mixerAbTestsRepositoryImpl, MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setPredefined(true);
        mixerAbTestsRepositoryImpl.f18401c.put(it.getAlias(), it);
        MixerAbTest mixerAbTest = (MixerAbTest) mixerAbTestsRepositoryImpl.f18400b.get(it.getAlias());
        if (mixerAbTest != null) {
            mixerAbTest.setVariants(it.getVariants());
        }
        return Unit.INSTANCE;
    }

    /* renamed from: r */
    public static final boolean m21681r(MixerAbTestsRepositoryImpl mixerAbTestsRepositoryImpl, MixerAbTest it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !mixerAbTestsRepositoryImpl.f18400b.containsKey(it.getAlias());
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: a */
    public Object mo21682a(Continuation continuation) {
        final InterfaceC18294d all = this.f18399a.getAll();
        return new InterfaceC18294d() { // from class: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1

            /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2 */
            public static final class C53212 implements InterfaceC18297e {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC18297e f18404a;

                /* renamed from: b */
                public final /* synthetic */ MixerAbTestsRepositoryImpl f18405b;

                @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
                @DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2", m58029f = "MixerAbTestsRepositoryImpl.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "emit", m58033n = {}, m58034s = {})
                /* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C53212.this.emit(null, this);
                    }
                }

                public C53212(InterfaceC18297e interfaceC18297e, MixerAbTestsRepositoryImpl mixerAbTestsRepositoryImpl) {
                    this.f18404a = interfaceC18297e;
                    this.f18405b = mixerAbTestsRepositoryImpl;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.InterfaceC18297e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1.C53212.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2$1 r0 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1.C53212.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2$1 r0 = new com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L7f
                    L29:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L31:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.flow.e r9 = r7.f18404a
                        java.util.List r8 = (java.util.List) r8
                        java.lang.Iterable r8 = (java.lang.Iterable) r8
                        java.util.Iterator r2 = r8.iterator()
                    L3e:
                        boolean r4 = r2.hasNext()
                        if (r4 == 0) goto L76
                        java.lang.Object r4 = r2.next()
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTest r4 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTest) r4
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl r5 = r7.f18405b
                        java.util.Map r5 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.m21677l(r5)
                        java.lang.String r6 = r4.getAlias()
                        java.lang.Object r5 = r5.get(r6)
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTest r5 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTest) r5
                        if (r5 == 0) goto L68
                        java.lang.String[] r5 = r5.getVariants()
                        if (r5 == 0) goto L68
                        r4.setVariants(r5)
                        r4.setPredefined(r3)
                    L68:
                        com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl r5 = r7.f18405b
                        java.util.Map r5 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.m21676k(r5)
                        java.lang.String r6 = r4.getAlias()
                        r5.put(r6, r4)
                        goto L3e
                    L76:
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r8, r0)
                        if (r8 != r1) goto L7f
                        return r1
                    L7f:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$getAll$$inlined$map$1.C53212.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18294d
            /* renamed from: a */
            public Object mo7947a(InterfaceC18297e interfaceC18297e, Continuation continuation2) {
                Object objMo7947a = all.mo7947a(new C53212(interfaceC18297e, this), continuation2);
                return objMo7947a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo7947a : Unit.INSTANCE;
            }
        };
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: b */
    public Object mo21683b(String str, Continuation continuation) {
        if (this.f18400b.containsKey(str)) {
            return Unit.INSTANCE;
        }
        Object objMo21688g = mo21688g(new MixerAbTest(str, null, 0, false, 14, null), continuation);
        return objMo21688g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo21688g : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (m21690o(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21684c(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$clearAbTests$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$clearAbTests$1 r0 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$clearAbTests$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$clearAbTests$1 r0 = new com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$clearAbTests$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L54
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.Map r6 = r5.f18400b
            r6.clear()
            si.a r6 = r5.f18399a
            r0.label = r4
            java.lang.Object r6 = r6.mo21713b(r0)
            if (r6 != r1) goto L4b
            goto L53
        L4b:
            r0.label = r3
            java.lang.Object r6 = r5.m21690o(r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.mo21684c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: d */
    public Object mo21685d(String str, boolean z11, Continuation continuation) {
        String str2;
        Object objMo21716e;
        Map map = this.f18400b;
        Object obj = map.get(str);
        if (obj == null) {
            str2 = str;
            MixerAbTest mixerAbTest = new MixerAbTest(str2, null, 0, false, 14, null);
            map.put(str2, mixerAbTest);
            obj = mixerAbTest;
        } else {
            str2 = str;
        }
        map.put(str2, MixerAbTest.copy$default((MixerAbTest) obj, null, null, 0, z11, 7, null));
        MixerAbTest mixerAbTest2 = (MixerAbTest) this.f18400b.get(str2);
        return (mixerAbTest2 == null || (objMo21716e = this.f18399a.mo21716e(mixerAbTest2, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objMo21716e;
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: e */
    public Object mo21686e(String str, Continuation continuation) {
        return this.f18400b.get(str);
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: f */
    public Object mo21687f(String str, Continuation continuation) {
        Object objMo21715d;
        if (this.f18401c.get(str) != null) {
            return Unit.INSTANCE;
        }
        MixerAbTest mixerAbTest = (MixerAbTest) this.f18400b.remove(str);
        return (mixerAbTest == null || (objMo21715d = this.f18399a.mo21715d(mixerAbTest, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objMo21715d;
    }

    @Override // com.aliexpress.aer.debug.mixerAbTests.InterfaceC5323a0
    /* renamed from: g */
    public Object mo21688g(MixerAbTest mixerAbTest, Continuation continuation) {
        this.f18400b.put(mixerAbTest.getAlias(), mixerAbTest);
        Object objMo21716e = this.f18399a.mo21716e(mixerAbTest, continuation);
        return objMo21716e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo21716e : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0075, code lost:
    
        if (m21690o(r0) == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m21689n(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initJoin$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initJoin$1 r0 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initJoin$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initJoin$1 r0 = new com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initJoin$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L78
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L38
            goto L48
        L38:
            r7 = move-exception
            goto L64
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            si.a r7 = r6.f18399a     // Catch: java.lang.Throwable -> L38
            r0.label = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r7 = r7.mo21712a(r0)     // Catch: java.lang.Throwable -> L38
            if (r7 != r1) goto L48
            goto L77
        L48:
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch: java.lang.Throwable -> L38
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L38
        L4e:
            boolean r2 = r7.hasNext()     // Catch: java.lang.Throwable -> L38
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r7.next()     // Catch: java.lang.Throwable -> L38
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTest r2 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTest) r2     // Catch: java.lang.Throwable -> L38
            java.util.Map r4 = r6.f18400b     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = r2.getAlias()     // Catch: java.lang.Throwable -> L38
            r4.put(r5, r2)     // Catch: java.lang.Throwable -> L38
            goto L4e
        L64:
            java.lang.Class<com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl> r2 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r4 = "Crash on fetch from DB"
            android.util.Log.e(r2, r4, r7)
        L6f:
            r0.label = r3
            java.lang.Object r7 = r6.m21690o(r0)
            if (r7 != r1) goto L78
        L77:
            return r1
        L78:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.m21689n(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21690o(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initPredefined$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initPredefined$1 r0 = (com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initPredefined$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initPredefined$1 r0 = new com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl$initPredefined$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L6e
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.debug.mixerAbTests.g0 r5 = com.aliexpress.aer.debug.mixerAbTests.C5338g0.f18428a
            java.util.Set r5 = r5.m21725b()
            kotlin.sequences.Sequence r5 = kotlin.collections.CollectionsKt.asSequence(r5)
            com.aliexpress.aer.debug.mixerAbTests.b0 r2 = new com.aliexpress.aer.debug.mixerAbTests.b0
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.onEach(r5, r2)
            com.aliexpress.aer.debug.mixerAbTests.c0 r2 = new com.aliexpress.aer.debug.mixerAbTests.c0
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.filter(r5, r2)
            com.aliexpress.aer.debug.mixerAbTests.d0 r2 = new com.aliexpress.aer.debug.mixerAbTests.d0
            r2.<init>()
            kotlin.sequences.Sequence r5 = kotlin.sequences.SequencesKt.onEach(r5, r2)
            java.util.List r5 = kotlin.sequences.SequencesKt.toList(r5)
            si.a r2 = r4.f18399a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r2.mo21714c(r5, r0)
            if (r5 != r1) goto L6e
            return r1
        L6e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTestsRepositoryImpl.m21690o(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ MixerAbTestsRepositoryImpl(InterfaceC21547a interfaceC21547a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? MixerAbTestDb.INSTANCE.m21695a().mo21694g0() : interfaceC21547a);
    }
}
