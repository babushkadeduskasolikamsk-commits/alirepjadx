package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshConfig;", "Landroid/os/Parcelable;", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel$ViewModelConfig;", "viewModelConfig", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModelFactory;", "viewModelFactory", "<init>", "(Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel$ViewModelConfig;Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModelFactory;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel$ViewModelConfig;", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel$ViewModelConfig;", "b", "Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModelFactory;", "()Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModelFactory;", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConfirmCodeFreshConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ConfirmCodeFreshConfig> CREATOR = new C6870a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ConfirmCodeFreshViewModelFactory viewModelFactory;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshConfig$a */
    public static final class C6870a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeFreshConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ConfirmCodeFreshConfig(ConfirmCodeFreshViewModel.ViewModelConfig.CREATOR.createFromParcel(parcel), (ConfirmCodeFreshViewModelFactory) parcel.readParcelable(ConfirmCodeFreshConfig.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeFreshConfig[] newArray(int i11) {
            return new ConfirmCodeFreshConfig[i11];
        }
    }

    public ConfirmCodeFreshConfig(ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig, ConfirmCodeFreshViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
        this.viewModelConfig = viewModelConfig;
        this.viewModelFactory = viewModelFactory;
    }

    /* renamed from: a, reason: from getter */
    public final ConfirmCodeFreshViewModel.ViewModelConfig getViewModelConfig() {
        return this.viewModelConfig;
    }

    /* renamed from: b, reason: from getter */
    public final ConfirmCodeFreshViewModelFactory getViewModelFactory() {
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
        if (!(other instanceof ConfirmCodeFreshConfig)) {
            return false;
        }
        ConfirmCodeFreshConfig confirmCodeFreshConfig = (ConfirmCodeFreshConfig) other;
        return Intrinsics.areEqual(this.viewModelConfig, confirmCodeFreshConfig.viewModelConfig) && Intrinsics.areEqual(this.viewModelFactory, confirmCodeFreshConfig.viewModelFactory);
    }

    public int hashCode() {
        return (this.viewModelConfig.hashCode() * 31) + this.viewModelFactory.hashCode();
    }

    public String toString() {
        return "ConfirmCodeFreshConfig(viewModelConfig=" + this.viewModelConfig + ", viewModelFactory=" + this.viewModelFactory + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.viewModelConfig.writeToParcel(dest, flags);
        dest.writeParcelable(this.viewModelFactory, flags);
    }
}
