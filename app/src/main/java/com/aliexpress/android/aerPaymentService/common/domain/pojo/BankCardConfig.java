package com.aliexpress.android.aerPaymentService.common.domain.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BY\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0\u0006HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003JY\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010'\u001a\u00020(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020(HÖ\u0001J\t\u0010.\u001a\u00020\u0004HÖ\u0001J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020(R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u001b8F¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u00064"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/BankCardConfig;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "paymentChannel", "", "cardNetworks", "", "cacheCardUrl", "cardEncryptionKeys", "Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/CardEncryptionKey;", "encryptionCertificate", "Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/EncryptionCertificate;", "aliPayTokenizationParams", "Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/AliPayTokenizationParams;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/EncryptionCertificate;Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/AliPayTokenizationParams;)V", "getPaymentChannel", "()Ljava/lang/String;", "getCardNetworks", "()Ljava/util/List;", "getCacheCardUrl", "getCardEncryptionKeys", "getEncryptionCertificate", "()Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/EncryptionCertificate;", "getAliPayTokenizationParams", "()Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/AliPayTokenizationParams;", "parsedPaymentChannel", "Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/PaymentChannel;", "getParsedPaymentChannel$annotations", "()V", "getParsedPaymentChannel", "()Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/PaymentChannel;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class BankCardConfig implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<BankCardConfig> CREATOR = new Creator();

    @Nullable
    private final AliPayTokenizationParams aliPayTokenizationParams;

    @SerializedName(alternate = {"cacheCardUrl"}, value = "cache_card_url")
    @Nullable
    private final String cacheCardUrl;

    @SerializedName(alternate = {"cardEncryptionKeys"}, value = "card_encryption_keys")
    @NotNull
    private final List<CardEncryptionKey> cardEncryptionKeys;

    @SerializedName(alternate = {"cardNetworks"}, value = "card_networks")
    @NotNull
    private final List<String> cardNetworks;

    @SerializedName(alternate = {"encryptionCertificate"}, value = "encryption_certificate")
    @Nullable
    private final EncryptionCertificate encryptionCertificate;

    @SerializedName(alternate = {"paymentChannel"}, value = "payment_channel")
    @Nullable
    private final String paymentChannel;

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Creator implements Parcelable.Creator<BankCardConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankCardConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(CardEncryptionKey.CREATOR.createFromParcel(parcel));
            }
            return new BankCardConfig(string, arrayListCreateStringArrayList, string2, arrayList, parcel.readInt() == 0 ? null : EncryptionCertificate.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? AliPayTokenizationParams.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final BankCardConfig[] newArray(int i11) {
            return new BankCardConfig[i11];
        }
    }

    @JvmOverloads
    public BankCardConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ BankCardConfig copy$default(BankCardConfig bankCardConfig, String str, List list, String str2, List list2, EncryptionCertificate encryptionCertificate, AliPayTokenizationParams aliPayTokenizationParams, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bankCardConfig.paymentChannel;
        }
        if ((i11 & 2) != 0) {
            list = bankCardConfig.cardNetworks;
        }
        if ((i11 & 4) != 0) {
            str2 = bankCardConfig.cacheCardUrl;
        }
        if ((i11 & 8) != 0) {
            list2 = bankCardConfig.cardEncryptionKeys;
        }
        if ((i11 & 16) != 0) {
            encryptionCertificate = bankCardConfig.encryptionCertificate;
        }
        if ((i11 & 32) != 0) {
            aliPayTokenizationParams = bankCardConfig.aliPayTokenizationParams;
        }
        EncryptionCertificate encryptionCertificate2 = encryptionCertificate;
        AliPayTokenizationParams aliPayTokenizationParams2 = aliPayTokenizationParams;
        return bankCardConfig.copy(str, list, str2, list2, encryptionCertificate2, aliPayTokenizationParams2);
    }

    public static /* synthetic */ void getParsedPaymentChannel$annotations() {
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getPaymentChannel() {
        return this.paymentChannel;
    }

    @NotNull
    public final List<String> component2() {
        return this.cardNetworks;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getCacheCardUrl() {
        return this.cacheCardUrl;
    }

    @NotNull
    public final List<CardEncryptionKey> component4() {
        return this.cardEncryptionKeys;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final EncryptionCertificate getEncryptionCertificate() {
        return this.encryptionCertificate;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final AliPayTokenizationParams getAliPayTokenizationParams() {
        return this.aliPayTokenizationParams;
    }

    @NotNull
    public final BankCardConfig copy(@Nullable String paymentChannel, @NotNull List<String> cardNetworks, @Nullable String cacheCardUrl, @NotNull List<CardEncryptionKey> cardEncryptionKeys, @Nullable EncryptionCertificate encryptionCertificate, @Nullable AliPayTokenizationParams aliPayTokenizationParams) {
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
        Intrinsics.checkNotNullParameter(cardEncryptionKeys, "cardEncryptionKeys");
        return new BankCardConfig(paymentChannel, cardNetworks, cacheCardUrl, cardEncryptionKeys, encryptionCertificate, aliPayTokenizationParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankCardConfig)) {
            return false;
        }
        BankCardConfig bankCardConfig = (BankCardConfig) other;
        return Intrinsics.areEqual(this.paymentChannel, bankCardConfig.paymentChannel) && Intrinsics.areEqual(this.cardNetworks, bankCardConfig.cardNetworks) && Intrinsics.areEqual(this.cacheCardUrl, bankCardConfig.cacheCardUrl) && Intrinsics.areEqual(this.cardEncryptionKeys, bankCardConfig.cardEncryptionKeys) && Intrinsics.areEqual(this.encryptionCertificate, bankCardConfig.encryptionCertificate) && Intrinsics.areEqual(this.aliPayTokenizationParams, bankCardConfig.aliPayTokenizationParams);
    }

    @Nullable
    public final AliPayTokenizationParams getAliPayTokenizationParams() {
        return this.aliPayTokenizationParams;
    }

    @Nullable
    public final String getCacheCardUrl() {
        return this.cacheCardUrl;
    }

    @NotNull
    public final List<CardEncryptionKey> getCardEncryptionKeys() {
        return this.cardEncryptionKeys;
    }

    @NotNull
    public final List<String> getCardNetworks() {
        return this.cardNetworks;
    }

    @Nullable
    public final EncryptionCertificate getEncryptionCertificate() {
        return this.encryptionCertificate;
    }

    @Nullable
    public final PaymentChannel getParsedPaymentChannel() {
        return PaymentChannel.INSTANCE.parse(this.paymentChannel);
    }

    @Nullable
    public final String getPaymentChannel() {
        return this.paymentChannel;
    }

    public int hashCode() {
        String str = this.paymentChannel;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.cardNetworks.hashCode()) * 31;
        String str2 = this.cacheCardUrl;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.cardEncryptionKeys.hashCode()) * 31;
        EncryptionCertificate encryptionCertificate = this.encryptionCertificate;
        int iHashCode3 = (iHashCode2 + (encryptionCertificate == null ? 0 : encryptionCertificate.hashCode())) * 31;
        AliPayTokenizationParams aliPayTokenizationParams = this.aliPayTokenizationParams;
        return iHashCode3 + (aliPayTokenizationParams != null ? aliPayTokenizationParams.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BankCardConfig(paymentChannel=" + this.paymentChannel + ", cardNetworks=" + this.cardNetworks + ", cacheCardUrl=" + this.cacheCardUrl + ", cardEncryptionKeys=" + this.cardEncryptionKeys + ", encryptionCertificate=" + this.encryptionCertificate + ", aliPayTokenizationParams=" + this.aliPayTokenizationParams + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.paymentChannel);
        dest.writeStringList(this.cardNetworks);
        dest.writeString(this.cacheCardUrl);
        List<CardEncryptionKey> list = this.cardEncryptionKeys;
        dest.writeInt(list.size());
        Iterator<CardEncryptionKey> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        EncryptionCertificate encryptionCertificate = this.encryptionCertificate;
        if (encryptionCertificate == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            encryptionCertificate.writeToParcel(dest, flags);
        }
        AliPayTokenizationParams aliPayTokenizationParams = this.aliPayTokenizationParams;
        if (aliPayTokenizationParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aliPayTokenizationParams.writeToParcel(dest, flags);
        }
    }

    @JvmOverloads
    public BankCardConfig(@Nullable String str) {
        this(str, null, null, null, null, null, 62, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardConfig(@Nullable String str, @NotNull List<String> cardNetworks) {
        this(str, cardNetworks, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardConfig(@Nullable String str, @NotNull List<String> cardNetworks, @Nullable String str2) {
        this(str, cardNetworks, str2, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardConfig(@Nullable String str, @NotNull List<String> cardNetworks, @Nullable String str2, @NotNull List<CardEncryptionKey> cardEncryptionKeys) {
        this(str, cardNetworks, str2, cardEncryptionKeys, null, null, 48, null);
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
        Intrinsics.checkNotNullParameter(cardEncryptionKeys, "cardEncryptionKeys");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardConfig(@Nullable String str, @NotNull List<String> cardNetworks, @Nullable String str2, @NotNull List<CardEncryptionKey> cardEncryptionKeys, @Nullable EncryptionCertificate encryptionCertificate) {
        this(str, cardNetworks, str2, cardEncryptionKeys, encryptionCertificate, null, 32, null);
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
        Intrinsics.checkNotNullParameter(cardEncryptionKeys, "cardEncryptionKeys");
    }

    @JvmOverloads
    public BankCardConfig(@Nullable String str, @NotNull List<String> cardNetworks, @Nullable String str2, @NotNull List<CardEncryptionKey> cardEncryptionKeys, @Nullable EncryptionCertificate encryptionCertificate, @Nullable AliPayTokenizationParams aliPayTokenizationParams) {
        Intrinsics.checkNotNullParameter(cardNetworks, "cardNetworks");
        Intrinsics.checkNotNullParameter(cardEncryptionKeys, "cardEncryptionKeys");
        this.paymentChannel = str;
        this.cardNetworks = cardNetworks;
        this.cacheCardUrl = str2;
        this.cardEncryptionKeys = cardEncryptionKeys;
        this.encryptionCertificate = encryptionCertificate;
        this.aliPayTokenizationParams = aliPayTokenizationParams;
    }

    public /* synthetic */ BankCardConfig(String str, List list, String str2, List list2, EncryptionCertificate encryptionCertificate, AliPayTokenizationParams aliPayTokenizationParams, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? CollectionsKt.emptyList() : list, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? CollectionsKt.emptyList() : list2, (i11 & 16) != 0 ? null : encryptionCertificate, (i11 & 32) != 0 ? null : aliPayTokenizationParams);
    }
}
