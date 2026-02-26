package com.aliexpress.aer.change.data.models;

import androidx.annotation.Keep;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.google.gson.annotations.SerializedName;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse;", "", "code", "", "message", IWaStat.KEY_VERIFY_RESULT, "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Result;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Result;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getResult", "()Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Result;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Flow", "FlowType", "Result", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class InitVerifyConfigResponse {

    @SerializedName("code")
    @Nullable
    private final String code;

    @SerializedName("message")
    @Nullable
    private final String message;

    @SerializedName(IWaStat.KEY_VERIFY_RESULT)
    @Nullable
    private final Result result;

    @Keep
    @Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;", "", "type", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "channel", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "url", "", "login", "<init>", "(Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "getChannel", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "getUrl", "()Ljava/lang/String;", "getLogin", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Flow {

        @SerializedName("channel")
        @Nullable
        private final VerificationChannel channel;

        @SerializedName("login")
        @Nullable
        private final String login;

        @SerializedName("type")
        @Nullable
        private final FlowType type;

        @SerializedName("url")
        @Nullable
        private final String url;

        public Flow(@Nullable FlowType flowType, @Nullable VerificationChannel verificationChannel, @Nullable String str, @Nullable String str2) {
            this.type = flowType;
            this.channel = verificationChannel;
            this.url = str;
            this.login = str2;
        }

        public static /* synthetic */ Flow copy$default(Flow flow, FlowType flowType, VerificationChannel verificationChannel, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                flowType = flow.type;
            }
            if ((i11 & 2) != 0) {
                verificationChannel = flow.channel;
            }
            if ((i11 & 4) != 0) {
                str = flow.url;
            }
            if ((i11 & 8) != 0) {
                str2 = flow.login;
            }
            return flow.copy(flowType, verificationChannel, str, str2);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final FlowType getType() {
            return this.type;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final VerificationChannel getChannel() {
            return this.channel;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getLogin() {
            return this.login;
        }

        @NotNull
        public final Flow copy(@Nullable FlowType type, @Nullable VerificationChannel channel, @Nullable String url, @Nullable String login) {
            return new Flow(type, channel, url, login);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flow)) {
                return false;
            }
            Flow flow = (Flow) other;
            return this.type == flow.type && this.channel == flow.channel && Intrinsics.areEqual(this.url, flow.url) && Intrinsics.areEqual(this.login, flow.login);
        }

        @Nullable
        public final VerificationChannel getChannel() {
            return this.channel;
        }

        @Nullable
        public final String getLogin() {
            return this.login;
        }

        @Nullable
        public final FlowType getType() {
            return this.type;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            FlowType flowType = this.type;
            int iHashCode = (flowType == null ? 0 : flowType.hashCode()) * 31;
            VerificationChannel verificationChannel = this.channel;
            int iHashCode2 = (iHashCode + (verificationChannel == null ? 0 : verificationChannel.hashCode())) * 31;
            String str = this.url;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.login;
            return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Flow(type=" + this.type + ", channel=" + this.channel + ", url=" + this.url + ", login=" + this.login + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "", "<init>", "(Ljava/lang/String;I)V", "EMAIL", "PHONE", "SUPPORT", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class FlowType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlowType[] $VALUES;

        @SerializedName("email")
        public static final FlowType EMAIL = new FlowType("EMAIL", 0);

        @SerializedName("phone")
        public static final FlowType PHONE = new FlowType("PHONE", 1);

        @SerializedName("support")
        public static final FlowType SUPPORT = new FlowType("SUPPORT", 2);

        private static final /* synthetic */ FlowType[] $values() {
            return new FlowType[]{EMAIL, PHONE, SUPPORT};
        }

        static {
            FlowType[] flowTypeArr$values = $values();
            $VALUES = flowTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(flowTypeArr$values);
        }

        private FlowType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<FlowType> getEntries() {
            return $ENTRIES;
        }

        public static FlowType valueOf(String str) {
            return (FlowType) Enum.valueOf(FlowType.class, str);
        }

        public static FlowType[] values() {
            return (FlowType[]) $VALUES.clone();
        }
    }

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m57991d2 = {"Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Result;", "", "", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$Flow;", "verificationFlows", "", "isJvAccount", "<init>", "(Ljava/util/List;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Ljava/lang/Boolean;", "b", "()Ljava/lang/Boolean;", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Result {

        @SerializedName("isJvAccount")
        @Nullable
        private final Boolean isJvAccount;

        @SerializedName("verificationFlows")
        @Nullable
        private final List<Flow> verificationFlows;

        public Result(@Nullable List<Flow> list, @Nullable Boolean bool) {
            this.verificationFlows = list;
            this.isJvAccount = bool;
        }

        /* renamed from: a, reason: from getter */
        public final List getVerificationFlows() {
            return this.verificationFlows;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getIsJvAccount() {
            return this.isJvAccount;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.verificationFlows, result.verificationFlows) && Intrinsics.areEqual(this.isJvAccount, result.isJvAccount);
        }

        public int hashCode() {
            List<Flow> list = this.verificationFlows;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            Boolean bool = this.isJvAccount;
            return iHashCode + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "Result(verificationFlows=" + this.verificationFlows + ", isJvAccount=" + this.isJvAccount + ")";
        }
    }

    public InitVerifyConfigResponse(@Nullable String str, @Nullable String str2, @Nullable Result result) {
        this.code = str;
        this.message = str2;
        this.result = result;
    }

    public static /* synthetic */ InitVerifyConfigResponse copy$default(InitVerifyConfigResponse initVerifyConfigResponse, String str, String str2, Result result, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = initVerifyConfigResponse.code;
        }
        if ((i11 & 2) != 0) {
            str2 = initVerifyConfigResponse.message;
        }
        if ((i11 & 4) != 0) {
            result = initVerifyConfigResponse.result;
        }
        return initVerifyConfigResponse.copy(str, str2, result);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    @NotNull
    public final InitVerifyConfigResponse copy(@Nullable String code, @Nullable String message, @Nullable Result result) {
        return new InitVerifyConfigResponse(code, message, result);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitVerifyConfigResponse)) {
            return false;
        }
        InitVerifyConfigResponse initVerifyConfigResponse = (InitVerifyConfigResponse) other;
        return Intrinsics.areEqual(this.code, initVerifyConfigResponse.code) && Intrinsics.areEqual(this.message, initVerifyConfigResponse.message) && Intrinsics.areEqual(this.result, initVerifyConfigResponse.result);
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMessage() {
        return this.message;
    }

    @Nullable
    public final Result getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Result result = this.result;
        return iHashCode2 + (result != null ? result.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InitVerifyConfigResponse(code=" + this.code + ", message=" + this.message + ", result=" + this.result + ")";
    }
}
