package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import cl.AbstractC3707a;
import com.aliexpress.aer.core.analytics.AbstractC4830u;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.input.SlidingHintAerInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.analytics.UserCredentialsChangeAnalyticsImpl;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.EnterPhoneViewModel;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.taobao.accs.common.Constants;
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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import p040bl.InterfaceC3421j;
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p678vk.C22525g;
import p818zj.C23423c;
import pk.AbstractC20232c;
import pk.C20231b;
import summer.C21609c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0002RSB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010*\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R2\u00101\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\t0+\u0012\u0004\u0012\u00020\t0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R(\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020\t0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R/\u0010=\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b&\u0010<R+\u0010D\u001a\u00020>2\u0006\u00107\u001a\u00020>8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR,\u0010I\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E\u0012\u0004\u0012\u00020\t0+8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010.\u001a\u0004\bH\u00100R+\u0010P\u001a\u00020J2\u0006\u00107\u001a\u00020J8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bK\u00109\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006T"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment;", "Lcom/aliexpress/aer/core/analytics/u;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/q;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lvk/g;", "E0", "Lby/kirich1409/viewbindingdelegate/f;", "G5", "()Lvk/g;", "binding", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "F0", "Lcom/aliexpress/aer/login/ui/tools/ui/analytics/UserCredentialsChangeAnalyticsImpl;", "userCredentialsChangeAnalytics", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config;", "G0", "Lkotlin/Lazy;", "H5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel;", "H0", "I5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel;", "viewModel", "Lpk/b;", "I0", "Lpk/b;", "maskValidator", "Lcom/aliexpress/aer/core/analytics/h;", "J0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "Lkotlin/Function1;", "Lbl/i;", "K0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "", "L0", "b", "displayToastError", "Lcl/a;", "<set-?>", "M0", "Lsummer/c;", "q", "()Lcl/a;", "(Lcl/a;)V", "inputError", "", "N0", "I", "()Z", "g0", "(Z)V", "isPhoneVerifyExecuting", "", "Lcom/aliexpress/aer/login/tools/mask/PhoneMask;", "O0", "T1", "applyPhoneMasksToInput", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/q$a;", "P0", "h", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/q$a;", "m0", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/q$a;)V", "screenContentState", "Q0", org.android.agoo.common.Config.TAG, "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nEnterPhoneFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterPhoneFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,155:1\n68#2,3:156\n106#3,15:159\n262#4,2:174\n262#4,2:176\n262#4,2:178\n*S KotlinDebug\n*F\n+ 1 EnterPhoneFragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment\n*L\n30#1:156,3\n36#1:159,15\n87#1:174,2\n88#1:176,2\n89#1:178,2\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterPhoneFragment extends AbstractC4830u implements InterfaceC6987q {

    /* renamed from: E0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: F0, reason: from kotlin metadata */
    public final UserCredentialsChangeAnalyticsImpl userCredentialsChangeAnalytics;

    /* renamed from: G0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: H0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: I0, reason: from kotlin metadata */
    public final C20231b maskValidator;

    /* renamed from: J0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: K0, reason: from kotlin metadata */
    public final Function1 executeNavigation;

    /* renamed from: L0, reason: from kotlin metadata */
    public final Function1 displayToastError;

    /* renamed from: M0, reason: from kotlin metadata */
    public final C21609c inputError;

    /* renamed from: N0, reason: from kotlin metadata */
    public final C21609c isPhoneVerifyExecuting;

    /* renamed from: O0, reason: from kotlin metadata */
    public final Function1 applyPhoneMasksToInput;

    /* renamed from: P0, reason: from kotlin metadata */
    public final C21609c screenContentState;

    /* renamed from: R0 */
    public static final /* synthetic */ KProperty[] f21977R0 = {Reflection.property1(new PropertyReference1Impl(EnterPhoneFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/EnterPhoneFragmentBinding;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneFragment.class, "inputError", "getInputError()Lcom/aliexpress/aer/login/ui/tools/ui/CredentialInputError;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneFragment.class, "isPhoneVerifyExecuting", "isPhoneVerifyExecuting()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(EnterPhoneFragment.class, "screenContentState", "getScreenContentState()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneView$ScreenContentState;", 0))};

    /* renamed from: Q0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Parcelize
    @Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config;", "Landroid/os/Parcelable;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;", "viewModelFactory", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config$UiConfig;", "uiConfig", "<init>", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config$UiConfig;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;", "b", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneViewModel$Factory;", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config$UiConfig;", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config$UiConfig;", "UiConfig", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new C6968a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EnterPhoneViewModel.Factory viewModelFactory;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final UiConfig uiConfig;

        @Parcelize
        @Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\rJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\r¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhone/EnterPhoneFragment$Config$UiConfig;", "Landroid/os/Parcelable;", "", "titleText", "<init>", "(I)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "s", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class UiConfig implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<UiConfig> CREATOR = new C6967a();

            /* renamed from: a, reason: from kotlin metadata and from toString */
            public final int titleText;

            /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$Config$UiConfig$a */
            public static final class C6967a implements Parcelable.Creator {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final UiConfig createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new UiConfig(parcel.readInt());
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UiConfig[] newArray(int i11) {
                    return new UiConfig[i11];
                }
            }

            public UiConfig(int i11) {
                this.titleText = i11;
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UiConfig) && this.titleText == ((UiConfig) other).titleText;
            }

            /* renamed from: hashCode, reason: from getter */
            public int getTitleText() {
                return this.titleText;
            }

            /* renamed from: s */
            public final int m26624s() {
                return this.titleText;
            }

            public String toString() {
                return "UiConfig(titleText=" + this.titleText + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeInt(this.titleText);
            }
        }

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$Config$a */
        public static final class C6968a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Config((EnterPhoneViewModel.Factory) parcel.readParcelable(Config.class.getClassLoader()), UiConfig.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Config[] newArray(int i11) {
                return new Config[i11];
            }
        }

        public Config(EnterPhoneViewModel.Factory viewModelFactory, UiConfig uiConfig) {
            Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
            Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
            this.viewModelFactory = viewModelFactory;
            this.uiConfig = uiConfig;
        }

        /* renamed from: a, reason: from getter */
        public final UiConfig getUiConfig() {
            return this.uiConfig;
        }

        /* renamed from: b, reason: from getter */
        public final EnterPhoneViewModel.Factory getViewModelFactory() {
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
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.viewModelFactory, config.viewModelFactory) && Intrinsics.areEqual(this.uiConfig, config.uiConfig);
        }

        public int hashCode() {
            return (this.viewModelFactory.hashCode() * 31) + this.uiConfig.getTitleText();
        }

        public String toString() {
            return "Config(viewModelFactory=" + this.viewModelFactory + ", uiConfig=" + this.uiConfig + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.viewModelFactory, flags);
            this.uiConfig.writeToParcel(dest, flags);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnterPhoneFragment m26629a(Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            EnterPhoneFragment enterPhoneFragment = new EnterPhoneFragment();
            enterPhoneFragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("config", config)));
            return enterPhoneFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$b */
    public static final class C6970b extends C4777h {

        /* renamed from: l */
        public boolean f21993l;

        public C6970b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f21993l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f21993l;
        }
    }

    public EnterPhoneFragment() {
        super(AbstractC21888e.f65136g);
        this.binding = AbstractC3468e.m15365a(this, new Function1<EnterPhoneFragment, C22525g>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22525g invoke(@NotNull EnterPhoneFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22525g.m71850a(fragment.m9628u4());
            }
        });
        this.userCredentialsChangeAnalytics = new UserCredentialsChangeAnalyticsImpl();
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneFragment.m26582D5(this.f22022a);
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneFragment.m26595T5(this.f22023a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(EnterPhoneViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.EnterPhoneFragment$special$$inlined$viewModels$default$4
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
        this.maskValidator = new C20231b();
        this.analytics = new C6970b();
        this.executeNavigation = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26584F5(this.f22024a, (Function1) obj);
            }
        };
        this.displayToastError = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26583E5(this.f22025a, (String) obj);
            }
        };
        AbstractC4830u.a aVar = AbstractC4830u.f17300D0;
        this.inputError = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26585J5(this.f22011a, (AbstractC3707a) obj);
            }
        });
        this.isPhoneVerifyExecuting = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26586K5(this.f22012a, ((Boolean) obj).booleanValue());
            }
        });
        this.applyPhoneMasksToInput = new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26580B5(this.f22013a, (List) obj);
            }
        };
        this.screenContentState = aVar.m20175a(new Function1() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EnterPhoneFragment.m26594S5(this.f22014a, (InterfaceC6987q.a) obj);
            }
        });
    }

    /* renamed from: B5 */
    public static final Unit m26580B5(final EnterPhoneFragment enterPhoneFragment, List phoneMasks) {
        Intrinsics.checkNotNullParameter(phoneMasks, "phoneMasks");
        SlidingHintAerInput phoneInput = enterPhoneFragment.m26611G5().f66948e;
        Intrinsics.checkNotNullExpressionValue(phoneInput, "phoneInput");
        AbstractC20232c.m64767a(phoneInput, phoneMasks, new C20231b.a() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.g
            @Override // pk.C20231b.a
            /* renamed from: a */
            public final void mo25618a(String str, PhoneMask phoneMask) {
                EnterPhoneFragment.m26581C5(this.f22016a, str, phoneMask);
            }
        }, enterPhoneFragment.maskValidator);
        return Unit.INSTANCE;
    }

    /* renamed from: C5 */
    public static final void m26581C5(EnterPhoneFragment enterPhoneFragment, String text, PhoneMask phoneMask) {
        Intrinsics.checkNotNullParameter(text, "text");
        enterPhoneFragment.mo19403j5().m26649s0(text, phoneMask);
    }

    /* renamed from: D5 */
    public static final Config m26582D5(EnterPhoneFragment enterPhoneFragment) {
        Parcelable parcelable = enterPhoneFragment.m9616q4().getParcelable("config");
        Intrinsics.checkNotNull(parcelable);
        return (Config) parcelable;
    }

    /* renamed from: E5 */
    public static final Unit m26583E5(EnterPhoneFragment enterPhoneFragment, String str) {
        C23423c c23423c = C23423c.f69808a;
        Context contextM9619r4 = enterPhoneFragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        if (str == null) {
            str = enterPhoneFragment.m9539N2(AbstractC20861f.f61763a);
            Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
        }
        C23423c.m74134f(c23423c, contextM9619r4, str, false, 4, null);
        return Unit.INSTANCE;
    }

    /* renamed from: F5 */
    public static final Unit m26584F5(EnterPhoneFragment enterPhoneFragment, Function1 command) {
        Intrinsics.checkNotNullParameter(command, "command");
        LayoutInflater.Factory factoryM9576d2 = enterPhoneFragment.m9576d2();
        Intrinsics.checkNotNull(factoryM9576d2, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.tools.navigation.EnterPhoneNavigatorProvider");
        command.invoke(((InterfaceC3421j) factoryM9576d2).mo15277H());
        return Unit.INSTANCE;
    }

    /* renamed from: J5 */
    public static final Unit m26585J5(EnterPhoneFragment enterPhoneFragment, AbstractC3707a abstractC3707a) {
        if (abstractC3707a instanceof AbstractC3707a.c) {
            enterPhoneFragment.m26611G5().f66948e.setError(enterPhoneFragment.m9539N2(AbstractC21890g.f65154E));
        } else if (abstractC3707a instanceof AbstractC3707a.a) {
            enterPhoneFragment.m26611G5().f66948e.setError(enterPhoneFragment.m9539N2(AbstractC21890g.f65153D));
        } else if (abstractC3707a instanceof AbstractC3707a.b) {
            enterPhoneFragment.m26611G5().f66948e.setError(((AbstractC3707a.b) abstractC3707a).m16009a());
        } else {
            if (abstractC3707a != null) {
                throw new NoWhenBranchMatchedException();
            }
            enterPhoneFragment.m26611G5().f66948e.m22608g();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: K5 */
    public static final Unit m26586K5(EnterPhoneFragment enterPhoneFragment, boolean z11) {
        enterPhoneFragment.m26611G5().f66948e.setEnabled(!z11);
        enterPhoneFragment.m26611G5().f66947d.setEnabled(!z11);
        if (z11) {
            enterPhoneFragment.m26611G5().f66950g.m22457l();
        } else {
            enterPhoneFragment.m26611G5().f66950g.m22456k();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: L5 */
    public static final void m26587L5(final EnterPhoneFragment enterPhoneFragment, View view) {
        OneTimePassword.f19836a.m23319j(enterPhoneFragment, new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneFragment.m26588M5(this.f22015a);
            }
        });
    }

    /* renamed from: M5 */
    public static final Unit m26588M5(EnterPhoneFragment enterPhoneFragment) {
        enterPhoneFragment.mo19403j5().m26647p0();
        enterPhoneFragment.userCredentialsChangeAnalytics.m25992a("phone");
        return Unit.INSTANCE;
    }

    /* renamed from: N5 */
    public static final void m26589N5(EnterPhoneFragment enterPhoneFragment, View view) {
        enterPhoneFragment.mo19403j5().m26648q0();
    }

    /* renamed from: O5 */
    public static final void m26590O5(EnterPhoneFragment enterPhoneFragment, View view) {
        enterPhoneFragment.mo19403j5().m26650t0();
    }

    /* renamed from: P5 */
    public static final Unit m26591P5(EnterPhoneFragment enterPhoneFragment) {
        enterPhoneFragment.userCredentialsChangeAnalytics.mo19578b();
        return Unit.INSTANCE;
    }

    /* renamed from: Q5 */
    public static final Unit m26592Q5(EnterPhoneFragment enterPhoneFragment) {
        enterPhoneFragment.userCredentialsChangeAnalytics.mo19579c();
        return Unit.INSTANCE;
    }

    /* renamed from: R5 */
    public static final boolean m26593R5(EnterPhoneFragment enterPhoneFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        enterPhoneFragment.userCredentialsChangeAnalytics.m25995f("phone");
        return false;
    }

    /* renamed from: S5 */
    public static final Unit m26594S5(EnterPhoneFragment enterPhoneFragment, InterfaceC6987q.a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        LinearLayout mainContainer = enterPhoneFragment.m26611G5().f66946c;
        Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
        mainContainer.setVisibility(Intrinsics.areEqual(state, InterfaceC6987q.a.C23658a.f22026a) ? 0 : 8);
        ProgressBar progressBar = enterPhoneFragment.m26611G5().f66949f;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        progressBar.setVisibility(Intrinsics.areEqual(state, InterfaceC6987q.a.c.f22028a) ? 0 : 8);
        ErrorScreenView errorView = enterPhoneFragment.m26611G5().f66945b;
        Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
        errorView.setVisibility(Intrinsics.areEqual(state, InterfaceC6987q.a.b.f22027a) ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* renamed from: T5 */
    public static final C2169q0.b m26595T5(EnterPhoneFragment enterPhoneFragment) {
        return enterPhoneFragment.m26612H5().getViewModelFactory();
    }

    /* renamed from: G5 */
    public final C22525g m26611G5() {
        return (C22525g) this.binding.getValue(this, f21977R0[0]);
    }

    /* renamed from: H5 */
    public final Config m26612H5() {
        return (Config) this.config.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: I */
    public boolean mo26613I() {
        return ((Boolean) this.isPhoneVerifyExecuting.getValue(this, f21977R0[2])).booleanValue();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u
    /* renamed from: I5, reason: merged with bridge method [inline-methods] */
    public EnterPhoneViewModel mo19403j5() {
        return (EnterPhoneViewModel) this.viewModel.getValue();
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: J0 */
    public void mo26615J0(AbstractC3707a abstractC3707a) {
        this.inputError.setValue(this, f21977R0[1], abstractC3707a);
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4830u, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m26611G5().f66951h.setText(m26612H5().getUiConfig().m26624s());
        m26611G5().f66950g.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnterPhoneFragment.m26587L5(this.f22010a, view2);
            }
        });
        m26611G5().f66947d.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnterPhoneFragment.m26589N5(this.f22017a, view2);
            }
        });
        m26611G5().f66945b.getPrimaryActionButton().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                EnterPhoneFragment.m26590O5(this.f22018a, view2);
            }
        });
        m26611G5().f66952i.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneFragment.m26591P5(this.f22019a);
            }
        });
        m26611G5().f66952i.m22445h(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneFragment.m26592Q5(this.f22020a);
            }
        });
        m26611G5().f66948e.getEditText().setOnTouchListener(new View.OnTouchListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhone.l
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return EnterPhoneFragment.m26593R5(this.f22021a, view2, motionEvent);
            }
        });
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: T1, reason: from getter */
    public Function1 getApplyPhoneMasksToInput() {
        return this.applyPhoneMasksToInput;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: b, reason: from getter */
    public Function1 getDisplayToastError() {
        return this.displayToastError;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: g0 */
    public void mo26618g0(boolean z11) {
        this.isPhoneVerifyExecuting.setValue(this, f21977R0[2], Boolean.valueOf(z11));
    }

    @Override // com.aliexpress.aer.core.utils.summer.InterfaceC5310h
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: h */
    public InterfaceC6987q.a mo26619h() {
        return (InterfaceC6987q.a) this.screenContentState.getValue(this, f21977R0[3]);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: m0 */
    public void mo26620m0(InterfaceC6987q.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.screenContentState.setValue(this, f21977R0[3], aVar);
    }

    @Override // com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhone.InterfaceC6987q
    /* renamed from: q */
    public AbstractC3707a mo26621q() {
        return (AbstractC3707a) this.inputError.getValue(this, f21977R0[1]);
    }
}
