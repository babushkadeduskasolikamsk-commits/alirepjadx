package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.ConfirmCodeAnalytics;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.BaseConfirmCodeViewModel;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0002-.B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b%\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010+\u001a\u0004\b\u001f\u0010,¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig;", "Landroid/os/Parcelable;", "", "requestKey", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel$ViewModelConfig;", "viewModelConfig", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;", "textConfig", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "analytics", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel$ViewModelConfig;Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel$ViewModelConfig;", "d", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel$ViewModelConfig;", "c", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "e", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeViewModelFactory;", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "()Lcom/aliexpress/aer/login/ui/tools/ui/analytics/ConfirmCodeAnalytics;", "TextConfig", "Texts", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConfirmCodeConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ConfirmCodeConfig> CREATOR = new C6781a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String requestKey;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ConfirmCodeViewModelFactory viewModelFactory;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TextConfig textConfig;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ConfirmCodeAnalytics analytics;

    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$TextConfig;", "Landroid/os/Parcelable;", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "S1", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "", "S", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)I", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface TextConfig extends Parcelable {
        /* renamed from: S */
        int mo26090S(VerificationChannel channel);

        /* renamed from: S1 */
        Texts mo26091S1(VerificationChannel channel);
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeConfig$Texts;", "Landroid/os/Parcelable;", "", "s", "()I", "titleText", "G1", "subTitleText", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public interface Texts extends Parcelable {
        /* renamed from: G1 */
        int getSubTitleText();

        /* renamed from: s */
        int getTitleText();
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.ConfirmCodeConfig$a */
    public static final class C6781a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConfirmCodeConfig(parcel.readString(), BaseConfirmCodeViewModel.ViewModelConfig.CREATOR.createFromParcel(parcel), (ConfirmCodeViewModelFactory) parcel.readParcelable(ConfirmCodeConfig.class.getClassLoader()), (TextConfig) parcel.readParcelable(ConfirmCodeConfig.class.getClassLoader()), (ConfirmCodeAnalytics) parcel.readParcelable(ConfirmCodeConfig.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeConfig[] newArray(int i11) {
            return new ConfirmCodeConfig[i11];
        }
    }

    public ConfirmCodeConfig(String requestKey, BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig, ConfirmCodeViewModelFactory viewModelFactory, TextConfig textConfig, ConfirmCodeAnalytics confirmCodeAnalytics) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        this.requestKey = requestKey;
        this.viewModelConfig = viewModelConfig;
        this.viewModelFactory = viewModelFactory;
        this.textConfig = textConfig;
        this.analytics = confirmCodeAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ConfirmCodeAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getRequestKey() {
        return this.requestKey;
    }

    /* renamed from: c, reason: from getter */
    public final TextConfig getTextConfig() {
        return this.textConfig;
    }

    /* renamed from: d, reason: from getter */
    public final BaseConfirmCodeViewModel.ViewModelConfig getViewModelConfig() {
        return this.viewModelConfig;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final ConfirmCodeViewModelFactory getViewModelFactory() {
        return this.viewModelFactory;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmCodeConfig)) {
            return false;
        }
        ConfirmCodeConfig confirmCodeConfig = (ConfirmCodeConfig) other;
        return Intrinsics.areEqual(this.requestKey, confirmCodeConfig.requestKey) && Intrinsics.areEqual(this.viewModelConfig, confirmCodeConfig.viewModelConfig) && Intrinsics.areEqual(this.viewModelFactory, confirmCodeConfig.viewModelFactory) && Intrinsics.areEqual(this.textConfig, confirmCodeConfig.textConfig) && Intrinsics.areEqual(this.analytics, confirmCodeConfig.analytics);
    }

    public int hashCode() {
        int iHashCode = ((((((this.requestKey.hashCode() * 31) + this.viewModelConfig.hashCode()) * 31) + this.viewModelFactory.hashCode()) * 31) + this.textConfig.hashCode()) * 31;
        ConfirmCodeAnalytics confirmCodeAnalytics = this.analytics;
        return iHashCode + (confirmCodeAnalytics == null ? 0 : confirmCodeAnalytics.hashCode());
    }

    public String toString() {
        return "ConfirmCodeConfig(requestKey=" + this.requestKey + ", viewModelConfig=" + this.viewModelConfig + ", viewModelFactory=" + this.viewModelFactory + ", textConfig=" + this.textConfig + ", analytics=" + this.analytics + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.requestKey);
        this.viewModelConfig.writeToParcel(dest, flags);
        dest.writeParcelable(this.viewModelFactory, flags);
        dest.writeParcelable(this.textConfig, flags);
        dest.writeParcelable(this.analytics, flags);
    }

    public /* synthetic */ ConfirmCodeConfig(String str, BaseConfirmCodeViewModel.ViewModelConfig viewModelConfig, ConfirmCodeViewModelFactory confirmCodeViewModelFactory, TextConfig textConfig, ConfirmCodeAnalytics confirmCodeAnalytics, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "not_defined" : str, viewModelConfig, confirmCodeViewModelFactory, (i11 & 8) != 0 ? new ConfirmCodeTextConfig() : textConfig, (i11 & 16) != 0 ? null : confirmCodeAnalytics);
    }
}
