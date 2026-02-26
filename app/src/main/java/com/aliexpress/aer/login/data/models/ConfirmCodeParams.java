package com.aliexpress.aer.login.data.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.dto.LoginVerificationChannel;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bJt\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b \u0010\u001bJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u00104\u001a\u0004\b5\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b:\u00104\u001a\u0004\b6\u0010\u001bR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b<\u0010\u001fR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b0\u0010\u001fR\u0015\u0010?\u001a\u00060\u0005j\u0002`>8F¢\u0006\u0006\u001a\u0004\b;\u0010\u001fR\u0015\u0010B\u001a\u00060\u0005j\u0002`@8F¢\u0006\u0006\u001a\u0004\bA\u0010\u001fR\u0015\u0010D\u001a\u00060\u0005j\u0002`@8F¢\u0006\u0006\u001a\u0004\bC\u0010\u001f¨\u0006E"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/ConfirmCodeParams;", "Landroid/os/Parcelable;", "", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "phone", "", "safeTicket", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "channel", "", "resendVerificationChannels", "", "resendIntervalSec", "Lcom/aliexpress/aer/login/tools/EntrySource;", "entrySource", "codeLength", "sessionId", "bindFlowSessionId", "<init>", "(Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;Ljava/util/List;ILcom/aliexpress/aer/login/tools/EntrySource;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "a", "(Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;Ljava/util/List;ILcom/aliexpress/aer/login/tools/EntrySource;ILjava/lang/String;Ljava/lang/String;)Lcom/aliexpress/aer/login/data/models/ConfirmCodeParams;", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "l", "()Lcom/aliexpress/aer/login/tools/dto/Credential$Phone;", "b", "Ljava/lang/String;", "p", "c", "Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "e", "()Lcom/aliexpress/aer/login/tools/dto/LoginVerificationChannel;", "d", "Ljava/util/List;", "o", "()Ljava/util/List;", "I", "n", "f", "Lcom/aliexpress/aer/login/tools/EntrySource;", "j", "()Lcom/aliexpress/aer/login/tools/EntrySource;", "g", "h", "u", "i", "Lcom/aliexpress/aer/login/tools/CountryNumber;", "countryNumber", "Lcom/aliexpress/aer/login/tools/PhoneNumber;", "m", "phoneNumber", MtopJSBridge.MtopJSParam.f38572V, "unformattedPhone", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConfirmCodeParams implements Parcelable, Cloneable {

    @NotNull
    public static final Parcelable.Creator<ConfirmCodeParams> CREATOR = new C5653a();

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Credential.Phone phone;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String safeTicket;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final LoginVerificationChannel channel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List resendVerificationChannels;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int resendIntervalSec;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EntrySource entrySource;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int codeLength;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String sessionId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String bindFlowSessionId;

    /* renamed from: com.aliexpress.aer.login.data.models.ConfirmCodeParams$a */
    public static final class C5653a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Credential.Phone phone = (Credential.Phone) parcel.readParcelable(ConfirmCodeParams.class.getClassLoader());
            String string = parcel.readString();
            LoginVerificationChannel loginVerificationChannelValueOf = LoginVerificationChannel.valueOf(parcel.readString());
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(LoginVerificationChannel.valueOf(parcel.readString()));
            }
            return new ConfirmCodeParams(phone, string, loginVerificationChannelValueOf, arrayList, parcel.readInt(), EntrySource.valueOf(parcel.readString()), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ConfirmCodeParams[] newArray(int i11) {
            return new ConfirmCodeParams[i11];
        }
    }

    public ConfirmCodeParams(Credential.Phone phone, String safeTicket, LoginVerificationChannel channel, List resendVerificationChannels, int i11, EntrySource entrySource, int i12, String str, String str2) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(safeTicket, "safeTicket");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(resendVerificationChannels, "resendVerificationChannels");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        this.phone = phone;
        this.safeTicket = safeTicket;
        this.channel = channel;
        this.resendVerificationChannels = resendVerificationChannels;
        this.resendIntervalSec = i11;
        this.entrySource = entrySource;
        this.codeLength = i12;
        this.sessionId = str;
        this.bindFlowSessionId = str2;
    }

    /* renamed from: c */
    public static /* synthetic */ ConfirmCodeParams m22683c(ConfirmCodeParams confirmCodeParams, Credential.Phone phone, String str, LoginVerificationChannel loginVerificationChannel, List list, int i11, EntrySource entrySource, int i12, String str2, String str3, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            phone = confirmCodeParams.phone;
        }
        if ((i13 & 2) != 0) {
            str = confirmCodeParams.safeTicket;
        }
        if ((i13 & 4) != 0) {
            loginVerificationChannel = confirmCodeParams.channel;
        }
        if ((i13 & 8) != 0) {
            list = confirmCodeParams.resendVerificationChannels;
        }
        if ((i13 & 16) != 0) {
            i11 = confirmCodeParams.resendIntervalSec;
        }
        if ((i13 & 32) != 0) {
            entrySource = confirmCodeParams.entrySource;
        }
        if ((i13 & 64) != 0) {
            i12 = confirmCodeParams.codeLength;
        }
        if ((i13 & 128) != 0) {
            str2 = confirmCodeParams.sessionId;
        }
        if ((i13 & 256) != 0) {
            str3 = confirmCodeParams.bindFlowSessionId;
        }
        String str4 = str2;
        String str5 = str3;
        EntrySource entrySource2 = entrySource;
        int i14 = i12;
        int i15 = i11;
        LoginVerificationChannel loginVerificationChannel2 = loginVerificationChannel;
        return confirmCodeParams.m22684a(phone, str, loginVerificationChannel2, list, i15, entrySource2, i14, str4, str5);
    }

    /* renamed from: a */
    public final ConfirmCodeParams m22684a(Credential.Phone phone, String safeTicket, LoginVerificationChannel channel, List resendVerificationChannels, int resendIntervalSec, EntrySource entrySource, int codeLength, String sessionId, String bindFlowSessionId) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(safeTicket, "safeTicket");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(resendVerificationChannels, "resendVerificationChannels");
        Intrinsics.checkNotNullParameter(entrySource, "entrySource");
        return new ConfirmCodeParams(phone, safeTicket, channel, resendVerificationChannels, resendIntervalSec, entrySource, codeLength, sessionId, bindFlowSessionId);
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: d, reason: from getter */
    public final String getBindFlowSessionId() {
        return this.bindFlowSessionId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final LoginVerificationChannel getChannel() {
        return this.channel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfirmCodeParams)) {
            return false;
        }
        ConfirmCodeParams confirmCodeParams = (ConfirmCodeParams) other;
        return Intrinsics.areEqual(this.phone, confirmCodeParams.phone) && Intrinsics.areEqual(this.safeTicket, confirmCodeParams.safeTicket) && this.channel == confirmCodeParams.channel && Intrinsics.areEqual(this.resendVerificationChannels, confirmCodeParams.resendVerificationChannels) && this.resendIntervalSec == confirmCodeParams.resendIntervalSec && this.entrySource == confirmCodeParams.entrySource && this.codeLength == confirmCodeParams.codeLength && Intrinsics.areEqual(this.sessionId, confirmCodeParams.sessionId) && Intrinsics.areEqual(this.bindFlowSessionId, confirmCodeParams.bindFlowSessionId);
    }

    /* renamed from: f, reason: from getter */
    public final int getCodeLength() {
        return this.codeLength;
    }

    /* renamed from: h */
    public final String m22688h() {
        return this.phone.getPhoneInfo().getCountryCode();
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.phone.hashCode() * 31) + this.safeTicket.hashCode()) * 31) + this.channel.hashCode()) * 31) + this.resendVerificationChannels.hashCode()) * 31) + this.resendIntervalSec) * 31) + this.entrySource.hashCode()) * 31) + this.codeLength) * 31;
        String str = this.sessionId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bindFlowSessionId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    /* renamed from: j, reason: from getter */
    public final EntrySource getEntrySource() {
        return this.entrySource;
    }

    /* renamed from: l, reason: from getter */
    public final Credential.Phone getPhone() {
        return this.phone;
    }

    /* renamed from: m */
    public final String m22691m() {
        return this.phone.getPhoneInfo().getPhoneNumber();
    }

    /* renamed from: n, reason: from getter */
    public final int getResendIntervalSec() {
        return this.resendIntervalSec;
    }

    /* renamed from: o, reason: from getter */
    public final List getResendVerificationChannels() {
        return this.resendVerificationChannels;
    }

    /* renamed from: p, reason: from getter */
    public final String getSafeTicket() {
        return this.safeTicket;
    }

    public String toString() {
        return "ConfirmCodeParams(phone=" + this.phone + ", safeTicket=" + this.safeTicket + ", channel=" + this.channel + ", resendVerificationChannels=" + this.resendVerificationChannels + ", resendIntervalSec=" + this.resendIntervalSec + ", entrySource=" + this.entrySource + ", codeLength=" + this.codeLength + ", sessionId=" + this.sessionId + ", bindFlowSessionId=" + this.bindFlowSessionId + ")";
    }

    /* renamed from: u, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: v */
    public final String m22696v() {
        return this.phone.getUnformattedPhone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.phone, flags);
        dest.writeString(this.safeTicket);
        dest.writeString(this.channel.name());
        List list = this.resendVerificationChannels;
        dest.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dest.writeString(((LoginVerificationChannel) it.next()).name());
        }
        dest.writeInt(this.resendIntervalSec);
        dest.writeString(this.entrySource.name());
        dest.writeInt(this.codeLength);
        dest.writeString(this.sessionId);
        dest.writeString(this.bindFlowSessionId);
    }

    public /* synthetic */ ConfirmCodeParams(Credential.Phone phone, String str, LoginVerificationChannel loginVerificationChannel, List list, int i11, EntrySource entrySource, int i12, String str2, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(phone, str, loginVerificationChannel, list, i11, entrySource, i12, (i13 & 128) != 0 ? null : str2, (i13 & 256) != 0 ? null : str3);
    }
}
