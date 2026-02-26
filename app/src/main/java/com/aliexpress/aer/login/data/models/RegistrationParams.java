package com.aliexpress.aer.login.data.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/RegistrationParams;", "Landroid/os/Parcelable;", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "phone", "", "flowSessionId", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "verificationChannel", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "b", "()Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "Ljava/lang/String;", "c", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RegistrationParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RegistrationParams> CREATOR = new C5668a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Credential.Phone phone;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String flowSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final VerificationChannel verificationChannel;

    /* renamed from: com.aliexpress.aer.login.data.models.RegistrationParams$a */
    public static final class C5668a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RegistrationParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RegistrationParams((Credential.Phone) parcel.readParcelable(RegistrationParams.class.getClassLoader()), parcel.readString(), VerificationChannel.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RegistrationParams[] newArray(int i11) {
            return new RegistrationParams[i11];
        }
    }

    public RegistrationParams(Credential.Phone phone, String flowSessionId, VerificationChannel verificationChannel) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(verificationChannel, "verificationChannel");
        this.phone = phone;
        this.flowSessionId = flowSessionId;
        this.verificationChannel = verificationChannel;
    }

    /* renamed from: a, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    /* renamed from: b, reason: from getter */
    public final Credential.Phone getPhone() {
        return this.phone;
    }

    /* renamed from: c, reason: from getter */
    public final VerificationChannel getVerificationChannel() {
        return this.verificationChannel;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegistrationParams)) {
            return false;
        }
        RegistrationParams registrationParams = (RegistrationParams) other;
        return Intrinsics.areEqual(this.phone, registrationParams.phone) && Intrinsics.areEqual(this.flowSessionId, registrationParams.flowSessionId) && this.verificationChannel == registrationParams.verificationChannel;
    }

    public int hashCode() {
        return (((this.phone.hashCode() * 31) + this.flowSessionId.hashCode()) * 31) + this.verificationChannel.hashCode();
    }

    public String toString() {
        return "RegistrationParams(phone=" + this.phone + ", flowSessionId=" + this.flowSessionId + ", verificationChannel=" + this.verificationChannel + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.phone, flags);
        dest.writeString(this.flowSessionId);
        dest.writeString(this.verificationChannel.name());
    }
}
