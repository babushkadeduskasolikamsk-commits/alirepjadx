package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6803f0;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.tools.data.models.VerificationResendCodeData;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.dto.ResendCodeData;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p191el.C14268a;
import p334ji.AbstractC17521a;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.controls.VerificationController;

/* loaded from: classes4.dex */
public abstract class BaseConfirmCodeViewModel extends AbstractC17521a {

    /* renamed from: q */
    public static final C6780a f21604q = new C6780a(null);

    /* renamed from: i */
    public final InterfaceC5769n f21605i;

    /* renamed from: j */
    public final VerificationController f21606j;

    /* renamed from: k */
    public String f21607k;

    /* renamed from: l */
    public String f21608l;

    /* renamed from: m */
    public String f21609m;

    /* renamed from: n */
    public AbstractC6803f0 f21610n;

    /* renamed from: o */
    public VerificationChannel f21611o;

    /* renamed from: p */
    public String f21612p;

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeViewModel$a */
    public static final class C6780a {
        public /* synthetic */ C6780a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C6780a() {
        }
    }

    public BaseConfirmCodeViewModel(InterfaceC5769n verificationResendCodeRepository, VerificationController libverifyController) {
        Intrinsics.checkNotNullParameter(verificationResendCodeRepository, "verificationResendCodeRepository");
        Intrinsics.checkNotNullParameter(libverifyController, "libverifyController");
        this.f21605i = verificationResendCodeRepository;
        this.f21606j = libverifyController;
        this.f21611o = VerificationChannel.CALL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m0 */
    public final void m26056m0(VerificationChannel verificationChannel, VerificationResendCodeData verificationResendCodeData) {
        Integer resendIntervalSec;
        String flowSessionId = verificationResendCodeData.getFlowSessionId();
        if (flowSessionId == null) {
            flowSessionId = "";
        }
        m26073u0(flowSessionId);
        InterfaceC6812n interfaceC6812n = (InterfaceC6812n) mo19562h();
        ResendCodeData resendCodeData = verificationResendCodeData.getResendCodeData();
        List<VerificationChannel> resendChannels = resendCodeData != null ? resendCodeData.getResendChannels() : null;
        String strM26060f0 = m26060f0();
        Integer codeLength = verificationResendCodeData.getCodeLength();
        interfaceC6812n.mo26033S(new C6805g0(verificationChannel, resendChannels, strM26060f0, codeLength != null ? codeLength.intValue() : 6));
        C14268a c14268a = C14268a.f42108a;
        String strM26060f02 = m26060f0();
        ResendCodeData resendCodeData2 = verificationResendCodeData.getResendCodeData();
        c14268a.m50355e(strM26060f02, verificationChannel, (resendCodeData2 == null || (resendIntervalSec = resendCodeData2.getResendIntervalSec()) == null) ? 30 : resendIntervalSec.intValue());
        m26077y0(m26060f0(), verificationChannel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n0 */
    public final void m26057n0(InterfaceC5769n.a.AbstractC23640a abstractC23640a) {
        if (abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) {
            ((InterfaceC6812n) mo19562h()).mo26037t0(new AbstractC6819u.c(((InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b) abstractC23640a).mo23261a()));
        } else {
            if (!(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.b) && !(abstractC23640a instanceof InterfaceC5769n.a.AbstractC23640a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            ((InterfaceC6812n) mo19562h()).mo26034b().invoke(abstractC23640a.mo23261a());
        }
        ((InterfaceC6812n) mo19562h()).mo26039y1(AbstractC6803f0.a.f21656a);
    }

    /* renamed from: r0 */
    private final void m26058r0(VerificationChannel verificationChannel) {
        ((InterfaceC6812n) mo19562h()).mo26039y1(AbstractC6803f0.b.f21657a);
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseConfirmCodeViewModel$requestCodeAgain$1(this, verificationChannel, null), 3, null);
    }

    /* renamed from: e0 */
    public final void m26059e0(String str) {
        if (this.f21611o == VerificationChannel.LIBVERIFY) {
            this.f21606j.m67834j0(str);
        } else {
            mo19364z0(str);
        }
    }

    /* renamed from: f0 */
    public final String m26060f0() {
        String str = this.f21609m;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("credential");
        return null;
    }

    /* renamed from: g0 */
    public final VerificationChannel m26061g0() {
        return this.f21611o;
    }

    /* renamed from: h0 */
    public final AbstractC6803f0 m26062h0() {
        AbstractC6803f0 abstractC6803f0 = this.f21610n;
        if (abstractC6803f0 != null) {
            return abstractC6803f0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentTimerState");
        return null;
    }

    /* renamed from: i0 */
    public final String m26063i0() {
        String str = this.f21608l;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("flowSessionId");
        return null;
    }

    /* renamed from: j */
    public final void m26064j(String token, String sessionId) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseConfirmCodeViewModel$onVerify$1(this, sessionId, token, null), 3, null);
    }

    /* renamed from: j0 */
    public final String m26065j0() {
        return this.f21612p;
    }

    /* renamed from: k0 */
    public final String m26066k0() {
        String str = this.f21607k;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("requestKey");
        return null;
    }

    /* renamed from: l0 */
    public final void m26067l0(String str) {
        ((InterfaceC6812n) mo19562h()).mo26037t0(AbstractC6819u.a.f21670a);
        ((InterfaceC6812n) mo19562h()).mo26034b().invoke(str);
        m26076x0();
    }

    /* renamed from: o0 */
    public final void m26068o0(String requestKey, ViewModelConfig viewModelConfig) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(viewModelConfig, "viewModelConfig");
        m26075w0(requestKey);
        m26073u0(viewModelConfig.getFlowSessionId());
        m26071s0(viewModelConfig.getCredential());
        this.f21611o = viewModelConfig.getChannel();
        ((InterfaceC6812n) mo19562h()).mo26033S(new C6805g0(viewModelConfig.getChannel(), viewModelConfig.getResendCodeChannels(), viewModelConfig.getCredential(), viewModelConfig.getCodeLength()));
        m26077y0(viewModelConfig.getCredential(), viewModelConfig.getChannel());
        if (viewModelConfig.getChannel() == VerificationChannel.LIBVERIFY) {
            this.f21606j.m67840p0(viewModelConfig.getCredential());
        }
    }

    /* renamed from: p0 */
    public final void m26069p0(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        C6805g0 c6805g0Mo26035h0 = ((InterfaceC6812n) mo19562h()).mo26035h0();
        if (c6805g0Mo26035h0 == null || code.length() != c6805g0Mo26035h0.m26135b()) {
            return;
        }
        m26059e0(code);
    }

    /* renamed from: q0 */
    public final void m26070q0(VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.f21611o = channel;
        ((InterfaceC6812n) mo19562h()).mo26038y().invoke();
        if (channel == VerificationChannel.LIBVERIFY) {
            this.f21606j.m67839o0();
            m26077y0(m26060f0(), this.f21611o);
        } else {
            this.f21606j.m67831g0(VerificationApi.CancelReason.CANCELLED_BY_USER);
            m26058r0(channel);
        }
    }

    /* renamed from: s0 */
    public final void m26071s0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f21609m = str;
    }

    /* renamed from: t0 */
    public final void m26072t0(AbstractC6803f0 abstractC6803f0) {
        Intrinsics.checkNotNullParameter(abstractC6803f0, "<set-?>");
        this.f21610n = abstractC6803f0;
    }

    /* renamed from: u0 */
    public final void m26073u0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f21608l = str;
    }

