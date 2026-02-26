package com.aliexpress.aer.tokenInfo.refresh.repositories;

import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes4.dex */
public interface InitAerRefreshTokenRepository {

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenRequestBody;", "", "", "refreshToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RefreshTokenRequestBody {

        @SerializedName("refreshToken")
        @NotNull
        private final String refreshToken;

        public RefreshTokenRequestBody(@NotNull String refreshToken) {
            Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
            this.refreshToken = refreshToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RefreshTokenRequestBody) && Intrinsics.areEqual(this.refreshToken, ((RefreshTokenRequestBody) other).refreshToken);
        }

        public int hashCode() {
            return this.refreshToken.hashCode();
        }

        public String toString() {
            return "RefreshTokenRequestBody(refreshToken=" + this.refreshToken + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody;", "", "", "code", "message", "Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "getMessage", "Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result;", "b", "()Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result;", "Result", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RefreshTokenResponseBody {

        @SerializedName("code")
        @Nullable
        private final String code;

        @SerializedName("message")
        @Nullable
        private final String message;

        @SerializedName(IWaStat.KEY_VERIFY_RESULT)
        @Nullable
        private final Result result;

        @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/refresh/repositories/InitAerRefreshTokenRepository$RefreshTokenResponseBody$Result;", "", "Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "tokens", "<init>", "(Lcom/aliexpress/aer/tokenInfo/AerTokenData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "a", "()Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Result {

            @SerializedName("tokens")
            @Nullable
            private final AerTokenData tokens;

            public Result(@Nullable AerTokenData aerTokenData) {
                this.tokens = aerTokenData;
            }

            /* renamed from: a, reason: from getter */
            public final AerTokenData getTokens() {
                return this.tokens;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Result) && Intrinsics.areEqual(this.tokens, ((Result) other).tokens);
            }

            public int hashCode() {
                AerTokenData aerTokenData = this.tokens;
                if (aerTokenData == null) {
                    return 0;
                }
                return aerTokenData.hashCode();
            }

            public String toString() {
                return "Result(tokens=" + this.tokens + ")";
            }
        }

        public RefreshTokenResponseBody(@Nullable String str, @Nullable String str2, @Nullable Result result) {
            this.code = str;
            this.message = str2;
            this.result = result;
        }

        /* renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* renamed from: b, reason: from getter */
        public final Result getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RefreshTokenResponseBody)) {
                return false;
            }
            RefreshTokenResponseBody refreshTokenResponseBody = (RefreshTokenResponseBody) other;
            return Intrinsics.areEqual(this.code, refreshTokenResponseBody.code) && Intrinsics.areEqual(this.message, refreshTokenResponseBody.message) && Intrinsics.areEqual(this.result, refreshTokenResponseBody.result);
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Result result = this.result;
            return iHashCode2 + (result != null ? result.hashCode() : 0);
        }

        public String toString() {
            return "RefreshTokenResponseBody(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a */
    public static abstract class AbstractC7495a {

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a */
        public static abstract class a extends AbstractC7495a {

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23671a extends a {

                /* renamed from: a */
                public final String f23261a;

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$a$a, reason: collision with other inner class name */
                public static final class C23672a extends AbstractC23671a {

                    /* renamed from: b */
                    public final String f23262b;

                    public C23672a(String str) {
                        super(str, null);
                        this.f23262b = str;
                    }

                    /* renamed from: a */
                    public String m28467a() {
                        return this.f23262b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$a$b */
                public static final class b extends AbstractC23671a {

                    /* renamed from: b */
                    public final String f23263b;

                    public b(String str) {
                        super(str, null);
                        this.f23263b = str;
                    }

                    /* renamed from: a */
                    public String m28468a() {
                        return this.f23263b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$a$c */
                public static final class c extends AbstractC23671a {

                    /* renamed from: b */
                    public final String f23264b;

                    public c(String str) {
                        super(str, null);
                        this.f23264b = str;
                    }

                    /* renamed from: a */
                    public String m28469a() {
                        return this.f23264b;
                    }
                }

                public /* synthetic */ AbstractC23671a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23671a(String str) {
                    super(null);
                    this.f23261a = str;
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$b */
            public static final class b extends a {

                /* renamed from: a */
                public static final b f23265a = new b();

                public b() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof b);
                }

                public int hashCode() {
                    return -514961355;
                }

                public String toString() {
                    return "Server";
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$a$c */
            public static final class c extends a {

                /* renamed from: a */
                public static final c f23266a = new c();

                public c() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof c);
                }

                public int hashCode() {
                    return -431144162;
                }

                public String toString() {
                    return "Undefined";
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
                super(null);
            }
        }

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepository$a$b */
        public static final class b extends AbstractC7495a {

            /* renamed from: a */
            public final AerTokenData f23267a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AerTokenData data) {
                super(null);
                Intrinsics.checkNotNullParameter(data, "data");
                this.f23267a = data;
            }

            /* renamed from: a */
            public final AerTokenData m28470a() {
                return this.f23267a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f23267a, ((b) obj).f23267a);
            }

            public int hashCode() {
                return this.f23267a.hashCode();
            }

            public String toString() {
                return "Success(data=" + this.f23267a + ")";
            }
        }

        public /* synthetic */ AbstractC7495a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC7495a() {
        }
    }

    /* renamed from: a */
    Object mo28463a(String str, Continuation continuation);
}
