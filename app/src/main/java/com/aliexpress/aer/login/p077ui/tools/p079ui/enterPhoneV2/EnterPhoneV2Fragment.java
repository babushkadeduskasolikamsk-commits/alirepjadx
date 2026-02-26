package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.core.os.AbstractC1586d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import cl.AbstractC3707a;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.kernel.design.bar.AerTopNavigationBar;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.C7010j;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.InterfaceC7009i;
import com.aliexpress.aer.login.tools.otp.OneTimePassword;
import com.taobao.accs.common.Constants;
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
import p483p3.AbstractC20042a;
import p563rq.AbstractC20861f;
import p678vk.C22526h;
import p784yk.C23237d;
import p818zj.C23423c;
import tk.AbstractC21888e;
import tk.AbstractC21890g;

@Metadata(m57990d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 52\u00020\u0001:\u000267B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00068"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "A5", "y5", "Landroid/content/Context;", "context", "l3", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "x5", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/i$c;", "state", "w5", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/i$c;)V", "Lvk/h;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "s5", "()Lvk/h;", "binding", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment$Config;", "B0", "Lkotlin/Lazy;", "t5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment$Config;", "config", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel;", "C0", "u5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2ViewModel;", "viewModel", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/j$a;", "D0", "Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/j$a;", "v5", "()Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/j$a;", "setViewModelFactory$module_login_ui_tools_release", "(Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/j$a;)V", "viewModelFactory", "Lcom/aliexpress/aer/core/analytics/h;", "E0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "F0", org.android.agoo.common.Config.TAG, "a", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nEnterPhoneV2Fragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterPhoneV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 ViewModelProvider.kt\nandroidx/lifecycle/ViewModelProviderGetKt\n*L\n1#1,182:1\n68#2,3:183\n106#3,15:186\n374#4:201\n*S KotlinDebug\n*F\n+ 1 EnterPhoneV2Fragment.kt\ncom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment\n*L\n34#1:183,3\n40#1:186,15\n54#1:201\n*E\n"})
/* loaded from: classes4.dex */
public final class EnterPhoneV2Fragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public final Lazy config;

    /* renamed from: C0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: D0, reason: from kotlin metadata */
    public C7010j.a viewModelFactory;

    /* renamed from: E0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: G0 */
    public static final /* synthetic */ KProperty[] f22032G0 = {Reflection.property1(new PropertyReference1Impl(EnterPhoneV2Fragment.class, "binding", "getBinding()Lcom/aliexpress/aer/login/ui/tools/databinding/EnterPhoneV2FragmentBinding;", 0))};

    /* renamed from: F0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Parcelize
    @Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010\u0013R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/tools/ui/enterPhoneV2/EnterPhoneV2Fragment$Config;", "Landroid/os/Parcelable;", "", "flowSessionId", "", "titleRes", "subtitleRes", "inputHintRes", "", "isNavRightButtonVisible", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;IZ)V", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "d", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "e", "Z", "()Z", "module-login-ui-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new C6996a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String flowSessionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int titleRes;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Integer subtitleRes;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int inputHintRes;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isNavRightButtonVisible;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$Config$a */
        public static final class C6996a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Config(parcel.readString(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt(), parcel.readInt() != 0);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Config[] newArray(int i11) {
                return new Config[i11];
            }
        }

        public Config(String str, int i11, Integer num, int i12, boolean z11) {
            this.flowSessionId = str;
            this.titleRes = i11;
            this.subtitleRes = num;
            this.inputHintRes = i12;
            this.isNavRightButtonVisible = z11;
        }

        /* renamed from: a, reason: from getter */
        public final String getFlowSessionId() {
            return this.flowSessionId;
        }

        /* renamed from: b, reason: from getter */
        public final int getInputHintRes() {
            return this.inputHintRes;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getSubtitleRes() {
            return this.subtitleRes;
        }

        /* renamed from: d, reason: from getter */
        public final int getTitleRes() {
            return this.titleRes;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getIsNavRightButtonVisible() {
            return this.isNavRightButtonVisible;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.flowSessionId, config.flowSessionId) && this.titleRes == config.titleRes && Intrinsics.areEqual(this.subtitleRes, config.subtitleRes) && this.inputHintRes == config.inputHintRes && this.isNavRightButtonVisible == config.isNavRightButtonVisible;
        }

        public int hashCode() {
            String str = this.flowSessionId;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.titleRes) * 31;
            Integer num = this.subtitleRes;
            return ((((iHashCode + (num != null ? num.hashCode() : 0)) * 31) + this.inputHintRes) * 31) + AbstractC2394o.m11299a(this.isNavRightButtonVisible);
        }

        public String toString() {
            return "Config(flowSessionId=" + this.flowSessionId + ", titleRes=" + this.titleRes + ", subtitleRes=" + this.subtitleRes + ", inputHintRes=" + this.inputHintRes + ", isNavRightButtonVisible=" + this.isNavRightButtonVisible + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.flowSessionId);
            dest.writeInt(this.titleRes);
            Integer num = this.subtitleRes;
            if (num == null) {
                iIntValue = 0;
            } else {
                dest.writeInt(1);
                iIntValue = num.intValue();
            }
            dest.writeInt(iIntValue);
            dest.writeInt(this.inputHintRes);
            dest.writeInt(this.isNavRightButtonVisible ? 1 : 0);
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final EnterPhoneV2Fragment m26695a(Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            EnterPhoneV2Fragment enterPhoneV2Fragment = new EnterPhoneV2Fragment();
            enterPhoneV2Fragment.m9642z4(AbstractC1586d.m7068b(TuplesKt.m57998to("configKey", config)));
            return enterPhoneV2Fragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$b */
    public static final class C6998b extends C4777h {

        /* renamed from: l */
        public boolean f22043l;

        public C6998b() {
            super("");
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: G */
        public void mo19494G(boolean z11) {
            this.f22043l = z11;
        }

        @Override // com.aliexpress.aer.core.analytics.C4777h
        /* renamed from: v */
        public boolean mo19495v() {
            return this.f22043l;
        }
    }

    public EnterPhoneV2Fragment() {
        super(AbstractC21888e.f65137h);
        this.binding = AbstractC3468e.m15365a(this, new Function1<EnterPhoneV2Fragment, C22526h>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22526h invoke(@NotNull EnterPhoneV2Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22526h.m71852a(fragment.m9628u4());
            }
        });
        this.config = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneV2Fragment.m26679r5(this.f22061a);
            }
        });
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneV2Fragment.m26669E5(this.f22062a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(EnterPhoneV2ViewModel.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$special$$inlined$viewModels$default$4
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
        this.analytics = new C6998b();
    }

    /* renamed from: A5 */
    private final void m26665A5() {
        C22526h c22526hM26682s5 = m26682s5();
        c22526hM26682s5.f66963k.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterPhoneV2Fragment.m26666B5(this.f22058a, view);
            }
        });
        c22526hM26682s5.f66954b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EnterPhoneV2Fragment.m26667C5(this.f22059a, view);
            }
        });
        c22526hM26682s5.f66965m.setText(m9539N2(m26683t5().getTitleRes()));
        if (m26683t5().getSubtitleRes() != null) {
            TextView textView = c22526hM26682s5.f66962j;
            Integer subtitleRes = m26683t5().getSubtitleRes();
            Intrinsics.checkNotNull(subtitleRes);
            textView.setText(m9539N2(subtitleRes.intValue()));
            c22526hM26682s5.f66962j.setVisibility(0);
        }
        c22526hM26682s5.f66959g.setHint(m26683t5().getInputHintRes());
        c22526hM26682s5.f66959g.requestFocus();
    }

    /* renamed from: B5 */
    public static final void m26666B5(EnterPhoneV2Fragment enterPhoneV2Fragment, View view) {
        enterPhoneV2Fragment.m26684u5().m26718h0();
    }

    /* renamed from: C5 */
    public static final void m26667C5(final EnterPhoneV2Fragment enterPhoneV2Fragment, View view) {
        OneTimePassword.f19836a.m23319j(enterPhoneV2Fragment, new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneV2Fragment.m26668D5(this.f22063a);
            }
        });
    }

    /* renamed from: D5 */
    public static final Unit m26668D5(EnterPhoneV2Fragment enterPhoneV2Fragment) {
        enterPhoneV2Fragment.m26684u5().m26714d0();
        return Unit.INSTANCE;
    }

    /* renamed from: E5 */
    public static final C2169q0.b m26669E5(EnterPhoneV2Fragment enterPhoneV2Fragment) {
        return enterPhoneV2Fragment.m26685v5().mo26725a(enterPhoneV2Fragment.m26683t5().getFlowSessionId());
    }

    /* renamed from: r5 */
    public static final Config m26679r5(EnterPhoneV2Fragment enterPhoneV2Fragment) {
        Bundle bundleM9588h2 = enterPhoneV2Fragment.m9588h2();
        Config config = bundleM9588h2 != null ? (Config) bundleM9588h2.getParcelable("configKey") : null;
        Intrinsics.checkNotNull(config);
        return config;
    }

    /* renamed from: y5 */
    private final void m26680y5() {
        AerTopNavigationBar aerTopNavigationBar = m26682s5().f66958f;
        aerTopNavigationBar.m22444g(new Function0() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EnterPhoneV2Fragment.m26681z5(this.f22060a);
            }
        });
        aerTopNavigationBar.setRightButtonBehavior(m26683t5().getIsNavRightButtonVisible() ? AerTopNavigationBar.ButtonBehavior.ALWAYS_VISIBLE : AerTopNavigationBar.ButtonBehavior.ALWAYS_HIDDEN);
    }

    /* renamed from: z5 */
    public static final Unit m26681z5(EnterPhoneV2Fragment enterPhoneV2Fragment) {
        enterPhoneV2Fragment.m26684u5().m26716f0();
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        OneTimePassword.f19836a.m23318h(this);
        m26680y5();
        m26665A5();
        m26687x5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e, androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo9601l3(context);
        ((C23237d) new C2169q0(this).m10405a(C23237d.class)).m73592R().mo73585a(this);
    }

    /* renamed from: s5 */
    public final C22526h m26682s5() {
        return (C22526h) this.binding.getValue(this, f22032G0[0]);
    }

    /* renamed from: t5 */
    public final Config m26683t5() {
        return (Config) this.config.getValue();
    }

    /* renamed from: u5 */
    public final EnterPhoneV2ViewModel m26684u5() {
        return (EnterPhoneV2ViewModel) this.viewModel.getValue();
    }

    /* renamed from: v5 */
    public final C7010j.a m26685v5() {
        C7010j.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* renamed from: w5 */
    public final void m26686w5(InterfaceC7009i.c state) {
        boolean z11 = state instanceof InterfaceC7009i.c.a;
        m26682s5().f66959g.setEnabled(z11);
        m26682s5().f66963k.setEnabled(z11);
        AerButton aerButton = m26682s5().f66954b;
        if (z11) {
            aerButton.m22456k();
        } else {
            aerButton.m22457l();
        }
        aerButton.setEnabled(!StringsKt.isBlank(m26682s5().f66959g.getText()));
        if (z11) {
            InterfaceC7009i.c.a aVar = (InterfaceC7009i.c.a) state;
            if (aVar.m26723b() != null) {
                C23423c c23423c = C23423c.f69808a;
                FragmentActivity fragmentActivityM9613p4 = m9613p4();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                String strM26724a = aVar.m26723b().m26724a();
                if (strM26724a == null) {
                    strM26724a = m9539N2(AbstractC20861f.f61763a);
                    Intrinsics.checkNotNullExpressionValue(strM26724a, "getString(...)");
                }
                c23423c.m74140d(fragmentActivityM9613p4, strM26724a, false);
                m26684u5().m26715e0();
            }
            AbstractC3707a abstractC3707aM26722a = aVar.m26722a();
            if (Intrinsics.areEqual(abstractC3707aM26722a, AbstractC3707a.a.f12635a)) {
                m26682s5().f66959g.m22583M(AbstractC21890g.f65201z);
                return;
            }
            if (abstractC3707aM26722a instanceof AbstractC3707a.b) {
                FreshInput freshInput = m26682s5().f66959g;
                String strM16009a = ((AbstractC3707a.b) aVar.m26722a()).m16009a();
                if (strM16009a == null) {
                    strM16009a = m9539N2(AbstractC20861f.f61763a);
                    Intrinsics.checkNotNullExpressionValue(strM16009a, "getString(...)");
                }
                freshInput.m22584N(strM16009a);
                return;
            }
            if (Intrinsics.areEqual(abstractC3707aM26722a, AbstractC3707a.c.f12637a)) {
                m26682s5().f66959g.m22583M(AbstractC21890g.f65150A);
            } else {
                if (abstractC3707aM26722a != null) {
                    throw new NoWhenBranchMatchedException();
                }
                m26682s5().f66959g.m22580G();
            }
        }
    }

    /* renamed from: x5 */
    public final void m26687x5() {
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new EnterPhoneV2Fragment$initScreenStateCollectors$1(this, null), 3, null);
        InterfaceC2178v interfaceC2178vM9551T22 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T22, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T22), null, null, new EnterPhoneV2Fragment$initScreenStateCollectors$2(this, null), 3, null);
    }
}
