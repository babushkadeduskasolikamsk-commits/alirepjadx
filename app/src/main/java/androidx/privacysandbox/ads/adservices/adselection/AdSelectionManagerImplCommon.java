package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionManager;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18451o;
import p696w3.C22629a;

/* loaded from: classes3.dex */
public abstract class AdSelectionManagerImplCommon extends AbstractC2458c {

    /* renamed from: b */
    public final AdSelectionManager f8915b;

    public static final class Ext10Impl {

        /* renamed from: a */
        public static final Companion f8916a = new Companion(null);

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object m11486a(android.adservices.adselection.AdSelectionManager r5, androidx.privacysandbox.ads.adservices.adselection.AbstractC2465j r6, kotlin.coroutines.Continuation r7) {
                /*
                    r4 = this;
                    boolean r0 = r7 instanceof androidx.privacysandbox.ads.adservices.adselection.C2453xa603879b
                    if (r0 == 0) goto L13
                    r0 = r7
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 r0 = (androidx.privacysandbox.ads.adservices.adselection.C2453xa603879b) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1 r0 = new androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$getAdSelectionData$1
                    r0.<init>(r4, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r0.label
                    r2 = 1
                    if (r1 == 0) goto L43
                    if (r1 != r2) goto L3b
                    java.lang.Object r5 = r0.L$1
                    android.support.v4.media.AbstractC0272a.m854a(r5)
                    java.lang.Object r5 = r0.L$0
                    androidx.privacysandbox.ads.adservices.adselection.C2461f.m11492a(r5)
                    kotlin.ResultKt.throwOnFailure(r7)
                    android.adservices.adselection.GetAdSelectionDataOutcome r5 = androidx.privacysandbox.ads.adservices.adselection.C2462g.m11493a(r7)
                    androidx.privacysandbox.ads.adservices.adselection.i r6 = new androidx.privacysandbox.ads.adservices.adselection.i
                    r6.<init>(r5)
                    return r6
                L3b:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L43:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.label = r2
                    kotlinx.coroutines.o r5 = new kotlinx.coroutines.o
                    kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
                    r5.<init>(r6, r2)
                    r5.m59156I()
                    r5 = 0
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon.Ext10Impl.Companion.m11486a(android.adservices.adselection.AdSelectionManager, androidx.privacysandbox.ads.adservices.adselection.j, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object m11487b(android.adservices.adselection.AdSelectionManager r5, androidx.privacysandbox.ads.adservices.adselection.AbstractC2466k r6, kotlin.coroutines.Continuation r7) {
                /*
                    r4 = this;
                    boolean r0 = r7 instanceof androidx.privacysandbox.ads.adservices.adselection.C2454x1c76ae90
                    if (r0 == 0) goto L13
                    r0 = r7
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 r0 = (androidx.privacysandbox.ads.adservices.adselection.C2454x1c76ae90) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1 r0 = new androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$persistAdSelectionResult$1
                    r0.<init>(r4, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r0.label
                    r2 = 1
                    if (r1 == 0) goto L43
                    if (r1 != r2) goto L3b
                    java.lang.Object r5 = r0.L$1
                    android.support.v4.media.AbstractC0272a.m854a(r5)
                    java.lang.Object r5 = r0.L$0
                    androidx.privacysandbox.ads.adservices.adselection.C2461f.m11492a(r5)
                    kotlin.ResultKt.throwOnFailure(r7)
                    android.adservices.adselection.AdSelectionOutcome r5 = androidx.privacysandbox.ads.adservices.adselection.C2460e.m11491a(r7)
                    androidx.privacysandbox.ads.adservices.adselection.h r6 = new androidx.privacysandbox.ads.adservices.adselection.h
                    r6.<init>(r5)
                    return r6
                L3b:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L43:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.label = r2
                    kotlinx.coroutines.o r5 = new kotlinx.coroutines.o
                    kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
                    r5.<init>(r6, r2)
                    r5.m59156I()
                    r5 = 0
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon.Ext10Impl.Companion.m11487b(android.adservices.adselection.AdSelectionManager, androidx.privacysandbox.ads.adservices.adselection.k, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /* renamed from: c */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object m11488c(android.adservices.adselection.AdSelectionManager r5, androidx.privacysandbox.ads.adservices.adselection.AbstractC2457b r6, kotlin.coroutines.Continuation r7) {
                /*
                    r4 = this;
                    boolean r0 = r7 instanceof androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1
                    if (r0 == 0) goto L13
                    r0 = r7
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 r0 = (androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1 r0 = new androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion$selectAds$1
                    r0.<init>(r4, r7)
                L18:
                    java.lang.Object r7 = r0.result
                    kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r0.label
                    r2 = 1
                    if (r1 == 0) goto L43
                    if (r1 != r2) goto L3b
                    java.lang.Object r5 = r0.L$1
                    android.support.v4.media.AbstractC0272a.m854a(r5)
                    java.lang.Object r5 = r0.L$0
                    androidx.privacysandbox.ads.adservices.adselection.C2461f.m11492a(r5)
                    kotlin.ResultKt.throwOnFailure(r7)
                    android.adservices.adselection.AdSelectionOutcome r5 = androidx.privacysandbox.ads.adservices.adselection.C2460e.m11491a(r7)
                    androidx.privacysandbox.ads.adservices.adselection.h r6 = new androidx.privacysandbox.ads.adservices.adselection.h
                    r6.<init>(r5)
                    return r6
                L3b:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L43:
                    kotlin.ResultKt.throwOnFailure(r7)
                    r0.L$0 = r5
                    r0.L$1 = r6
                    r0.label = r2
                    kotlinx.coroutines.o r5 = new kotlinx.coroutines.o
                    kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r0)
                    r5.<init>(r6, r2)
                    r5.m59156I()
                    r5 = 0
                    throw r5
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon.Ext10Impl.Companion.m11488c(android.adservices.adselection.AdSelectionManager, androidx.privacysandbox.ads.adservices.adselection.b, kotlin.coroutines.Continuation):java.lang.Object");
            }

            public Companion() {
            }
        }
    }

    /* renamed from: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$a */
    public static final class C2455a {

        /* renamed from: a */
        public static final a f8917a = new a(null);

        /* renamed from: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final Object m11489a(AdSelectionManager adSelectionManager, ReportEventRequest reportEventRequest, Continuation continuation) {
                new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
                throw null;
            }

            /* renamed from: b */
            public final Object m11490b(AdSelectionManager adSelectionManager, AbstractC2468m abstractC2468m, Continuation continuation) {
                new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
                throw null;
            }

            public a() {
            }
        }
    }

    public AdSelectionManagerImplCommon(AdSelectionManager mAdSelectionManager) {
        Intrinsics.checkNotNullParameter(mAdSelectionManager, "mAdSelectionManager");
        this.f8915b = mAdSelectionManager;
    }

    /* renamed from: h */
    public static /* synthetic */ Object m11471h(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AbstractC2465j abstractC2465j, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() >= 10 || c22629a.m72052b() >= 10) {
            return Ext10Impl.f8916a.m11486a(adSelectionManagerImplCommon.f8915b, abstractC2465j, continuation);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    /* renamed from: j */
    public static /* synthetic */ Object m11472j(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AbstractC2466k abstractC2466k, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() >= 10 || c22629a.m72052b() >= 10) {
            return Ext10Impl.f8916a.m11487b(adSelectionManagerImplCommon.f8915b, abstractC2466k, continuation);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    /* renamed from: k */
    public static /* synthetic */ Object m11473k(AdSelectionManagerImplCommon adSelectionManagerImplCommon, ReportEventRequest reportEventRequest, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() < 8 && c22629a.m72052b() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objM11489a = C2455a.f8917a.m11489a(adSelectionManagerImplCommon.f8915b, reportEventRequest, continuation);
        return objM11489a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11489a : Unit.INSTANCE;
    }

    /* renamed from: l */
    public static /* synthetic */ Object m11474l(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AbstractC2467l abstractC2467l, Continuation continuation) {
        new C18451o(IntrinsicsKt.intercepted(continuation), 1).m59156I();
        adSelectionManagerImplCommon.m11485i();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object m11475m(androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon r3, androidx.privacysandbox.ads.adservices.adselection.AbstractC2456a r4, kotlin.coroutines.Continuation r5) {
        /*
            boolean r4 = r5 instanceof androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1
            if (r4 == 0) goto L13
            r4 = r5
            androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1 r4 = (androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.label = r0
            goto L18
        L13:
            androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1 r4 = new androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$selectAds$1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r3 = r4.result
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r4.label
            if (r4 == 0) goto L39
            r5 = 1
            if (r4 != r5) goto L31
            kotlin.ResultKt.throwOnFailure(r3)
            android.adservices.adselection.AdSelectionOutcome r3 = androidx.privacysandbox.ads.adservices.adselection.C2460e.m11491a(r3)
            androidx.privacysandbox.ads.adservices.adselection.h r4 = new androidx.privacysandbox.ads.adservices.adselection.h
            r4.<init>(r3)
            return r4
        L31:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L39:
            kotlin.ResultKt.throwOnFailure(r3)
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon.m11475m(androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon, androidx.privacysandbox.ads.adservices.adselection.a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: n */
    public static /* synthetic */ Object m11476n(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AbstractC2457b abstractC2457b, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() >= 10 || c22629a.m72052b() >= 10) {
            return Ext10Impl.f8916a.m11488c(adSelectionManagerImplCommon.f8915b, abstractC2457b, continuation);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    /* renamed from: o */
    public static /* synthetic */ Object m11477o(AdSelectionManagerImplCommon adSelectionManagerImplCommon, AbstractC2468m abstractC2468m, Continuation continuation) {
        C22629a c22629a = C22629a.f67263a;
        if (c22629a.m72051a() < 8 && c22629a.m72052b() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objM11490b = C2455a.f8917a.m11490b(adSelectionManagerImplCommon.f8915b, abstractC2468m, continuation);
        return objM11490b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM11490b : Unit.INSTANCE;
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: a */
    public Object mo11478a(AbstractC2465j abstractC2465j, Continuation continuation) {
        return m11471h(this, abstractC2465j, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: b */
    public Object mo11479b(AbstractC2466k abstractC2466k, Continuation continuation) {
        return m11472j(this, abstractC2466k, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: c */
    public Object mo11480c(ReportEventRequest reportEventRequest, Continuation continuation) {
        return m11473k(this, reportEventRequest, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: d */
    public Object mo11481d(AbstractC2467l abstractC2467l, Continuation continuation) {
        return m11474l(this, abstractC2467l, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: e */
    public Object mo11482e(AbstractC2456a abstractC2456a, Continuation continuation) {
        return m11475m(this, abstractC2456a, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: f */
    public Object mo11483f(AbstractC2457b abstractC2457b, Continuation continuation) {
        return m11476n(this, abstractC2457b, continuation);
    }

    @Override // androidx.privacysandbox.ads.adservices.adselection.AbstractC2458c
    /* renamed from: g */
    public Object mo11484g(AbstractC2468m abstractC2468m, Continuation continuation) {
        return m11477o(this, abstractC2468m, continuation);
    }

    /* renamed from: i */
    public final AdSelectionManager m11485i() {
        return this.f8915b;
    }
}