    /* renamed from: v0 */
    public final void m26074v0(String str) {
        this.f21612p = str;
    }

    /* renamed from: w0 */
    public final void m26075w0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f21607k = str;
    }

    /* renamed from: x0 */
    public final void m26076x0() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new BaseConfirmCodeViewModel$showKeyboard$1(this, null), 3, null);
    }

    /* renamed from: y0 */
    public final void m26077y0(String str, VerificationChannel verificationChannel) {
        C14268a c14268a = C14268a.f42108a;
        if (c14268a.m50354d(str, verificationChannel)) {
            m26072t0(new AbstractC6803f0.c(c14268a.m50352b(str, verificationChannel)));
            ((InterfaceC6812n) mo19562h()).mo26039y1(m26062h0());
        }
    }

    /* renamed from: z0 */
    public abstract void mo19364z0(String str);

    @Parcelize
    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b'\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010(\u001a\u0004\b)\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b!\u0010\u0015¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/BaseConfirmCodeViewModel$ViewModelConfig;", "Landroid/os/Parcelable;", "", "credential", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "channel", "", "resendCodeChannels", "flowSessionId", "", "resendIntervalSec", "codeLength", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/util/List;Ljava/lang/String;II)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/util/List;", "e", "()Ljava/util/List;", "d", "I", "getResendIntervalSec", "f", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ViewModelConfig implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ViewModelConfig> CREATOR = new C6779a();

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

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCode.BaseConfirmCodeViewModel$ViewModelConfig$a */
        public static final class C6779a implements Parcelable.Creator {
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
            this(str, verificationChannel, list, (i13 & 8) != 0 ? "" : str2, (i13 & 16) != 0 ? 30 : i11, i12);
        }
    }
}
