package com.aliexpress.aer.tokenInfo.refresh.repositories;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes4.dex */
public interface ConfirmAerRefreshTokenRepository {

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/refresh/repositories/ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenRequestBody;", "", "", "refreshToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ConfirmRefreshTokenRequestBody {

        @SerializedName("refreshToken")
        @NotNull
        private final String refreshToken;

        public ConfirmRefreshTokenRequestBody(@NotNull String refreshToken) {
            Intrinsics.checkNotNullParameter(refreshToken, "refreshToken");
            this.refreshToken = refreshToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmRefreshTokenRequestBody) && Intrinsics.areEqual(this.refreshToken, ((ConfirmRefreshTokenRequestBody) other).refreshToken);
        }

        public int hashCode() {
            return this.refreshToken.hashCode();
        }

        public String toString() {
            return "ConfirmRefreshTokenRequestBody(refreshToken=" + this.refreshToken + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/refresh/repositories/ConfirmAerRefreshTokenRepository$ConfirmRefreshTokenResponseBody;", "", "", "code", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "getMessage", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ConfirmRefreshTokenResponseBody {

        @SerializedName("code")
        @Nullable
        private final String code;

        @SerializedName("message")
        @Nullable
        private final String message;

        public ConfirmRefreshTokenResponseBody(@Nullable String str, @Nullable String str2) {
            this.code = str;
            this.message = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmRefreshTokenResponseBody)) {
                return false;
            }
            ConfirmRefreshTokenResponseBody confirmRefreshTokenResponseBody = (ConfirmRefreshTokenResponseBody) other;
            return Intrinsics.areEqual(this.code, confirmRefreshTokenResponseBody.code) && Intrinsics.areEqual(this.message, confirmRefreshTokenResponseBody.message);
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ConfirmRefreshTokenResponseBody(code=" + this.code + ", message=" + this.message + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a */
    public static abstract class AbstractC7493a {

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a */
        public static abstract class a extends AbstractC7493a {

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC23669a extends a {

                /* renamed from: a */
                public final String f23252a;

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$a$a, reason: collision with other inner class name */
                public static final class C23670a extends AbstractC23669a {

                    /* renamed from: b */
                    public final String f23253b;

                    public C23670a(String str) {
                        super(str, null);
                        this.f23253b = str;
                    }

                    /* renamed from: a */
                    public String m28459a() {
                        return this.f23253b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$a$b */
                public static final class b extends AbstractC23669a {

                    /* renamed from: b */
                    public final String f23254b;

                    public b(String str) {
                        super(str, null);
                        this.f23254b = str;
                    }

                    /* renamed from: a */
                    public String m28460a() {
                        return this.f23254b;
                    }
                }

                /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$a$c */
                public static final class c extends AbstractC23669a {

                    /* renamed from: b */
                    public final String f23255b;

                    public c(String str) {
                        super(str, null);
                        this.f23255b = str;
                    }

                    /* renamed from: a */
                    public String m28461a() {
                        return this.f23255b;
                    }
                }

                public /* synthetic */ AbstractC23669a(String str, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str);
                }

                public AbstractC23669a(String str) {
                    super(null);
                    this.f23252a = str;
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$b */
            public static final class b extends a {

                /* renamed from: a */
                public static final b f23256a = new b();

                public b() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof b);
                }

                public int hashCode() {
                    return -829174817;
                }

                public String toString() {
                    return "Server";
                }
            }

            /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$a$c */
            public static final class c extends a {

                /* renamed from: a */
                public static final c f23257a = new c();

                public c() {
                    super(null);
                }

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof c);
                }

                public int hashCode() {
                    return 1864314676;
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

        /* renamed from: com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepository$a$b */
        public static final class b extends AbstractC7493a {

            /* renamed from: a */
            public static final b f23258a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return -110445459;
            }

            public String toString() {
                return "Success";
            }
        }

        public /* synthetic */ AbstractC7493a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AbstractC7493a() {
        }
    }

    /* renamed from: a */
    Object mo28457a(String str, Continuation continuation);
}
