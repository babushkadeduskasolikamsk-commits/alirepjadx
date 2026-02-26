package ru.aliexpress.buyer.core.p566ug.affiliate;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter;
import ru.aliexpress.buyer.core.p566ug.affiliate.repo.InterfaceC20894a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import td0.InterfaceC21846b;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

/* loaded from: classes3.dex */
public final class AffiliateTrafficReporter {

    /* renamed from: e */
    public static final C20881a f61933e = new C20881a(null);

    /* renamed from: a */
    public final InterfaceC20894a f61934a;

    /* renamed from: b */
    public final InterfaceC21846b f61935b;

    /* renamed from: c */
    public final InterfaceC18448n0 f61936c;

    /* renamed from: d */
    public final InterfaceC22502c f61937d;

    @Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0083\b\u0018\u0000 %2\u00020\u0001:\u0002\u001d%BK\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 ¨\u0006&"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter$AffiliateLinkConditions;", "", "", "seen0", "", "", "schemes", OConstant.SYSKEY_PROBE_HOSTS, "queryParameters", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "k", "(Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter$AffiliateLinkConditions;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "j", "()Ljava/util/List;", "b", "h", "c", "i", "Companion", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    /* loaded from: classes6.dex */
    public static final /* data */ class AffiliateLinkConditions {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: d */
        public static final Lazy[] f61938d;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List schemes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List hosts;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List queryParameters;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter$AffiliateLinkConditions$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter$AffiliateLinkConditions;", "serializer", "()Lqa0/b;", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C20880a.f61942a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$AffiliateLinkConditions$a */
        public /* synthetic */ class C20880a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C20880a f61942a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C20880a c20880a = new C20880a();
                f61942a = c20880a;
                C22109g2 c22109g2 = new C22109g2("ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter.AffiliateLinkConditions", c20880a, 3);
                c22109g2.m70506o("schemes", false);
                c22109g2.m70506o(OConstant.SYSKEY_PROBE_HOSTS, false);
                c22109g2.m70506o("queryParameters", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AffiliateLinkConditions deserialize(InterfaceC21831e decoder) {
                int i11;
                List list;
                List list2;
                List list3;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                Lazy[] lazyArr = AffiliateLinkConditions.f61938d;
                List list4 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    List list5 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), null);
                    List list6 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), null);
                    list3 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, (InterfaceC20416a) lazyArr[2].getValue(), null);
                    list = list5;
                    list2 = list6;
                    i11 = 7;
                } else {
                    List list7 = null;
                    List list8 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            list4 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), list4);
                            i12 |= 1;
                        } else if (iMo60093w == 1) {
                            list7 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), list7);
                            i12 |= 2;
                        } else {
                            if (iMo60093w != 2) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            list8 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, (InterfaceC20416a) lazyArr[2].getValue(), list8);
                            i12 |= 4;
                        }
                    }
                    i11 = i12;
                    list = list4;
                    list2 = list7;
                    list3 = list8;
                }
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new AffiliateLinkConditions(i11, list, list2, list3, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, AffiliateLinkConditions value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                AffiliateLinkConditions.m66850k(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                Lazy[] lazyArr = AffiliateLinkConditions.f61938d;
                return new InterfaceC20417b[]{lazyArr[0].getValue(), lazyArr[1].getValue(), lazyArr[2].getValue()};
            }

            @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
            public final InterfaceC21492f getDescriptor() {
                return descriptor;
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] typeParametersSerializers() {
                return InterfaceC22137m0.a.m70582a(this);
            }
        }

        static {
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
            f61938d = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.buyer.core.ug.affiliate.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AffiliateTrafficReporter.AffiliateLinkConditions.m66846d();
                }
            }), LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.buyer.core.ug.affiliate.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AffiliateTrafficReporter.AffiliateLinkConditions.m66847e();
                }
            }), LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.buyer.core.ug.affiliate.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AffiliateTrafficReporter.AffiliateLinkConditions.m66848f();
                }
            })};
        }

        public /* synthetic */ AffiliateLinkConditions(int i11, List list, List list2, List list3, AbstractC22159q2 abstractC22159q2) {
            if (7 != (i11 & 7)) {
                AbstractC22084b2.m70440a(i11, 7, C20880a.f61942a.getDescriptor());
            }
            this.schemes = list;
            this.hosts = list2;
            this.queryParameters = list3;
        }

        /* renamed from: d */
        public static final /* synthetic */ InterfaceC20417b m66846d() {
            return new C22101f(C22180v2.f65818a);
        }

        /* renamed from: e */
        public static final /* synthetic */ InterfaceC20417b m66847e() {
            return new C22101f(C22180v2.f65818a);
        }

        /* renamed from: f */
        public static final /* synthetic */ InterfaceC20417b m66848f() {
            return new C22101f(C22180v2.f65818a);
        }

        /* renamed from: k */
        public static final /* synthetic */ void m66850k(AffiliateLinkConditions self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            Lazy[] lazyArr = f61938d;
            output.mo69755k(serialDesc, 0, (InterfaceC20427l) lazyArr[0].getValue(), self.schemes);
            output.mo69755k(serialDesc, 1, (InterfaceC20427l) lazyArr[1].getValue(), self.hosts);
            output.mo69755k(serialDesc, 2, (InterfaceC20427l) lazyArr[2].getValue(), self.queryParameters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AffiliateLinkConditions)) {
                return false;
            }
            AffiliateLinkConditions affiliateLinkConditions = (AffiliateLinkConditions) other;
            return Intrinsics.areEqual(this.schemes, affiliateLinkConditions.schemes) && Intrinsics.areEqual(this.hosts, affiliateLinkConditions.hosts) && Intrinsics.areEqual(this.queryParameters, affiliateLinkConditions.queryParameters);
        }

        /* renamed from: h, reason: from getter */
        public final List getHosts() {
            return this.hosts;
        }

        public int hashCode() {
            return (((this.schemes.hashCode() * 31) + this.hosts.hashCode()) * 31) + this.queryParameters.hashCode();
        }

        /* renamed from: i, reason: from getter */
        public final List getQueryParameters() {
            return this.queryParameters;
        }

        /* renamed from: j, reason: from getter */
        public final List getSchemes() {
            return this.schemes;
        }

        public String toString() {
            return "AffiliateLinkConditions(schemes=" + this.schemes + ", hosts=" + this.hosts + ", queryParameters=" + this.queryParameters + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/AffiliateTrafficReporter$InternalAffiliateLinkException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes6.dex */
    public static final class InternalAffiliateLinkException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InternalAffiliateLinkException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$a */
    public static final class C20881a {
        public /* synthetic */ C20881a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C20881a() {
        }
    }

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$b */
    public static final class C20882b implements InterfaceC22501b {

        /* renamed from: a */
        public final /* synthetic */ String f61943a;

        public C20882b(String str) {
            this.f61943a = str;
        }

        @Override // p676vh.InterfaceC22501b
        /* renamed from: a */
        public final Object mo21435a(InterfaceC22506g DynamicConfigEntryRequest) {
            Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
            return AbstractC22757b.m72411b(DynamicConfigEntryRequest, this.f61943a, AffiliateLinkConditions.INSTANCE.serializer());
        }
    }

    public AffiliateTrafficReporter(InterfaceC20894a repository, InterfaceC21846b errorLogger, InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(errorLogger, "errorLogger");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f61934a = repository;
        this.f61935b = errorLogger;
        this.f61936c = coroutineScope;
        this.f61937d = C22991a.f68269m.mo71811a(new InterfaceC22504e.a("affiliate_link_conditions", null, new C20882b("affiliate_link_conditions")));
    }

    /* renamed from: h */
    public static /* synthetic */ void m66837h(AffiliateTrafficReporter affiliateTrafficReporter, Activity activity, Uri uri, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        affiliateTrafficReporter.m66841g(activity, uri, z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m66838d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$1
            if (r0 == 0) goto L13
            r0 = r5
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$1 r0 = (ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$1 r0 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$2 r5 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$getAffiliateLinkConditions$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r5 = kotlinx.coroutines.TimeoutKt.m58308c(r2, r5, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            vh.c r5 = r4.f61937d
            java.lang.Object r5 = r5.getValue()
            if (r5 == 0) goto L4e
            return r5
        L4e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Config is not fetched"
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.m66838d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final void m66839e(Activity activity, Intent intent) {
        Uri data;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (intent == null || (data = intent.getData()) == null || !Intrinsics.areEqual(intent.getAction(), "android.intent.action.VIEW") || intent.getBooleanExtra("affiliate_processed", false)) {
            return;
        }
        intent.putExtra("affiliate_processed", true);
        m66837h(this, activity, data, false, 4, null);
    }

    /* renamed from: f */
    public final Map m66840f(Activity activity, Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("affiliate_processed");
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return params;
        }
        m66841g(activity, uri, true);
        Map mutableMap = MapsKt.toMutableMap(params);
        mutableMap.put("affiliate_processed", bool);
        return mutableMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m66841g(android.app.Activity r11, android.net.Uri r12, boolean r13) {
        /*
            r10 = this;
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lb
            android.net.Uri r0 = androidx.core.app.AbstractC1528b.m6727v(r11)     // Catch: java.lang.Throwable -> Lb
            java.lang.Object r0 = kotlin.Result.m74317constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb
            goto L16
        Lb:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m74317constructorimpl(r0)
        L16:
            boolean r1 = kotlin.Result.m74323isFailureimpl(r0)
            r2 = 0
            if (r1 == 0) goto L1e
            r0 = r2
        L1e:
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 == 0) goto L28
            java.lang.String r1 = r0.toString()
            r8 = r1
            goto L29
        L28:
            r8 = r2
        L29:
            dk.a r1 = dk.C14059a.m49704b()
            java.lang.String r3 = "referrer"
            java.lang.String r4 = ""
            java.lang.String r7 = r1.m49710g(r3, r4)
            if (r13 != 0) goto L4b
            if (r0 == 0) goto L3d
            java.lang.String r2 = r0.getAuthority()
        L3d:
            java.lang.String r11 = r11.getPackageName()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r11)
            if (r11 == 0) goto L48
            goto L4b
        L48:
            r11 = 0
            r6 = 0
            goto L4d
        L4b:
            r11 = 1
            r6 = 1
        L4d:
            kotlinx.coroutines.n0 r0 = r10.f61936c
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$handleUri$2 r3 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$handleUri$2
            r9 = 0
            r4 = r10
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.AbstractC18380h.m58943d(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.m66841g(android.app.Activity, android.net.Uri, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m66842i(android.net.Uri r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter$isAffiliateUri$1
            if (r0 == 0) goto L13
            r0 = r6
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$isAffiliateUri$1 r0 = (ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter$isAffiliateUri$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$isAffiliateUri$1 r0 = new ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$isAffiliateUri$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            android.net.Uri r5 = (android.net.Uri) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r4.m66838d(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            ru.aliexpress.buyer.core.ug.affiliate.AffiliateTrafficReporter$AffiliateLinkConditions r6 = (ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.AffiliateLinkConditions) r6
            java.util.List r0 = r6.getSchemes()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r1 = r5.getScheme()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r1)
            r1 = 0
            if (r0 != 0) goto L5b
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r5
        L5b:
            java.util.List r0 = r6.getHosts()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r2 = r5.getHost()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 != 0) goto L9d
            java.util.Set r5 = r5.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            boolean r0 = p252h.AbstractC14982b.m52392a(r5)
            if (r0 == 0) goto L81
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L81
            goto L9c
        L81:
            java.util.Iterator r5 = r5.iterator()
        L85:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            java.util.List r2 = r6.getQueryParameters()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L85
            goto L9d
        L9c:
            r3 = 0
        L9d:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateTrafficReporter.m66842i(android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ AffiliateTrafficReporter(InterfaceC20894a interfaceC20894a, InterfaceC21846b interfaceC21846b, InterfaceC18448n0 interfaceC18448n0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC20894a, interfaceC21846b, (i11 & 4) != 0 ? AbstractC18452o0.m59188i(AbstractC18452o0.m59181b(), AbstractC20890h.m66861a(interfaceC21846b)) : interfaceC18448n0);
    }
}
