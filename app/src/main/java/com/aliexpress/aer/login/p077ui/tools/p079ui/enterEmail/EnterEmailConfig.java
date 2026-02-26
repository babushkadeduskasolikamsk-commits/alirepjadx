package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001%B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b \u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig;", "Landroid/os/Parcelable;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;", "uiConfig", "", "flowSessionId", "presetEmail", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModelFactory;", "viewModelFactory", "<init>", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModelFactory;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;", "c", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;", "b", "Ljava/lang/String;", "d", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModelFactory;", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailViewModelFactory;", "UiConfig", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EnterEmailConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<EnterEmailConfig> CREATOR = new C6926a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final UiConfig uiConfig;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String flowSessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String presetEmail;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnterEmailViewModelFactory viewModelFactory;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;", "Landroid/os/Parcelable;", "", "s", "()I", "titleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface UiConfig extends Parcelable {
        /* renamed from: s */
        int mo19381s();
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailConfig$a */
    public static final class C6926a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EnterEmailConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EnterEmailConfig((UiConfig) parcel.readParcelable(EnterEmailConfig.class.getClassLoader()), parcel.readString(), parcel.readString(), (EnterEmailViewModelFactory) parcel.readParcelable(EnterEmailConfig.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final EnterEmailConfig[] newArray(int i11) {
            return new EnterEmailConfig[i11];
        }
    }

    public EnterEmailConfig(UiConfig uiConfig, String flowSessionId, String str, EnterEmailViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        this.uiConfig = uiConfig;
        this.flowSessionId = flowSessionId;
        this.presetEmail = str;
        this.viewModelFactory = viewModelFactory;
    }

    /* renamed from: a, reason: from getter */
    public final String getFlowSessionId() {
        return this.flowSessionId;
    }

    /* renamed from: b, reason: from getter */
    public final String getPresetEmail() {
        return this.presetEmail;
    }

    /* renamed from: c, reason: from getter */
    public final UiConfig getUiConfig() {
        return this.uiConfig;
    }

    /* renamed from: d, reason: from getter */
    public final EnterEmailViewModelFactory getViewModelFactory() {
        return this.viewModelFactory;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnterEmailConfig)) {
            return false;
        }
        EnterEmailConfig enterEmailConfig = (EnterEmailConfig) other;
        return Intrinsics.areEqual(this.uiConfig, enterEmailConfig.uiConfig) && Intrinsics.areEqual(this.flowSessionId, enterEmailConfig.flowSessionId) && Intrinsics.areEqual(this.presetEmail, enterEmailConfig.presetEmail) && Intrinsics.areEqual(this.viewModelFactory, enterEmailConfig.viewModelFactory);
    }

    public int hashCode() {
        int iHashCode = ((this.uiConfig.hashCode() * 31) + this.flowSessionId.hashCode()) * 31;
        String str = this.presetEmail;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.viewModelFactory.hashCode();
    }

    public String toString() {
        return "EnterEmailConfig(uiConfig=" + this.uiConfig + ", flowSessionId=" + this.flowSessionId + ", presetEmail=" + this.presetEmail + ", viewModelFactory=" + this.viewModelFactory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.uiConfig, flags);
        dest.writeString(this.flowSessionId);
        dest.writeString(this.presetEmail);
        dest.writeParcelable(this.viewModelFactory, flags);
    }
}
