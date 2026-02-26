package com.yandex.pay.core.network.exceptions;

import com.yandex.pay.core.network.response.error.YPayApiErrorDetails;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\u0007\b\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "MissingNetworkException", "OkHttpCommonException", "EmptyBodyException", "BadCodeException", "YPayApiException", "Lcom/yandex/pay/core/network/exceptions/NetworkException$BadCodeException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException$EmptyBodyException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException$MissingNetworkException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException$OkHttpCommonException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException$YPayApiException;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class NetworkException extends IOException {

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException$BadCodeException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException;", "", "", "requestName", "requestId", "", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "I", "getCode", "()I", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class BadCodeException extends NetworkException {
        private final int code;

        @NotNull
        private final String requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadCodeException(@NotNull String requestName, @NotNull String requestId, int i11) {
            super("Server responded with code " + i11 + " for requestName: " + requestName + ", requestId: " + requestId, null);
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            this.requestId = requestId;
            this.code = i11;
        }

        public int getCode() {
            return this.code;
        }

        @NotNull
        public String getRequestId() {
            return this.requestId;
        }
    }

    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException$YPayApiException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException;", "", "", "requestName", "requestId", "", "code", "Lcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;)V", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "I", "getCode", "()I", "Lcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;", "getDetails", "()Lcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class YPayApiException extends NetworkException {
        private final int code;

        @NotNull
        private final YPayApiErrorDetails details;

        @NotNull
        private final String requestId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YPayApiException(@NotNull String requestName, @NotNull String requestId, int i11, @NotNull YPayApiErrorDetails details) {
            super("Server responded with code " + i11 + " for requestName: " + requestName + ", requestId: " + requestId + ", message: " + details.mo48648a(), null);
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(details, "details");
            this.requestId = requestId;
            this.code = i11;
            this.details = details;
        }

        public int getCode() {
            return this.code;
        }

        @NotNull
        public final YPayApiErrorDetails getDetails() {
            return this.details;
        }

        @NotNull
        public String getRequestId() {
            return this.requestId;
        }
    }

    public /* synthetic */ NetworkException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException$EmptyBodyException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException;", "", "", "requestName", "requestId", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "getDetails", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class EmptyBodyException extends NetworkException {

        @NotNull
        private final String details;

        @NotNull
        private final String requestId;

        public /* synthetic */ EmptyBodyException(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? "Empty response body" : str3);
        }

        @NotNull
        public String getDetails() {
            return this.details;
        }

        @NotNull
        public String getRequestId() {
            return this.requestId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyBodyException(@NotNull String requestName, @NotNull String requestId, @NotNull String details) {
            super("Empty response body for requestName: " + requestName + ", requestId: " + requestId, null);
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(details, "details");
            this.requestId = requestId;
            this.details = details;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException$MissingNetworkException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException;", "", "", "requestName", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getDetails", "()Ljava/lang/String;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class MissingNetworkException extends NetworkException {

        @NotNull
        private final String details;

        public /* synthetic */ MissingNetworkException(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "Request missing network" : str2);
        }

        @NotNull
        public String getDetails() {
            return this.details;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MissingNetworkException(@NotNull String requestName, @NotNull String details) {
            super("Request " + requestName + " could not be executed due to the missing network", null);
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            Intrinsics.checkNotNullParameter(details, "details");
            this.details = details;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0006\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m57991d2 = {"Lcom/yandex/pay/core/network/exceptions/NetworkException$OkHttpCommonException;", "Lcom/yandex/pay/core/network/exceptions/NetworkException;", "", "", "requestName", "message", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getDetails", "()Ljava/lang/String;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class OkHttpCommonException extends NetworkException {

        @NotNull
        private final String details;

        public /* synthetic */ OkHttpCommonException(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i11 & 4) != 0 ? "Request failed" : str3);
        }

        @NotNull
        public String getDetails() {
            return this.details;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OkHttpCommonException(@NotNull String requestName, @Nullable String str, @NotNull String details) {
            super("Request " + requestName + " could not be executed due to the exception in okHttp flow, message: " + str, null);
            Intrinsics.checkNotNullParameter(requestName, "requestName");
            Intrinsics.checkNotNullParameter(details, "details");
            this.details = details;
        }
    }

    private NetworkException(String str) {
        super(str);
    }
}
