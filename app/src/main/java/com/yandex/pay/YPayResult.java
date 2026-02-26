package com.yandex.pay;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/YPayResult;", "Landroid/os/Parcelable;", "Success", "Failure", "Cancelled", "Lcom/yandex/pay/YPayResult$Cancelled;", "Lcom/yandex/pay/YPayResult$Failure;", "Lcom/yandex/pay/YPayResult$Success;", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface YPayResult extends Parcelable {

    @Parcelize
    @kotlin.Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tHÖ\u0003J\t\u0010\n\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, m57991d2 = {"Lcom/yandex/pay/YPayResult$Cancelled;", "Lcom/yandex/pay/YPayResult;", "<init>", "()V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Cancelled implements YPayResult {

        /* renamed from: a */
        public static final Cancelled f40139a = new Cancelled();

        @NotNull
        public static final Parcelable.Creator<Cancelled> CREATOR = new C13436a();

        /* renamed from: com.yandex.pay.YPayResult$Cancelled$a */
        public static final class C13436a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Cancelled createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return Cancelled.f40139a;
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Cancelled[] newArray(int i11) {
                return new Cancelled[i11];
            }
        }

        private Cancelled() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Cancelled);
        }

        public int hashCode() {
            return 2143313093;
        }

        public String toString() {
            return "Cancelled";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Parcelize
    @kotlin.Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m57991d2 = {"Lcom/yandex/pay/YPayResult$Failure;", "Lcom/yandex/pay/YPayResult;", "", "errorMsg", "Lcom/yandex/pay/Metadata;", "metadata", "<init>", "(Ljava/lang/String;Lcom/yandex/pay/Metadata;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/yandex/pay/Metadata;", "()Lcom/yandex/pay/Metadata;", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Failure implements YPayResult {

        @NotNull
        public static final Parcelable.Creator<Failure> CREATOR = new C13437a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String errorMsg;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Metadata metadata;

        /* renamed from: com.yandex.pay.YPayResult$Failure$a */
        public static final class C13437a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Failure createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Failure(parcel.readString(), parcel.readInt() == 0 ? null : Metadata.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Failure[] newArray(int i11) {
                return new Failure[i11];
            }
        }

        public Failure(String errorMsg, Metadata metadata) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            this.errorMsg = errorMsg;
            this.metadata = metadata;
        }

        /* renamed from: a, reason: from getter */
        public final String getErrorMsg() {
            return this.errorMsg;
        }

        /* renamed from: b, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.errorMsg, failure.errorMsg) && Intrinsics.areEqual(this.metadata, failure.metadata);
        }

        public int hashCode() {
            int iHashCode = this.errorMsg.hashCode() * 31;
            Metadata metadata = this.metadata;
            return iHashCode + (metadata == null ? 0 : metadata.hashCode());
        }

        public String toString() {
            return "Failure(errorMsg=" + this.errorMsg + ", metadata=" + this.metadata + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.errorMsg);
            Metadata metadata = this.metadata;
            if (metadata == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                metadata.writeToParcel(dest, flags);
            }
        }
    }

    @Parcelize
    @kotlin.Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m57991d2 = {"Lcom/yandex/pay/YPayResult$Success;", "Lcom/yandex/pay/YPayResult;", "Lcom/yandex/pay/OrderId;", "orderId", "Lcom/yandex/pay/Metadata;", "metadata", "<init>", "(Lcom/yandex/pay/OrderId;Lcom/yandex/pay/Metadata;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/OrderId;", "b", "()Lcom/yandex/pay/OrderId;", "Lcom/yandex/pay/Metadata;", "()Lcom/yandex/pay/Metadata;", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class Success implements YPayResult {

        @NotNull
        public static final Parcelable.Creator<Success> CREATOR = new C13438a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final OrderId orderId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Metadata metadata;

        /* renamed from: com.yandex.pay.YPayResult$Success$a */
        public static final class C13438a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Success createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Success(OrderId.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Metadata.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Success[] newArray(int i11) {
                return new Success[i11];
            }
        }

        public Success(OrderId orderId, Metadata metadata) {
            Intrinsics.checkNotNullParameter(orderId, "orderId");
            this.orderId = orderId;
            this.metadata = metadata;
        }

        /* renamed from: a, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        /* renamed from: b, reason: from getter */
        public final OrderId getOrderId() {
            return this.orderId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.orderId, success.orderId) && Intrinsics.areEqual(this.metadata, success.metadata);
        }

        public int hashCode() {
            int iHashCode = this.orderId.hashCode() * 31;
            Metadata metadata = this.metadata;
            return iHashCode + (metadata == null ? 0 : metadata.hashCode());
        }

        public String toString() {
            return "Success(orderId=" + this.orderId + ", metadata=" + this.metadata + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.orderId.writeToParcel(dest, flags);
            Metadata metadata = this.metadata;
            if (metadata == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                metadata.writeToParcel(dest, flags);
            }
        }
    }
}
