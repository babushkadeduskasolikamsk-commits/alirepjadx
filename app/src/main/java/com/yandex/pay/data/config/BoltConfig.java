package com.yandex.pay.data.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.base.core.models.config.BaseConfig;
import com.yandex.pay.core.network.models.environment.Environment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u0000 12\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010+\u001a\b\u0012\u0004\u0012\u00020$0#8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b)\u0010*\u001a\u0004\b'\u0010(R&\u00100\u001a\b\u0012\u0004\u0012\u00020,0#8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b-\u0010&\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010(¨\u00062"}, m57991d2 = {"Lcom/yandex/pay/data/config/BoltConfig;", "Lcom/yandex/pay/base/core/models/config/BaseConfig;", "Lcom/yandex/pay/base/api/MerchantData;", "merchantData", "Lcom/yandex/pay/core/network/models/environment/Environment;", "environment", "<init>", "(Lcom/yandex/pay/base/api/MerchantData;Lcom/yandex/pay/core/network/models/environment/Environment;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/yandex/pay/base/api/MerchantData;", "s0", "()Lcom/yandex/pay/base/api/MerchantData;", "b", "Lcom/yandex/pay/core/network/models/environment/Environment;", "U", "()Lcom/yandex/pay/core/network/models/environment/Environment;", "", "Lcom/yandex/pay/base/core/models/cards/AuthMethod;", "c", "Ljava/util/List;", "getAllowedAuthMethods", "()Ljava/util/List;", "getAllowedAuthMethods$annotations", "()V", "allowedAuthMethods", "Lcom/yandex/pay/base/core/models/cards/CardNetwork;", "d", "getAllowedCardNetworks", "getAllowedCardNetworks$annotations", "allowedCardNetworks", "CREATOR", "core-models_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BoltConfig implements BaseConfig {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final MerchantData merchantData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Environment environment;

    /* renamed from: c, reason: from kotlin metadata */
    public final List allowedAuthMethods;

    /* renamed from: d, reason: from kotlin metadata */
    public final List allowedCardNetworks;

    /* renamed from: com.yandex.pay.data.config.BoltConfig$a, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BoltConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BoltConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BoltConfig[] newArray(int i11) {
            return new BoltConfig[i11];
        }

        public Companion() {
        }
    }

    public BoltConfig(MerchantData merchantData, Environment environment) {
        Intrinsics.checkNotNullParameter(merchantData, "merchantData");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.merchantData = merchantData;
        this.environment = environment;
        this.allowedAuthMethods = CollectionsKt.emptyList();
        this.allowedCardNetworks = CollectionsKt.emptyList();
    }

    @Override // com.yandex.pay.base.core.models.config.BaseConfig
    /* renamed from: U, reason: from getter */
    public Environment getEnvironment() {
        return this.environment;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoltConfig)) {
            return false;
        }
        BoltConfig boltConfig = (BoltConfig) other;
        return Intrinsics.areEqual(this.merchantData, boltConfig.merchantData) && this.environment == boltConfig.environment;
    }

    public int hashCode() {
        return (this.merchantData.hashCode() * 31) + this.environment.hashCode();
    }

    @Override // com.yandex.pay.base.core.models.config.BaseConfig
    /* renamed from: s0, reason: from getter */
    public MerchantData getMerchantData() {
        return this.merchantData;
    }

    public String toString() {
        return "BoltConfig(merchantData=" + this.merchantData + ", environment=" + this.environment + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(getMerchantData(), flags);
        parcel.writeString(getEnvironment().name());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BoltConfig(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(MerchantData.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable);
        String string = parcel.readString();
        Intrinsics.checkNotNull(string);
        this((MerchantData) parcelable, Environment.valueOf(string));
    }
}
