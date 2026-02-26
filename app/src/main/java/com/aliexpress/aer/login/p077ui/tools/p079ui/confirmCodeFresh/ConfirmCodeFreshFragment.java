package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.paging.AbstractC2394o;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.ConfirmCodeTextConfig;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh;
import com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh;
import com.aliexpress.aer.login.tools.dto.VerificationChannel;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p365kj.AbstractC17778b;
import p483p3.AbstractC20042a;
import p678vk.C22520b;
import p712wk.C22776d;
import p818zj.C23423c;
import tk.AbstractC21886c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 V2\u00020\u0001:\u0002WXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\r2\b\b\u0001\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J%\u0010$\u001a\u00020\u00042\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010.\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00108\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bN\u00108\u001a\u0004\bO\u0010PR\u001b\u0010U\u001a\u00020\u00148TX\u0094\u0084\u0002¢\u0006\f\n\u0004\bR\u00108\u001a\u0004\bS\u0010T¨\u0006Y"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "N5", "v5", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/m;", "uiState", "u5", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/m;)V", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "verificationChannel", "", "codeLength", "Q5", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;I)V", "M5", "L5", "(Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;)V", "", "subtitle", "credential", "Landroid/text/SpannableString;", "A5", "(Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableString;", "attrColor", "y5", "(I)I", "G5", "E5", "H5", "", "requestCodeAgainVerificationChannels", "", "resendCodeDelayInMillis", "J5", "(Ljava/util/List;J)V", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lvk/b;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "x5", "()Lvk/b;", "binding", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment$Config;", "B0", "Lkotlin/Lazy;", "z5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment$Config;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "C0", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCode/ConfirmCodeTextConfig;", "textConfig", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/l;", "D0", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/l;", "C5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/l;", "setViewModelFactory$module_login_ui_tools_release", "(Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/l;)V", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/BaseConfirmCodeFreshViewModel;", "E0", "B5", "()Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/BaseConfirmCodeFreshViewModel;", "viewModel", "Lcom/aliexpress/aer/core/analytics/h;", "F0", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "G0", "U4", "()Ljava/lang/String;", "localTrackerPageName", "H0", org.android.agoo.common.Config.TAG, "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nConfirmCodeFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfirmCodeFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,247:1\n68#2,3:248\n106#3,15:251\n374#4:266\n*S KotlinDebug\n*F\n+ 1 ConfirmCodeFreshFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment\n*L\n36#1:248,3\n45#1:251,15\n54#1:266\n*E\n"})
/* loaded from: classes4.dex */
public final class ConfirmCodeFreshFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: C0, reason: from kotlin metadata */
    public final ConfirmCodeTextConfig textConfig;

    /* renamed from: D0, reason: from kotlin metadata */
    public InterfaceC6841l viewModelFactory;

    /* renamed from: E0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: F0, reason: from kotlin metadata */
    public final Lazy analytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy localTrackerPageName;

    /* renamed from: I0 */
    public static final /* synthetic */ KProperty[] f21694I0 = {Reflection.property1(new PropertyReference1Impl(ConfirmCodeFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/ConfirmCodeFragmentFreshBinding;", 0))};

    /* renamed from: H0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Parcelize
    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0017J\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b(\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b\u001f\u0010\u0017¨\u0006/"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/ConfirmCodeFreshFragment$Config;", "Landroid/os/Parcelable;", "", "credential", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "currentVerificationChannel", "", "requestCodeVerificationChannels", "", "resendCodeDelayInSec", "flowSessionId", "", "isOldCredentialVerify", "codeLength", "<init>", "(Ljava/lang/String;Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;Ljava/util/List;ILjava/lang/String;ZI)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "c", "()Lcom/aliexpress/aer/login/tools/dto/VerificationChannel;", "Ljava/util/List;", "e", "()Ljava/util/List;", "d", "I", "getResendCodeDelayInSec", "f", "Z", "()Z", "g", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new C6826a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String credential;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VerificationChannel currentVerificationChannel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List requestCodeVerificationChannels;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int resendCodeDelayInSec;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String flowSessionId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isOldCredentialVerify;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int codeLength;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$Config$a */
        public static final class C6826a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                VerificationChannel verificationChannelValueOf = VerificationChannel.valueOf(parcel.readString());
                int i11 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(VerificationChannel.valueOf(parcel.readString()));
                }
                return new Config(string, verificationChannelValueOf, arrayList, parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Config[] newArray(int i11) {
                return new Config[i11];
            }
        }

        public Config(String credential, VerificationChannel currentVerificationChannel, List requestCodeVerificationChannels, int i11, String flowSessionId, boolean z11, int i12) {
            Intrinsics.checkNotNullParameter(credential, "credential");
            Intrinsics.checkNotNullParameter(currentVerificationChannel, "currentVerificationChannel");
            Intrinsics.checkNotNullParameter(requestCodeVerificationChannels, "requestCodeVerificationChannels");
            Intrinsics.checkNotNullParameter(flowSessionId, "flowSessionId");
            this.credential = credential;
            this.currentVerificationChannel = currentVerificationChannel;
            this.requestCodeVerificationChannels = requestCodeVerificationChannels;
            this.resendCodeDelayInSec = i11;
            this.flowSessionId = flowSessionId;
            this.isOldCredentialVerify = z11;
            this.codeLength = i12;
        }

        /* renamed from: a, reason: from getter */
        public final int getCodeLength() {
            return this.codeLength;
        }

        /* renamed from: b, reason: from getter */
        public final String getCredential() {
            return this.credential;
        }

        /* renamed from: c, reason: from getter */
        public final VerificationChannel getCurrentVerificationChannel() {
            return this.currentVerificationChannel;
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
        public final List getRequestCodeVerificationChannels() {
            return this.requestCodeVerificationChannels;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.credential, config.credential) && this.currentVerificationChannel == config.currentVerificationChannel && Intrinsics.areEqual(this.requestCodeVerificationChannels, config.requestCodeVerificationChannels) && this.resendCodeDelayInSec == config.resendCodeDelayInSec && Intrinsics.areEqual(this.flowSessionId, config.flowSessionId) && this.isOldCredentialVerify == config.isOldCredentialVerify && this.codeLength == config.codeLength;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getIsOldCredentialVerify() {
            return this.isOldCredentialVerify;
        }

        public int hashCode() {
            return (((((((((((this.credential.hashCode() * 31) + this.currentVerificationChannel.hashCode()) * 31) + this.requestCodeVerificationChannels.hashCode()) * 31) + this.resendCodeDelayInSec) * 31) + this.flowSessionId.hashCode()) * 31) + AbstractC2394o.m11299a(this.isOldCredentialVerify)) * 31) + this.codeLength;
        }

        public String toString() {
            return "Config(credential=" + this.credential + ", currentVerificationChannel=" + this.currentVerificationChannel + ", requestCodeVerificationChannels=" + this.requestCodeVerificationChannels + ", resendCodeDelayInSec=" + this.resendCodeDelayInSec + ", flowSessionId=" + this.flowSessionId + ", isOldCredentialVerify=" + this.isOldCredentialVerify + ", codeLength=" + this.codeLength + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.credential);
            dest.writeString(this.currentVerificationChannel.name());
            List list = this.requestCodeVerificationChannels;
            dest.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dest.writeString(((VerificationChannel) it.next()).name());
            }
            dest.writeInt(this.resendCodeDelayInSec);
            dest.writeString(this.flowSessionId);
            dest.writeInt(this.isOldCredentialVerify ? 1 : 0);
            dest.writeInt(this.codeLength);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ConfirmCodeFreshFragment m26219a(Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            ConfirmCodeFreshFragment confirmCodeFreshFragment = new ConfirmCodeFreshFragment();
            confirmCodeFreshFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("configKey", config)));
            return confirmCodeFreshFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$b */
    public /* synthetic */ class C6828b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f21709a;

        static {
            int[] iArr = new int[VerificationChannel.values().length];
            try {
                iArr[VerificationChannel.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f21709a = iArr;
        }
    }

    public ConfirmCodeFreshFragment() {
        super(AbstractC21888e.f65131b);
        this.binding = AbstractC3468e.m15365a(this, new Function1<ConfirmCodeFreshFragment, C22520b>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22520b invoke(@NotNull ConfirmCodeFreshFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22520b.m71839a(fragment.m9628u4());
            }
        });
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26196w5(this.f21711a);
            }
        });
        this.textConfig = new ConfirmCodeTextConfig();
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26182R5(this.f21712a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(BaseConfirmCodeFreshViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.ConfirmCodeFreshFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC20042a = (AbstractC20042a) function04.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, function0);
        this.analytics = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26194t5(this.f21713a);
            }
        });
        this.localTrackerPageName = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26176D5(this.f21714a);
            }
        });
    }

    /* renamed from: A5 */
    private final SpannableString m26175A5(String subtitle, String credential) {
        SpannableString spannableString = new SpannableString(subtitle);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) subtitle, credential, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(m26209y5(AbstractC17778b.f52788j)), iIndexOf$default, credential.length() + iIndexOf$default, 33);
        return spannableString;
    }

    /* renamed from: D5 */
    public static final String m26176D5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        return confirmCodeFreshFragment.m26197B5().m26141S();
    }

    /* renamed from: F5 */
    public static final void m26177F5(ConfirmCodeFreshFragment confirmCodeFreshFragment, String code, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        confirmCodeFreshFragment.m26197B5().mo26140I(code, z11);
    }

    /* renamed from: I5 */
    public static final Unit m26178I5(ConfirmCodeFreshFragment confirmCodeFreshFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        confirmCodeFreshFragment.m26197B5().mo26140I(it, true);
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final void m26179K5(ConfirmCodeFreshFragment confirmCodeFreshFragment, VerificationChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        confirmCodeFreshFragment.m26197B5().m26158i0(channel);
    }

    /* renamed from: O5 */
    public static final Unit m26180O5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        confirmCodeFreshFragment.m26197B5().m26155g0();
        return Unit.INSTANCE;
    }

    /* renamed from: P5 */
    public static final Unit m26181P5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        confirmCodeFreshFragment.m26197B5().m26156h0();
        return Unit.INSTANCE;
    }

    /* renamed from: R5 */
    public static final C2169q0.b m26182R5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        return confirmCodeFreshFragment.m26198C5().mo26222a(confirmCodeFreshFragment.m26210z5());
    }

    /* renamed from: t5 */
    public static final C4777h m26194t5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        return new C4777h(confirmCodeFreshFragment.m26197B5().m26141S());
    }

    /* renamed from: v5 */
    private final void m26195v5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new ConfirmCodeFreshFragment$collectUiStateUpdates$1(this, null), 3, null);
    }

    /* renamed from: w5 */
    public static final Config m26196w5(ConfirmCodeFreshFragment confirmCodeFreshFragment) {
        Bundle bundleM9588h2 = confirmCodeFreshFragment.m9588h2();
        Config config = bundleM9588h2 != null ? (Config) bundleM9588h2.getParcelable("configKey") : null;
        Intrinsics.checkNotNull(config);
        return config;
    }

    /* renamed from: B5 */
    public final BaseConfirmCodeFreshViewModel m26197B5() {
        return (BaseConfirmCodeFreshViewModel) this.viewModel.getValue();
    }

    /* renamed from: C5 */
    public final InterfaceC6841l m26198C5() {
        InterfaceC6841l interfaceC6841l = this.viewModelFactory;
        if (interfaceC6841l != null) {
            return interfaceC6841l;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: E5 */
    public final void m26199E5() {
        ValidationCodeEditTextFresh validationCodeEditTextFresh = m26208x5().f66900b;
        validationCodeEditTextFresh.setCellCount(m26210z5().getCodeLength());
        validationCodeEditTextFresh.setOnTextChangeListener(new ValidationCodeEditTextFresh.InterfaceC7027b() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.i
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.ValidationCodeEditTextFresh.InterfaceC7027b
            /* renamed from: a */
            public final void mo24919a(String str, boolean z11) {
                ConfirmCodeFreshFragment.m26177F5(this.f21719a, str, z11);
            }
        });
        validationCodeEditTextFresh.requestFocus();
    }

    /* renamed from: G5 */
    public final void m26200G5(VerificationChannel verificationChannel) {
        m26208x5().f66906h.setImageResource(C6828b.f21709a[verificationChannel.ordinal()] == 1 ? AbstractC21886c.f65068a : AbstractC21886c.f65069b);
    }

    /* renamed from: H5 */
    public final void m26201H5() {
        OneTimePassword.f19836a.m23323r(this, new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConfirmCodeFreshFragment.m26178I5(this.f21716a, (String) obj);
            }
        }, m26210z5().getCodeLength());
    }

    /* renamed from: J5 */
    public final void m26202J5(List requestCodeAgainVerificationChannels, long resendCodeDelayInMillis) {
        RequestCodeAgainGroupFresh requestCodeAgainGroupFresh = m26208x5().f66903e;
        requestCodeAgainGroupFresh.setRequestCodeChannels(requestCodeAgainVerificationChannels);
        if (m26197B5().m26157i() > 0) {
            requestCodeAgainGroupFresh.m26753i(resendCodeDelayInMillis);
        }
        requestCodeAgainGroupFresh.setOnChannelClickListener(new RequestCodeAgainGroupFresh.InterfaceC7015b() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.e
            @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.widget.RequestCodeAgainGroupFresh.InterfaceC7015b
            /* renamed from: a */
            public final void mo24918a(VerificationChannel verificationChannel) {
                ConfirmCodeFreshFragment.m26179K5(this.f21715a, verificationChannel);
            }
        });
    }

    /* renamed from: L5 */
    public final void m26203L5(VerificationChannel verificationChannel) {
        ConfirmCodeConfig.Texts textsMo26091S1 = this.textConfig.mo26091S1(verificationChannel);
        String credential = m26210z5().getCredential();
        String strM9541O2 = m9541O2(textsMo26091S1.getSubTitleText(), credential);
        Intrinsics.checkNotNullExpressionValue(strM9541O2, "getString(...)");
        m26208x5().f66905g.setText(m26175A5(strM9541O2, credential));
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m26205N5();
        m26199E5();
        m26201H5();
        m26195v5();
    }

    /* renamed from: M5 */
    public final void m26204M5(VerificationChannel verificationChannel, int codeLength) {
        ConfirmCodeConfig.Texts textsMo26091S1 = this.textConfig.mo26091S1(verificationChannel);
        m26208x5().f66907i.setText((verificationChannel == VerificationChannel.CALL || verificationChannel == VerificationChannel.CALL_SMART_DELIVERY) ? m9520G2().getQuantityString(textsMo26091S1.getTitleText(), codeLength, Integer.valueOf(codeLength)) : m9539N2(textsMo26091S1.getTitleText()));
    }

    /* renamed from: N5 */
    public final void m26205N5() {
        AerTopNavigationBar aerTopNavigationBar = m26208x5().f66902d;
        aerTopNavigationBar.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26180O5(this.f21717a);
            }
        });
        aerTopNavigationBar.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ConfirmCodeFreshFragment.m26181P5(this.f21718a);
            }
        });
    }

    /* renamed from: Q5 */
    public final void m26206Q5(VerificationChannel verificationChannel, int codeLength) {
        m26204M5(verificationChannel, codeLength);
        m26203L5(verificationChannel);
        m26200G5(verificationChannel);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4 */
    public C4777h getAnalytics() {
        return (C4777h) this.analytics.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4 */
    public String getLocalTrackerPageName() {
        return (String) this.localTrackerPageName.getValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ((C22776d) new C2169q0(this).m10405a(C22776d.class)).m72431R().mo72425b(this);
        super.mo9601l3(context);
    }

    /* renamed from: u5 */
    public final void m26207u5(InterfaceC6842m uiState) {
        boolean z11 = uiState instanceof InterfaceC6842m.c;
        m26208x5().f66900b.setEnabled(!z11);
        m26208x5().f66903e.setProgress(z11);
        if (!(uiState instanceof InterfaceC6842m.b)) {
            if (Intrinsics.areEqual(uiState, InterfaceC6842m.c.f21723a)) {
                m26208x5().f66900b.m26819T();
                return;
            }
            if (!(uiState instanceof InterfaceC6842m.e)) {
                if (Intrinsics.areEqual(uiState, InterfaceC6842m.d.f21724a)) {
                    m26208x5().f66900b.m26819T();
                    return;
                } else {
                    if (!Intrinsics.areEqual(uiState, InterfaceC6842m.a.f21720a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m26208x5().f66900b.setText("");
                    return;
                }
            }
            ValidationCodeEditTextFresh validationCodeEditTextFresh = m26208x5().f66900b;
            InterfaceC6842m.e eVar = (InterfaceC6842m.e) uiState;
            validationCodeEditTextFresh.setCellCount(eVar.m26225a());
            validationCodeEditTextFresh.m26819T();
            OneTimePassword.f19836a.m23322q(Integer.valueOf(eVar.m26225a()));
            m26206Q5(eVar.m26226b(), eVar.m26225a());
            m26202J5(eVar.m26227c(), eVar.m26228d());
            return;
        }
        InterfaceC6842m.b bVar = (InterfaceC6842m.b) uiState;
        if (bVar instanceof InterfaceC6842m.b.a) {
            ValidationCodeEditTextFresh validationCodeEditTextFresh2 = m26208x5().f66900b;
            String strM26223a = ((InterfaceC6842m.b.a) uiState).m26223a();
            if (strM26223a == null) {
                strM26223a = m9539N2(AbstractC21890g.f65181f);
                Intrinsics.checkNotNullExpressionValue(strM26223a, "getString(...)");
            }
            validationCodeEditTextFresh2.m26824a0(strM26223a);
            return;
        }
        if (!(bVar instanceof InterfaceC6842m.b.C23655b)) {
            throw new NoWhenBranchMatchedException();
        }
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        String strM26224a = ((InterfaceC6842m.b.C23655b) uiState).m26224a();
        if (strM26224a == null) {
            strM26224a = m9539N2(AbstractC21890g.f65181f);
            Intrinsics.checkNotNullExpressionValue(strM26224a, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, strM26224a, false, 4, null);
        m26197B5().m26153e0();
    }

    /* renamed from: x5 */
    public final C22520b m26208x5() {
        return (C22520b) this.binding.getValue(this, f21694I0[0]);
    }

    /* renamed from: y5 */
    public final int m26209y5(int attrColor) {
        TypedValue typedValue = new TypedValue();
        m9619r4().getTheme().resolveAttribute(attrColor, typedValue, true);
        return typedValue.data;
    }

    /* renamed from: z5 */
    public final Config m26210z5() {
        return (Config) this.config.getValue();
    }
}
