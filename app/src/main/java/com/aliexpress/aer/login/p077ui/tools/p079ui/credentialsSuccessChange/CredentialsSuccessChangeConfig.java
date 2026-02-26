package com.aliexpress.aer.login.p077ui.tools.p079ui.credentialsSuccessChange;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/credentialsSuccessChange/CredentialsSuccessChangeConfig;", "Landroid/os/Parcelable;", "", "credentialsSuccessChangeTitle", "credentialsSuccessChangeSubtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CredentialsSuccessChangeConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CredentialsSuccessChangeConfig> CREATOR = new C6910a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String credentialsSuccessChangeTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String credentialsSuccessChangeSubtitle;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.credentialsSuccessChange.CredentialsSuccessChangeConfig$a */
    public static final class C6910a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CredentialsSuccessChangeConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CredentialsSuccessChangeConfig(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CredentialsSuccessChangeConfig[] newArray(int i11) {
            return new CredentialsSuccessChangeConfig[i11];
        }
    }

    public CredentialsSuccessChangeConfig(String credentialsSuccessChangeTitle, String str) {
        Intrinsics.checkNotNullParameter(credentialsSuccessChangeTitle, "credentialsSuccessChangeTitle");
        this.credentialsSuccessChangeTitle = credentialsSuccessChangeTitle;
        this.credentialsSuccessChangeSubtitle = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getCredentialsSuccessChangeSubtitle() {
        return this.credentialsSuccessChangeSubtitle;
    }

    /* renamed from: b, reason: from getter */
    public final String getCredentialsSuccessChangeTitle() {
        return this.credentialsSuccessChangeTitle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CredentialsSuccessChangeConfig)) {
            return false;
        }
        CredentialsSuccessChangeConfig credentialsSuccessChangeConfig = (CredentialsSuccessChangeConfig) other;
        return Intrinsics.areEqual(this.credentialsSuccessChangeTitle, credentialsSuccessChangeConfig.credentialsSuccessChangeTitle) && Intrinsics.areEqual(this.credentialsSuccessChangeSubtitle, credentialsSuccessChangeConfig.credentialsSuccessChangeSubtitle);
    }

    public int hashCode() {
        int iHashCode = this.credentialsSuccessChangeTitle.hashCode() * 31;
        String str = this.credentialsSuccessChangeSubtitle;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CredentialsSuccessChangeConfig(credentialsSuccessChangeTitle=" + this.credentialsSuccessChangeTitle + ", credentialsSuccessChangeSubtitle=" + this.credentialsSuccessChangeSubtitle + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.credentialsSuccessChangeTitle);
        dest.writeString(this.credentialsSuccessChangeSubtitle);
    }
}
