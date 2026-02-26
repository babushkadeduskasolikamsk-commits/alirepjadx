package com.aliexpress.aer.core.network.shared.impl.response;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0018B\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J,\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse;", "T", "", "data", "error", "Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse$Error;", "<init>", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse$Error;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getError", "()Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse$Error;", "component1", "component2", "copy", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse$Error;)Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse;", "equals", "", "other", "hashCode", "", "toString", "", "Error", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class MixerResponse<T> {

    @Nullable
    private final T data;

    @Nullable
    private final Error error;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/impl/response/MixerResponse$Error;", "", "code", "", "message", "details", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getCode", "()Ljava/lang/String;", "getMessage", "getDetails", "()Ljava/lang/Object;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Error {

        @Nullable
        private final String code;

        @Nullable
        private final Object details;

        @Nullable
        private final String message;

        public Error(@Nullable String str, @Nullable String str2, @Nullable Object obj) {
            this.code = str;
            this.message = str2;
            this.details = obj;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, Object obj, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                str = error.code;
            }
            if ((i11 & 2) != 0) {
                str2 = error.message;
            }
            if ((i11 & 4) != 0) {
                obj = error.details;
            }
            return error.copy(str, str2, obj);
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
        public final Object getDetails() {
            return this.details;
        }

        @NotNull
        public final Error copy(@Nullable String code, @Nullable String message, @Nullable Object details) {
            return new Error(code, message, details);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.code, error.code) && Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.details, error.details);
        }

        @Nullable
        public final String getCode() {
            return this.code;
        }

        @Nullable
        public final Object getDetails() {
            return this.details;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Object obj = this.details;
            return iHashCode2 + (obj != null ? obj.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Error(code=" + this.code + ", message=" + this.message + ", details=" + this.details + ")";
        }
    }

    public MixerResponse(@Nullable T t11, @Nullable Error error) {
        this.data = t11;
        this.error = error;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MixerResponse copy$default(MixerResponse mixerResponse, Object obj, Error error, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = mixerResponse.data;
        }
        if ((i11 & 2) != 0) {
            error = mixerResponse.error;
        }
        return mixerResponse.copy(obj, error);
    }

    @Nullable
    public final T component1() {
        return this.data;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    @NotNull
    public final MixerResponse<T> copy(@Nullable T data, @Nullable Error error) {
        return new MixerResponse<>(data, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerResponse)) {
            return false;
        }
        MixerResponse mixerResponse = (MixerResponse) other;
        return Intrinsics.areEqual(this.data, mixerResponse.data) && Intrinsics.areEqual(this.error, mixerResponse.error);
    }

    @Nullable
    public final T getData() {
        return this.data;
    }

    @Nullable
    public final Error getError() {
        return this.error;
    }

    public int hashCode() {
        T t11 = this.data;
        int iHashCode = (t11 == null ? 0 : t11.hashCode()) * 31;
        Error error = this.error;
        return iHashCode + (error != null ? error.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MixerResponse(data=" + this.data + ", error=" + this.error + ")";
    }
}
