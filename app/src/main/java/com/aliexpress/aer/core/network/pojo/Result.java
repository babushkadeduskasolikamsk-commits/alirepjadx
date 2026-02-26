package com.aliexpress.aer.core.network.pojo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0003\u0004\u0005\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result;", "T", "", "Error", "Other", "Success", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "Lcom/aliexpress/aer/core/network/pojo/Result$Other;", "Lcom/aliexpress/aer/core/network/pojo/Result$Success;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public interface Result<T> {

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "Lcom/aliexpress/aer/core/network/pojo/Result;", "", "SomethingWentWrong", "ReadError", "DeserializationError", "NotSuccessful", "HasErrorObject", "Lcom/aliexpress/aer/core/network/pojo/Result$Error$DeserializationError;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error$HasErrorObject;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error$NotSuccessful;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error$ReadError;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error$SomethingWentWrong;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface Error extends Result {

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error$DeserializationError;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class DeserializationError implements Error {

            @NotNull
            public static final DeserializationError INSTANCE = new DeserializationError();

            private DeserializationError() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof DeserializationError);
            }

            public int hashCode() {
                return -641243770;
            }

            @NotNull
            public String toString() {
                return "DeserializationError";
            }
        }

        @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error$HasErrorObject;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "error", "", "<init>", "(Ljava/lang/Object;)V", "getError", "()Ljava/lang/Object;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class HasErrorObject implements Error {

            @Nullable
            private final Object error;

            public HasErrorObject(@Nullable Object obj) {
                this.error = obj;
            }

            public static /* synthetic */ HasErrorObject copy$default(HasErrorObject hasErrorObject, Object obj, int i11, Object obj2) {
                if ((i11 & 1) != 0) {
                    obj = hasErrorObject.error;
                }
                return hasErrorObject.copy(obj);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final Object getError() {
                return this.error;
            }

            @NotNull
            public final HasErrorObject copy(@Nullable Object error) {
                return new HasErrorObject(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof HasErrorObject) && Intrinsics.areEqual(this.error, ((HasErrorObject) other).error);
            }

            @Nullable
            public final Object getError() {
                return this.error;
            }

            public int hashCode() {
                Object obj = this.error;
                if (obj == null) {
                    return 0;
                }
                return obj.hashCode();
            }

            @NotNull
            public String toString() {
                return "HasErrorObject(error=" + this.error + ")";
            }
        }

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error$NotSuccessful;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class NotSuccessful implements Error {

            @NotNull
            public static final NotSuccessful INSTANCE = new NotSuccessful();

            private NotSuccessful() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof NotSuccessful);
            }

            public int hashCode() {
                return -440252640;
            }

            @NotNull
            public String toString() {
                return "NotSuccessful";
            }
        }

        @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error$ReadError;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "reason", "", "<init>", "(Ljava/lang/Throwable;)V", "getReason", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ReadError implements Error {

            @Nullable
            private final Throwable reason;

            public ReadError(@Nullable Throwable th2) {
                this.reason = th2;
            }

            public static /* synthetic */ ReadError copy$default(ReadError readError, Throwable th2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    th2 = readError.reason;
                }
                return readError.copy(th2);
            }

            @Nullable
            /* renamed from: component1, reason: from getter */
            public final Throwable getReason() {
                return this.reason;
            }

            @NotNull
            public final ReadError copy(@Nullable Throwable reason) {
                return new ReadError(reason);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ReadError) && Intrinsics.areEqual(this.reason, ((ReadError) other).reason);
            }

            @Nullable
            public final Throwable getReason() {
                return this.reason;
            }

            public int hashCode() {
                Throwable th2 = this.reason;
                if (th2 == null) {
                    return 0;
                }
                return th2.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReadError(reason=" + this.reason + ")";
            }
        }

        @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Error$SomethingWentWrong;", "Lcom/aliexpress/aer/core/network/pojo/Result$Error;", "reason", "", "<init>", "(Ljava/lang/Throwable;)V", "getReason", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class SomethingWentWrong implements Error {

            @NotNull
            private final Throwable reason;

            public SomethingWentWrong(@NotNull Throwable reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public static /* synthetic */ SomethingWentWrong copy$default(SomethingWentWrong somethingWentWrong, Throwable th2, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    th2 = somethingWentWrong.reason;
                }
                return somethingWentWrong.copy(th2);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final Throwable getReason() {
                return this.reason;
            }

            @NotNull
            public final SomethingWentWrong copy(@NotNull Throwable reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new SomethingWentWrong(reason);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SomethingWentWrong) && Intrinsics.areEqual(this.reason, ((SomethingWentWrong) other).reason);
            }

            @NotNull
            public final Throwable getReason() {
                return this.reason;
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            @NotNull
            public String toString() {
                return "SomethingWentWrong(reason=" + this.reason + ")";
            }
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Other;", "Lcom/aliexpress/aer/core/network/pojo/Result;", "", "Cancelled", "Lcom/aliexpress/aer/core/network/pojo/Result$Other$Cancelled;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public interface Other extends Result {

        @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Other$Cancelled;", "Lcom/aliexpress/aer/core/network/pojo/Result$Other;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class Cancelled implements Other {

            @NotNull
            public static final Cancelled INSTANCE = new Cancelled();

            private Cancelled() {
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof Cancelled);
            }

            public int hashCode() {
                return -1384050900;
            }

            @NotNull
            public String toString() {
                return "Cancelled";
            }
        }
    }

    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0015\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/pojo/Result$Success;", "T", "Lcom/aliexpress/aer/core/network/pojo/Result;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/aliexpress/aer/core/network/pojo/Result$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Success<T> implements Result<T> {

        @Nullable
        private final T data;

        public Success(@Nullable T t11) {
            this.data = t11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i11, Object obj2) {
            if ((i11 & 1) != 0) {
                obj = success.data;
            }
            return success.copy(obj);
        }

        @Nullable
        public final T component1() {
            return this.data;
        }

        @NotNull
        public final Success<T> copy(@Nullable T data) {
            return new Success<>(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
        }

        @Nullable
        public final T getData() {
            return this.data;
        }

        public int hashCode() {
            T t11 = this.data;
            if (t11 == null) {
                return 0;
            }
            return t11.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }
}
