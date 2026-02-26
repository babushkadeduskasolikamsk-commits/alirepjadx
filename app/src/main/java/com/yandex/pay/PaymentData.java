package com.yandex.pay;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import com.yandex.pay.core.utils.annotation.PublicApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@PublicApi
@kotlin.Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003¨\u0006\u0004"}, m57991d2 = {"Lcom/yandex/pay/PaymentData;", "Landroid/os/Parcelable;", "PaymentUrlFlowData", "Lcom/yandex/pay/PaymentData$PaymentUrlFlowData;", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface PaymentData extends Parcelable {

    @Parcelize
    @kotlin.Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m57991d2 = {"Lcom/yandex/pay/PaymentData$PaymentUrlFlowData;", "Lcom/yandex/pay/PaymentData;", "", "paymentUrl", "Lcom/yandex/pay/Metadata;", "metadata", "<init>", "(Ljava/lang/String;Lcom/yandex/pay/Metadata;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/yandex/pay/Metadata;", "()Lcom/yandex/pay/Metadata;", "public-api-pay_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final /* data */ class PaymentUrlFlowData implements PaymentData {

        @NotNull
        public static final Parcelable.Creator<PaymentUrlFlowData> CREATOR = new C13429a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String paymentUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Metadata metadata;

        /* renamed from: com.yandex.pay.PaymentData$PaymentUrlFlowData$a */
        public static final class C13429a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PaymentUrlFlowData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PaymentUrlFlowData(parcel.readString(), parcel.readInt() == 0 ? null : Metadata.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PaymentUrlFlowData[] newArray(int i11) {
                return new PaymentUrlFlowData[i11];
            }
        }

        public PaymentUrlFlowData(String paymentUrl, Metadata metadata) {
            Intrinsics.checkNotNullParameter(paymentUrl, "paymentUrl");
            this.paymentUrl = paymentUrl;
            this.metadata = metadata;
        }

        /* renamed from: a, reason: from getter */
        public final Metadata getMetadata() {
            return this.metadata;
        }

        /* renamed from: b, reason: from getter */
        public final String getPaymentUrl() {
            return this.paymentUrl;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentUrlFlowData)) {
                return false;
            }
            PaymentUrlFlowData paymentUrlFlowData = (PaymentUrlFlowData) other;
            return Intrinsics.areEqual(this.paymentUrl, paymentUrlFlowData.paymentUrl) && Intrinsics.areEqual(this.metadata, paymentUrlFlowData.metadata);
        }

        public int hashCode() {
            int iHashCode = this.paymentUrl.hashCode() * 31;
            Metadata metadata = this.metadata;
            return iHashCode + (metadata == null ? 0 : metadata.hashCode());
        }

        public String toString() {
            return "PaymentUrlFlowData(paymentUrl=" + this.paymentUrl + ", metadata=" + this.metadata + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.paymentUrl);
            Metadata metadata = this.metadata;
            if (metadata == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                metadata.writeToParcel(dest, flags);
            }
        }

        public /* synthetic */ PaymentUrlFlowData(String str, Metadata metadata, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? null : metadata);
        }
    }
}
