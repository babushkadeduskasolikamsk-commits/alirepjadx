package com.aliexpress.aer.change.p068ui.changeEmail.enterNewEmail;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.EnterEmailConfig;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import tk.AbstractC21890g;

@Parcelize
@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\r¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changeEmail/enterNewEmail/ChangeEnterEmailUiConfig;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterEmail/EnterEmailConfig$UiConfig;", "", "titleText", "<init>", "(I)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "s", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChangeEnterEmailUiConfig implements EnterEmailConfig.UiConfig {

    @NotNull
    public static final Parcelable.Creator<ChangeEnterEmailUiConfig> CREATOR = new C4641a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int titleText;

    /* renamed from: com.aliexpress.aer.change.ui.changeEmail.enterNewEmail.ChangeEnterEmailUiConfig$a */
    public static final class C4641a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChangeEnterEmailUiConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ChangeEnterEmailUiConfig(parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChangeEnterEmailUiConfig[] newArray(int i11) {
            return new ChangeEnterEmailUiConfig[i11];
        }
    }

    public ChangeEnterEmailUiConfig() {
        this(0, 1, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChangeEnterEmailUiConfig) && this.titleText == ((ChangeEnterEmailUiConfig) other).titleText;
    }

    /* renamed from: hashCode, reason: from getter */
    public int getTitleText() {
        return this.titleText;
    }

    @Override // com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailConfig.UiConfig
    /* renamed from: s */
    public int mo19381s() {
        return this.titleText;
    }

    public String toString() {
        return "ChangeEnterEmailUiConfig(titleText=" + this.titleText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.titleText);
    }

    public ChangeEnterEmailUiConfig(int i11) {
        this.titleText = i11;
    }

    public /* synthetic */ ChangeEnterEmailUiConfig(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? AbstractC21890g.f65198w : i11);
    }
}
