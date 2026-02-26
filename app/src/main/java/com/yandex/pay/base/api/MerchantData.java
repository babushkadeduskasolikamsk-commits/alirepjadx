package com.yandex.pay.base.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import com.yandex.pay.base.api.annotation.BaseApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@BaseApi
@Parcelize
@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0012J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m57991d2 = {"Lcom/yandex/pay/base/api/MerchantData;", "Landroid/os/Parcelable;", "Lcom/yandex/pay/base/api/MerchantId;", "id", "Lcom/yandex/pay/base/api/MerchantName;", "name", "Lcom/yandex/pay/base/api/MerchantUrl;", "url", "<init>", "(Lcom/yandex/pay/base/api/MerchantId;Lcom/yandex/pay/base/api/MerchantName;Lcom/yandex/pay/base/api/MerchantUrl;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/base/api/MerchantId;", "()Lcom/yandex/pay/base/api/MerchantId;", "b", "Lcom/yandex/pay/base/api/MerchantName;", "()Lcom/yandex/pay/base/api/MerchantName;", "c", "Lcom/yandex/pay/base/api/MerchantUrl;", "()Lcom/yandex/pay/base/api/MerchantUrl;", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MerchantData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MerchantData> CREATOR = new C13441a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final MerchantId id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final MerchantName name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final MerchantUrl url;

    /* renamed from: com.yandex.pay.base.api.MerchantData$a */
    public static final class C13441a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MerchantData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MerchantData(MerchantId.CREATOR.createFromParcel(parcel), MerchantName.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : MerchantUrl.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MerchantData[] newArray(int i11) {
            return new MerchantData[i11];
        }
    }

    public MerchantData(MerchantId id2, MerchantName name, MerchantUrl merchantUrl) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = id2;
        this.name = name;
        this.url = merchantUrl;
    }

    /* renamed from: a, reason: from getter */
    public final MerchantId getId() {
        return this.id;
    }

    /* renamed from: b, reason: from getter */
    public final MerchantName getName() {
        return this.name;
    }

    /* renamed from: c, reason: from getter */
    public final MerchantUrl getUrl() {
        return this.url;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantData)) {
            return false;
        }
        MerchantData merchantData = (MerchantData) other;
        return Intrinsics.areEqual(this.id, merchantData.id) && Intrinsics.areEqual(this.name, merchantData.name) && Intrinsics.areEqual(this.url, merchantData.url);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        MerchantUrl merchantUrl = this.url;
        return iHashCode + (merchantUrl == null ? 0 : merchantUrl.hashCode());
    }

    public String toString() {
        return "MerchantData(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.id.writeToParcel(dest, flags);
        this.name.writeToParcel(dest, flags);
        MerchantUrl merchantUrl = this.url;
        if (merchantUrl == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            merchantUrl.writeToParcel(dest, flags);
        }
    }
}
