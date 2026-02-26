package com.aliexpress.aer.login.data.models;

import com.aliexpress.aer.login.tools.dto.TokenData;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/TokenDataResult;", "", "", "code", "message", "Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result;", IWaStat.KEY_VERIFY_RESULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result;", "c", "()Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result;", "Result", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TokenDataResult {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001aB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0018\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result;", "", "Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result$Tokens;", "tokens", "", "signInType", "restoreLink", "encryptedTrackerContext", "<init>", "(Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result$Tokens;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result$Tokens;", "b", "()Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result$Tokens;", "Ljava/lang/String;", "getSignInType", "getRestoreLink", "a", "Tokens", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("encryptedTrackerContext")
        @Nullable
        private final String encryptedTrackerContext;

        @SerializedName("restoreLink")
        @Nullable
        private final String restoreLink;

        @SerializedName("signInType")
        @Nullable
        private final String signInType;

        @SerializedName("tokens")
        @Nullable
        private final Tokens tokens;

        @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/TokenDataResult$Result$Tokens;", "", "Lcom/aliexpress/aer/login/tools/dto/TokenData;", "global", "Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "aer", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/TokenData;Lcom/aliexpress/aer/tokenInfo/AerTokenData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/TokenData;", "b", "()Lcom/aliexpress/aer/login/tools/dto/TokenData;", "Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "a", "()Lcom/aliexpress/aer/tokenInfo/AerTokenData;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Tokens {

            @SerializedName("aer")
            @Nullable
            private final AerTokenData aer;

            @SerializedName("global")
            @Nullable
            private final TokenData global;

            public Tokens(@Nullable TokenData tokenData, @Nullable AerTokenData aerTokenData) {
                this.global = tokenData;
                this.aer = aerTokenData;
            }

            /* renamed from: a, reason: from getter */
            public final AerTokenData getAer() {
                return this.aer;
            }

            /* renamed from: b, reason: from getter */
            public final TokenData getGlobal() {
                return this.global;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Tokens)) {
                    return false;
                }
                Tokens tokens = (Tokens) other;
                return Intrinsics.areEqual(this.global, tokens.global) && Intrinsics.areEqual(this.aer, tokens.aer);
            }

            public int hashCode() {
                TokenData tokenData = this.global;
                int iHashCode = (tokenData == null ? 0 : tokenData.hashCode()) * 31;
                AerTokenData aerTokenData = this.aer;
                return iHashCode + (aerTokenData != null ? aerTokenData.hashCode() : 0);
            }

            public String toString() {
                return "Tokens(global=" + this.global + ", aer=" + this.aer + ")";
            }
        }

        public Result(@Nullable Tokens tokens, @Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.tokens = tokens;
            this.signInType = str;
            this.restoreLink = str2;
            this.encryptedTrackerContext = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getEncryptedTrackerContext() {
            return this.encryptedTrackerContext;
        }

        /* renamed from: b, reason: from getter */
        public final Tokens getTokens() {
            return this.tokens;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.tokens, result.tokens) && Intrinsics.areEqual(this.signInType, result.signInType) && Intrinsics.areEqual(this.restoreLink, result.restoreLink) && Intrinsics.areEqual(this.encryptedTrackerContext, result.encryptedTrackerContext);
        }

        public int hashCode() {
            Tokens tokens = this.tokens;
            int iHashCode = (tokens == null ? 0 : tokens.hashCode()) * 31;
            String str = this.signInType;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.restoreLink;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.encryptedTrackerContext;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "Result(tokens=" + this.tokens + ", signInType=" + this.signInType + ", restoreLink=" + this.restoreLink + ", encryptedTrackerContext=" + this.encryptedTrackerContext + ")";
        }
    }

    public TokenDataResult(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    /* renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* renamed from: b, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: c, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenDataResult)) {
            return false;
        }
        TokenDataResult tokenDataResult = (TokenDataResult) other;
        return Intrinsics.areEqual(this.code, tokenDataResult.code) && Intrinsics.areEqual(this.message, tokenDataResult.message) && Intrinsics.areEqual(this.result, tokenDataResult.result);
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
        return "TokenDataResult(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
