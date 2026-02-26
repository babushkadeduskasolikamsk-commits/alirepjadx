package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public interface ConfirmCodeFreshViewModel {
    /* renamed from: I */
    void mo23909I(String str, boolean z11);

    /* renamed from: L */
    void mo23910L(VerificationChannel verificationChannel);

    void clean();

    /* renamed from: i */
    long mo23911i();

    /* renamed from: j */
    void mo23912j(String str, String str2);

    /* renamed from: m */
    void mo23913m(ViewModelConfig viewModelConfig);

    /* renamed from: o */
    void mo23914o();

    /* renamed from: s */
    InterfaceC18308h1 mo23916s();

    @Parcelize
    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b'\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b)\u0010(\u001a\u0004\b!\u0010\u0015¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/createNewPassword/confirmcode/ConfirmCodeFreshViewModel$ViewModelConfig;", "Landroid/os/Parcelable;", "", "credential", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "resendCodeChannels", "flowSessionId", "", "resendIntervalSec", "codeLength", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/util/List;Ljava/lang/String;II)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/util/List;", "e", "()Ljava/util/List;", "d", "I", "f", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ViewModelConfig implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ViewModelConfig> CREATOR = new C6877a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String credential;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VerificationChannel channel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List resendCodeChannels;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String flowSessionId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int resendIntervalSec;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int codeLength;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel$ViewModelConfig$a */
        public static final class C6877a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ViewModelConfig createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                VerificationChannel verificationChannelValueOf = VerificationChannel.valueOf(parcel.readString());
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                int i12 = 0;
                while (true) {
                    String string2 = parcel.readString();
                    if (i12 == i11) {
                        return new ViewModelConfig(string, verificationChannelValueOf, arrayList, string2, parcel.readInt(), parcel.readInt());
                    }
                    arrayList.add(VerificationChannel.valueOf(string2));
                    i12++;
                }
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewModelConfig[] newArray(int i11) {
                return new ViewModelConfig[i11];
            }
        }

        public ViewModelConfig(String credential, VerificationChannel channel, List resendCodeChannels, String flowSessionId, int i11, int i12) {
            Intrinsics.checkNotNullParameter(credential, "credential");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(resendCodeChannels, "resendCodeChannels");
            Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
            this.credential = credential;
            this.channel = channel;
            this.resendCodeChannels = resendCodeChannels;
            this.flowSessionId = flowSessionId;
            this.resendIntervalSec = i11;
            this.codeLength = i12;
        }

        /* renamed from: a, reason: from getter */
        public final VerificationChannel getChannel() {
            return this.channel;
        }

        /* renamed from: b, reason: from getter */
        public final int getCodeLength() {
            return this.codeLength;
        }

        /* renamed from: c, reason: from getter */
        public final String getCredential() {
            return this.credential;
        }

        /* renamed from: d, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* renamed from: e, reason: from getter */
        public final List getResendCodeChannels() {
            return this.resendCodeChannels;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewModelConfig)) {
                return false;
            }
            ViewModelConfig viewModelConfig = (ViewModelConfig) other;
            return Intrinsics.areEqual(this.credential, viewModelConfig.credential) && this.channel == viewModelConfig.channel && Intrinsics.areEqual(this.resendCodeChannels, viewModelConfig.resendCodeChannels) && Intrinsics.areEqual(this.flowSessionId, viewModelConfig.flowSessionId) && this.resendIntervalSec == viewModelConfig.resendIntervalSec && this.codeLength == viewModelConfig.codeLength;
        }

        /* renamed from: f, reason: from getter */
        public final int getResendIntervalSec() {
            return this.resendIntervalSec;
        }

        public int hashCode() {
            return (((((((((this.credential.hashCode() * 31) + this.channel.hashCode()) * 31) + this.resendCodeChannels.hashCode()) * 31) + this.flowSessionId.hashCode()) * 31) + this.resendIntervalSec) * 31) + this.codeLength;
        }

        public String toString() {
            return "ViewModelConfig(credential=" + this.credential + ", channel=" + this.channel + ", resendCodeChannels=" + this.resendCodeChannels + ", flowSessionId=" + this.flowSessionId + ", resendIntervalSec=" + this.resendIntervalSec + ", codeLength=" + this.codeLength + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.credential);
            dest.writeString(this.channel.name());
            List list = this.resendCodeChannels;
            dest.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dest.writeString(((VerificationChannel) it.next()).name());
            }
            dest.writeString(this.flowSessionId);
            dest.writeInt(this.resendIntervalSec);
            dest.writeInt(this.codeLength);
        }

        public /* synthetic */ ViewModelConfig(String str, VerificationChannel verificationChannel, List list, String str2, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, verificationChannel, list, str2, (i13 & 16) != 0 ? 30 : i11, (i13 & 32) != 0 ? 6 : i12);
        }
    }
}
