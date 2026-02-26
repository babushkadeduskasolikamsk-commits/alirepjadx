package com.aliexpress.aer.geo.repository;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.geo.dto.GeoSettingsDto;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class GeoGetRepositoryImpl implements InterfaceC5500b {

    /* renamed from: a */
    public final AERNetworkClient f18859a;

    @Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData;", "", "Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData$StatusCode;", "code", "Lcom/aliexpress/aer/geo/dto/GeoSettingsDto;", IWaStat.KEY_VERIFY_RESULT, "", "message", "<init>", "(Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData$StatusCode;Lcom/aliexpress/aer/geo/dto/GeoSettingsDto;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData$StatusCode;", "a", "()Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData$StatusCode;", "Lcom/aliexpress/aer/geo/dto/GeoSettingsDto;", "b", "()Lcom/aliexpress/aer/geo/dto/GeoSettingsDto;", "Ljava/lang/String;", "getMessage", "StatusCode", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ResponseData {

        @SerializedName("code")
        @NotNull
        private final StatusCode code;

        @SerializedName("message")
        @Nullable
        private final String message;

        @SerializedName(IWaStat.KEY_VERIFY_RESULT)
        @Nullable
        private final GeoSettingsDto result;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/geo/repository/GeoGetRepositoryImpl$ResponseData$StatusCode;", "", "<init>", "(Ljava/lang/String;I)V", "OK", "NOT_FOUND", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class StatusCode {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ StatusCode[] $VALUES;

            /* renamed from: OK */
            public static final StatusCode f18860OK = new StatusCode("OK", 0);
            public static final StatusCode NOT_FOUND = new StatusCode("NOT_FOUND", 1);

            private static final /* synthetic */ StatusCode[] $values() {
                return new StatusCode[]{f18860OK, NOT_FOUND};
            }

            static {
                StatusCode[] statusCodeArr$values = $values();
                $VALUES = statusCodeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(statusCodeArr$values);
            }

            private StatusCode(String str, int i11) {
            }

            @NotNull
            public static EnumEntries<StatusCode> getEntries() {
                return $ENTRIES;
            }

            public static StatusCode valueOf(String str) {
                return (StatusCode) Enum.valueOf(StatusCode.class, str);
            }

            public static StatusCode[] values() {
                return (StatusCode[]) $VALUES.clone();
            }
        }

        public ResponseData(@NotNull StatusCode code, @Nullable GeoSettingsDto geoSettingsDto, @Nullable String str) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.result = geoSettingsDto;
            this.message = str;
        }

        /* renamed from: a, reason: from getter */
        public final StatusCode getCode() {
            return this.code;
        }

        /* renamed from: b, reason: from getter */
        public final GeoSettingsDto getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResponseData)) {
                return false;
            }
            ResponseData responseData = (ResponseData) other;
            return this.code == responseData.code && Intrinsics.areEqual(this.result, responseData.result) && Intrinsics.areEqual(this.message, responseData.message);
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            GeoSettingsDto geoSettingsDto = this.result;
            int iHashCode2 = (iHashCode + (geoSettingsDto == null ? 0 : geoSettingsDto.hashCode())) * 31;
            String str = this.message;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ResponseData(code=" + this.code + ", result=" + this.result + ", message=" + this.message + ")";
        }
    }

    public GeoGetRepositoryImpl(AERNetworkClient mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f18859a = mixerClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.geo.repository.InterfaceC5500b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22178a(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L48
            goto L45
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$2 r5 = new com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$execute$2     // Catch: java.lang.Exception -> L48
            r2 = 0
            r5.<init>(r4, r2)     // Catch: java.lang.Exception -> L48
            r0.label = r3     // Catch: java.lang.Exception -> L48
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r5 = kotlinx.coroutines.TimeoutKt.m58308c(r2, r5, r0)     // Catch: java.lang.Exception -> L48
            if (r5 != r1) goto L45
            return r1
        L45:
            com.aliexpress.aer.geo.repository.b$a r5 = (com.aliexpress.aer.geo.repository.InterfaceC5500b.a) r5     // Catch: java.lang.Exception -> L48
            return r5
        L48:
            com.aliexpress.aer.geo.repository.b$a$a r5 = com.aliexpress.aer.geo.repository.InterfaceC5500b.a.C23564a.f18883a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl.mo22178a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$a */
    public static final class C5496a implements InterfaceC0180a {

        /* renamed from: i */
        public static final a f18861i = new a(null);

        /* renamed from: a */
        public final Unit f18862a;

        /* renamed from: b */
        public final int f18863b;

        /* renamed from: c */
        public final Class f18864c;

        /* renamed from: d */
        public final Map f18865d;

        /* renamed from: e */
        public final String f18866e;

        /* renamed from: f */
        public final Method f18867f;

        /* renamed from: g */
        public final String f18868g;

        /* renamed from: h */
        public InterfaceC14221a f18869h;

        /* renamed from: com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C5496a(Unit body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f18862a = body;
            this.f18864c = ResponseData.class;
            this.f18865d = MapsKt.emptyMap();
            this.f18866e = "GeoGet";
            this.f18867f = Method.POST;
            this.f18868g = "v2/bx/account/v1/app/geo/get";
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit getBody() {
            return this.f18862a;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f18863b;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f18869h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f18865d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f18866e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f18867f;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f18864c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f18868g;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f18869h = interfaceC14221a;
        }

        public /* synthetic */ C5496a(Unit unit, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? Unit.INSTANCE : unit);
        }
    }
}
