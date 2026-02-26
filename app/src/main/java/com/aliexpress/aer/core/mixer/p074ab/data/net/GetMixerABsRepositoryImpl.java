package com.aliexpress.aer.core.mixer.p074ab.data.net;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.mixer.p074ab.storage.dto.MixerAB;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.google.gson.C12445k;
import com.google.gson.annotations.SerializedName;
import gh.AbstractC14850c;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p158dh.C14049a;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;
import ph.AbstractC20187a;
import ph.AbstractC20193g;

/* loaded from: classes.dex */
public final class GetMixerABsRepositoryImpl implements InterfaceC4941a {

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/data/net/GetMixerABsRepositoryImpl$ResponseAbTestingBody;", "", "", "Lcom/aliexpress/aer/core/mixer/ab/storage/dto/MixerAB;", "abTesting", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "mixer-ab_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ResponseAbTestingBody {

        @SerializedName("abtesting")
        @Nullable
        private final List<MixerAB> abTesting;

        public ResponseAbTestingBody(@Nullable List<MixerAB> list) {
            this.abTesting = list;
        }

        /* renamed from: a, reason: from getter */
        public final List getAbTesting() {
            return this.abTesting;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResponseAbTestingBody) && Intrinsics.areEqual(this.abTesting, ((ResponseAbTestingBody) other).abTesting);
        }

        public int hashCode() {
            List<MixerAB> list = this.abTesting;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "ResponseAbTestingBody(abTesting=" + this.abTesting + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R(\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/data/net/GetMixerABsRepositoryImpl$ResponseBody;", "", "", "Lcom/aliexpress/aer/core/mixer/ab/storage/dto/MixerAB;", "abTesting", "", "", "resolveParams", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "mixer-ab_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class ResponseBody {

        @SerializedName("abtesting")
        @Nullable
        private final List<MixerAB> abTesting;

        @SerializedName("resolveParams")
        @Nullable
        private final Map<String, String> resolveParams;

        public ResponseBody(@Nullable List<MixerAB> list, @Nullable Map<String, String> map) {
            this.abTesting = list;
            this.resolveParams = map;
        }

        /* renamed from: a, reason: from getter */
        public final List getAbTesting() {
            return this.abTesting;
        }

        /* renamed from: b, reason: from getter */
        public final Map getResolveParams() {
            return this.resolveParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResponseBody)) {
                return false;
            }
            ResponseBody responseBody = (ResponseBody) other;
            return Intrinsics.areEqual(this.abTesting, responseBody.abTesting) && Intrinsics.areEqual(this.resolveParams, responseBody.resolveParams);
        }

        public int hashCode() {
            List<MixerAB> list = this.abTesting;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Map<String, String> map = this.resolveParams;
            return iHashCode + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "ResponseBody(abTesting=" + this.abTesting + ", resolveParams=" + this.resolveParams + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/ab/data/net/GetMixerABsRepositoryImpl$ResponseResolveParamsBody;", "", "", "", "resolveParams", "<init>", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "mixer-ab_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ResponseResolveParamsBody {

        @SerializedName("resolveParams")
        @Nullable
        private final Map<String, String> resolveParams;

        public ResponseResolveParamsBody(@Nullable Map<String, String> map) {
            this.resolveParams = map;
        }

        /* renamed from: a, reason: from getter */
        public final Map getResolveParams() {
            return this.resolveParams;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ResponseResolveParamsBody) && Intrinsics.areEqual(this.resolveParams, ((ResponseResolveParamsBody) other).resolveParams);
        }

        public int hashCode() {
            Map<String, String> map = this.resolveParams;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public String toString() {
            return "ResponseResolveParamsBody(resolveParams=" + this.resolveParams + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl$a */
    /* loaded from: classes4.dex */
    public static final class C4939a extends AbstractC14850c {

        /* renamed from: d */
        public final Class f17495d = ResponseBody.class;

        /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl$a$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl$a$a$a, reason: collision with other inner class name */
            public static final class C23548a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "mobile-layout/mixer-abs";
                }
            }

            /* renamed from: a */
            public final void m20463a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new C23548a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20463a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C4939a() {
            m52098a(new a());
            AbstractC20193g.m64669f(this, TuplesKt.m57998to("Accept", MimeType.JSON));
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f17495d;
        }
    }

    @Override // com.aliexpress.aer.core.mixer.p074ab.data.net.InterfaceC4941a
    /* renamed from: a */
    public Object mo20456a(Continuation continuation) {
        ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(C4603d.f16735t.m19282e());
        return C17759a.f52695a.m57879p0() ? m20457d(clientCompatM19235a, continuation) : m20458e(clientCompatM19235a, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20457d(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.p074ab.data.net.GetMixerABsRepositoryImpl.m20457d(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20458e(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.p074ab.data.net.GetMixerABsRepositoryImpl.m20458e(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: com.aliexpress.aer.core.mixer.ab.data.net.GetMixerABsRepositoryImpl$b */
    public static final class C4940b implements InterfaceC0180a {

        /* renamed from: a */
        public final Unit f17496a;

        /* renamed from: b */
        public InterfaceC14221a f17497b;

        /* renamed from: c */
        public final int f17498c;

        /* renamed from: d */
        public final Class f17499d;

        /* renamed from: e */
        public final Map f17500e;

        /* renamed from: f */
        public final String f17501f;

        /* renamed from: g */
        public final Method f17502g;

        /* renamed from: h */
        public final String f17503h;

        public C4940b(Unit body, InterfaceC14221a interfaceC14221a) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f17496a = body;
            this.f17497b = interfaceC14221a;
            this.f17499d = C12445k.class;
            this.f17500e = MapsKt.mapOf(TuplesKt.m57998to("Accept", MimeType.JSON));
            this.f17501f = "mixer-abs";
            this.f17502g = Method.POST;
            String strM49695b = C14049a.m49695b(null, Domain.Mixer.INSTANCE, 1, null);
            this.f17503h = (strM49695b != null ? AbstractC20187a.m64659a(strM49695b) : null) + "/mobile-layout/mixer-abs";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit getBody() {
            return this.f17496a;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f17498c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f17497b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f17500e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f17501f;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f17502g;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f17499d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f17503h;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f17497b = interfaceC14221a;
        }

        public /* synthetic */ C4940b(Unit unit, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? Unit.INSTANCE : unit, (i11 & 2) != 0 ? null : interfaceC14221a);
        }
    }
}
