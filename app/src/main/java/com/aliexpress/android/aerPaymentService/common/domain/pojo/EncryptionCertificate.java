package com.aliexpress.android.aerPaymentService.common.domain.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0004HÆ\u0003J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/android/aerPaymentService/common/domain/pojo/EncryptionCertificate;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "cert", "", "fingerprint", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCert", "()Ljava/lang/String;", "getFingerprint", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", Constants.KEY_FLAGS, "module-aer-payment-service_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EncryptionCertificate implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<EncryptionCertificate> CREATOR = new Creator();

    @NotNull
    private final String cert;

    @NotNull
    private final String fingerprint;

    @Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Creator implements Parcelable.Creator<EncryptionCertificate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EncryptionCertificate createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EncryptionCertificate(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EncryptionCertificate[] newArray(int i11) {
            return new EncryptionCertificate[i11];
        }
    }

    public EncryptionCertificate(@NotNull String cert, @NotNull String fingerprint) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        this.cert = cert;
        this.fingerprint = fingerprint;
    }

    public static /* synthetic */ EncryptionCertificate copy$default(EncryptionCertificate encryptionCertificate, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = encryptionCertificate.cert;
        }
        if ((i11 & 2) != 0) {
            str2 = encryptionCertificate.fingerprint;
        }
        return encryptionCertificate.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCert() {
        return this.cert;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFingerprint() {
        return this.fingerprint;
    }

    @NotNull
    public final EncryptionCertificate copy(@NotNull String cert, @NotNull String fingerprint) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        return new EncryptionCertificate(cert, fingerprint);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncryptionCertificate)) {
            return false;
        }
        EncryptionCertificate encryptionCertificate = (EncryptionCertificate) other;
        return Intrinsics.areEqual(this.cert, encryptionCertificate.cert) && Intrinsics.areEqual(this.fingerprint, encryptionCertificate.fingerprint);
    }

    @NotNull
    public final String getCert() {
        return this.cert;
    }

    @NotNull
    public final String getFingerprint() {
        return this.fingerprint;
    }

    public int hashCode() {
        return (this.cert.hashCode() * 31) + this.fingerprint.hashCode();
    }

    @NotNull
    public String toString() {
        return "EncryptionCertificate(cert=" + this.cert + ", fingerprint=" + this.fingerprint + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.cert);
        dest.writeString(this.fingerprint);
    }
}
