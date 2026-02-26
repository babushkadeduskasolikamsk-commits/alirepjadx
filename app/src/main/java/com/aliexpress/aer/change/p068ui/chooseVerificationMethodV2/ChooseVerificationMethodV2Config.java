package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/chooseVerificationMethodV2/ChooseVerificationMethodV2Config;", "Landroid/os/Parcelable;", "", "subtitle", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "flowType", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "getFlowType", "()Lcom/aliexpress/aer/change/data/models/InitVerifyConfigResponse$FlowType;", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChooseVerificationMethodV2Config implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ChooseVerificationMethodV2Config> CREATOR = new C4677a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String subtitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InitVerifyConfigResponse.FlowType flowType;

    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Config$a */
    public static final class C4677a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChooseVerificationMethodV2Config createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChooseVerificationMethodV2Config(parcel.readString(), InitVerifyConfigResponse.FlowType.valueOf(parcel.readString()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChooseVerificationMethodV2Config[] newArray(int i11) {
            return new ChooseVerificationMethodV2Config[i11];
        }
    }

    public ChooseVerificationMethodV2Config(String subtitle, InitVerifyConfigResponse.FlowType flowType) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.subtitle = subtitle;
        this.flowType = flowType;
    }

    /* renamed from: a, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChooseVerificationMethodV2Config)) {
            return false;
        }
        ChooseVerificationMethodV2Config chooseVerificationMethodV2Config = (ChooseVerificationMethodV2Config) other;
        return Intrinsics.areEqual(this.subtitle, chooseVerificationMethodV2Config.subtitle) && this.flowType == chooseVerificationMethodV2Config.flowType;
    }

    public int hashCode() {
        return (this.subtitle.hashCode() * 31) + this.flowType.hashCode();
    }

    public String toString() {
        return "ChooseVerificationMethodV2Config(subtitle=" + this.subtitle + ", flowType=" + this.flowType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.subtitle);
        dest.writeString(this.flowType.name());
    }
}
