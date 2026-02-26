package com.aliexpress.aer.passport;

import ad.InterfaceC0180a;
import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import p185ed.InterfaceC14221a;

/* loaded from: classes4.dex */
public final class PersonalDataExistRepositoryImpl implements InterfaceC7187d {

    /* renamed from: a */
    public final AERNetworkClient f22588a;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody;", "", "", "code", "Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody$Result;", "a", "()Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody$Result;", "Result", "module-passport_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ResponseBody {

        @SerializedName("code")
        @Nullable
        private final String code;

        @SerializedName(IWaStat.KEY_VERIFY_RESULT)
        @Nullable
        private final Result result;

        @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/passport/PersonalDataExistRepositoryImpl$ResponseBody$Result;", "", "", "isExist", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "a", "()Z", "module-passport_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Result {

            @SerializedName("isExist")
            private final boolean isExist;

            public Result(boolean z11) {
                this.isExist = z11;
            }

            /* renamed from: a, reason: from getter */
            public final boolean getIsExist() {
                return this.isExist;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Result) && this.isExist == ((Result) other).isExist;
            }

            public int hashCode() {
                return AbstractC2394o.m11299a(this.isExist);
            }

            public String toString() {
                return "Result(isExist=" + this.isExist + ")";
            }
        }

        public ResponseBody(@Nullable String str, @Nullable Result result) {
            this.code = str;
            this.result = result;
        }

        /* renamed from: a, reason: from getter */
        public final Result getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResponseBody)) {
                return false;
            }
            ResponseBody responseBody = (ResponseBody) other;
            return Intrinsics.areEqual(this.code, responseBody.code) && Intrinsics.areEqual(this.result, responseBody.result);
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Result result = this.result;
            return iHashCode + (result != null ? result.hashCode() : 0);
        }

        public String toString() {
            return "ResponseBody(code=" + this.code + ", result=" + this.result + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$a */
    public static final class C7183a implements InterfaceC0180a {

        /* renamed from: a */
        public final int f22589a;

        /* renamed from: b */
        public final Unit f22590b = Unit.INSTANCE;

        /* renamed from: c */
        public final Class f22591c = ResponseBody.class;

        /* renamed from: d */
        public final Map f22592d = MapsKt.emptyMap();

        /* renamed from: e */
        public final String f22593e = "personal-data/exists";

        /* renamed from: f */
        public final Method f22594f = Method.POST;

        /* renamed from: g */
        public final String f22595g = "v2/bx/persdata/v1/app/personal-data/exists";

        /* renamed from: h */
        public InterfaceC14221a f22596h;

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unit getBody() {
            return this.f22590b;
        }

        @Override // ad.InterfaceC0180a
        public int getBusinessId() {
            return this.f22589a;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public CachePolicy getCachePolicy() {
            return InterfaceC0180a.a.m602a(this);
        }

        @Override // ad.InterfaceC0180a
        public InterfaceC14221a getCallback() {
            return this.f22596h;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Map getHeaders() {
            return this.f22592d;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getKey() {
            return this.f22593e;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public Method getMethod() {
            return this.f22594f;
        }

        @Override // ad.InterfaceC0180a
        public Class getResponseClass() {
            return this.f22591c;
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public C5225a getRetryPolicy() {
            return InterfaceC0180a.a.m603b(this);
        }

        @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
        public String getUrl() {
            return this.f22595g;
        }

        @Override // ad.InterfaceC0180a
        public void setCallback(InterfaceC14221a interfaceC14221a) {
            this.f22596h = interfaceC14221a;
        }
    }

    public PersonalDataExistRepositoryImpl(AERNetworkClient networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f22588a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.aliexpress.aer.passport.InterfaceC7187d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27391a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r8
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$execute$1
            r0.<init>(r7, r8)
            goto L12
        L1a:
            java.lang.Object r8 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L70
            goto L4a
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r1 = r7.f22588a     // Catch: java.lang.Exception -> L70
            r8 = 1
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$a r2 = new com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$a     // Catch: java.lang.Exception -> L70
            r2.<init>()     // Catch: java.lang.Exception -> L70
            r4.label = r8     // Catch: java.lang.Exception -> L70
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r8 = com.aliexpress.aer.aernetwork.core.AERNetworkClient.m19193D(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L70
            if (r8 != r0) goto L4a
            return r0
        L4a:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r8 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r8     // Catch: java.lang.Exception -> L70
            java.lang.Object r8 = r8.getData()     // Catch: java.lang.Exception -> L70
            boolean r0 = r8 instanceof com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl.ResponseBody     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6d
            r0 = r8
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$ResponseBody r0 = (com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl.ResponseBody) r0     // Catch: java.lang.Exception -> L70
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$ResponseBody$Result r0 = r0.getResult()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L6d
            com.aliexpress.aer.passport.d$a$b r0 = new com.aliexpress.aer.passport.d$a$b     // Catch: java.lang.Exception -> L70
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$ResponseBody r8 = (com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl.ResponseBody) r8     // Catch: java.lang.Exception -> L70
            com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl$ResponseBody$Result r8 = r8.getResult()     // Catch: java.lang.Exception -> L70
            boolean r8 = r8.getIsExist()     // Catch: java.lang.Exception -> L70
            r0.<init>(r8)     // Catch: java.lang.Exception -> L70
            return r0
        L6d:
            com.aliexpress.aer.passport.d$a$a r8 = com.aliexpress.aer.passport.InterfaceC7187d.a.C23662a.f22597a     // Catch: java.lang.Exception -> L70
            return r8
        L70:
            com.aliexpress.aer.passport.d$a$a r8 = com.aliexpress.aer.passport.InterfaceC7187d.a.C23662a.f22597a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl.mo27391a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
