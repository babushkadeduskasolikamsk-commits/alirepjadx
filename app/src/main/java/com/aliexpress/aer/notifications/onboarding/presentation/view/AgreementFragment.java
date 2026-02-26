package com.aliexpress.aer.notifications.onboarding.presentation.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.aer.notifications.onboarding.AbstractC7126b;
import com.aliexpress.aer.notifications.onboarding.domain.model.NotificationsOnboardingInfo;
import com.aliexpress.aer.notifications.onboarding.presentation.viewmodel.AgreementViewModel;
import gm.C14923a;
import ii0.AbstractC15401a;
import ii0.C15403c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import li.InterfaceC18927a;
import org.jetbrains.annotations.NotNull;
import p192em.C14270a;
import p679vl.AbstractC22534b;
import p749xl.AbstractC23017a;
import p785yl.InterfaceC23241a;
import p820zl.InterfaceC23425a;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015RA\u0010 \u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00060\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R/\u00104\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006;"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/presentation/view/AgreementFragment;", "Lii0/a;", "Lzl/a;", "Lli/a;", "<init>", "()V", "", "I3", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lem/a;", "v0", "Lby/kirich1409/viewbindingdelegate/f;", "U4", "()Lem/a;", "binding", "Lkotlin/Function1;", "Lyl/a;", "Lkotlin/ParameterName;", "name", "command", "w0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "Lcom/aliexpress/aer/notifications/onboarding/presentation/viewmodel/AgreementViewModel;", "x0", "Lii0/c;", "W4", "()Lcom/aliexpress/aer/notifications/onboarding/presentation/viewmodel/AgreementViewModel;", "viewModel", "y0", "Lkotlin/Lazy;", "V4", "()Lyl/a;", "navigator", "Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "<set-?>", "z0", "Lsummer/c;", "o0", "()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "M", "(Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;)V", "screenInfo", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "A0", "a", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAgreementFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AgreementFragment.kt\ncom/aliexpress/aer/notifications/onboarding/presentation/view/AgreementFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,136:1\n68#2,3:137\n*S KotlinDebug\n*F\n+ 1 AgreementFragment.kt\ncom/aliexpress/aer/notifications/onboarding/presentation/view/AgreementFragment\n*L\n33#1:137,3\n*E\n"})
/* loaded from: classes4.dex */
public final class AgreementFragment extends AbstractC15401a implements InterfaceC23425a, InterfaceC18927a {

    /* renamed from: v0, reason: from kotlin metadata */
    public final InterfaceC3469f binding = AbstractC3468e.m15365a(this, new Function1<AgreementFragment, C14270a>() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.AgreementFragment$special$$inlined$viewBindingFragment$default$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final C14270a invoke(@NotNull AgreementFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return C14270a.m50360a(fragment.m9628u4());
        }
    });

    /* renamed from: w0, reason: from kotlin metadata */
    public final Function1 executeNavigation = new Function1() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AgreementFragment.m27218T4(this.f22483a, (Function1) obj);
        }
    };

    /* renamed from: x0, reason: from kotlin metadata */
    public final C15403c viewModel = getProvider().m15254a(this, new Function0() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AgreementFragment.m27223b5(this.f22484a);
        }
    });

    /* renamed from: y0, reason: from kotlin metadata */
    public final Lazy navigator = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AgreementFragment.m27219X4(this.f22485a);
        }
    });

    /* renamed from: z0, reason: from kotlin metadata */
    public final C21609c screenInfo = AbstractC15401a.INSTANCE.m53468a(new Function1() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AgreementFragment.m27220Y4(this.f22486a, (BaseNotificationsInfo) obj);
        }
    });

    /* renamed from: B0 */
    public static final /* synthetic */ KProperty[] f22472B0 = {Reflection.property1(new PropertyReference1Impl(AgreementFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/notifications/onboarding/databinding/AgreementFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(AgreementFragment.class, "viewModel", "getViewModel()Lcom/aliexpress/aer/notifications/onboarding/presentation/viewmodel/AgreementViewModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(AgreementFragment.class, "screenInfo", "getScreenInfo()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", 0))};

    /* renamed from: A0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.notifications.onboarding.presentation.view.AgreementFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AgreementFragment m27229a() {
            return new AgreementFragment();
        }

        public Companion() {
        }
    }

    /* renamed from: T4 */
    public static final Unit m27218T4(AgreementFragment agreementFragment, Function1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.invoke(agreementFragment.m27226V4());
        return Unit.INSTANCE;
    }

    /* renamed from: X4 */
    public static final C14923a m27219X4(AgreementFragment agreementFragment) {
        return new C14923a(agreementFragment);
    }

    /* renamed from: Y4 */
    public static final Unit m27220Y4(final AgreementFragment agreementFragment, BaseNotificationsInfo baseNotificationsInfo) {
        NotificationsOnboardingInfo notificationsOnboardingInfo = baseNotificationsInfo instanceof NotificationsOnboardingInfo ? (NotificationsOnboardingInfo) baseNotificationsInfo : null;
        if (notificationsOnboardingInfo == null) {
            agreementFragment.m27226V4().mo52289a(false);
            return Unit.INSTANCE;
        }
        final C14270a c14270aM27225U4 = agreementFragment.m27225U4();
        ImageView agreementPicture = c14270aM27225U4.f42117d;
        Intrinsics.checkNotNullExpressionValue(agreementPicture, "agreementPicture");
        AbstractC23017a.m72904a(agreementPicture, notificationsOnboardingInfo.getImage());
        c14270aM27225U4.f42119f.setText(notificationsOnboardingInfo.getTitle());
        c14270aM27225U4.f42118e.setText(notificationsOnboardingInfo.getSubtitle());
        CheckBox agreementCheckBox = c14270aM27225U4.f42115b;
        Intrinsics.checkNotNullExpressionValue(agreementCheckBox, "agreementCheckBox");
        AbstractC7138g.m27239b(agreementCheckBox, notificationsOnboardingInfo.getCheckboxTitle());
        c14270aM27225U4.f42115b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                AgreementFragment.m27221Z4(this.f22487a, compoundButton, z11);
            }
        });
        c14270aM27225U4.f42116c.setText(notificationsOnboardingInfo.getCompleteButtonTitle());
        c14270aM27225U4.f42116c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.notifications.onboarding.presentation.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AgreementFragment.m27222a5(this.f22488a, c14270aM27225U4, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: Z4 */
    public static final void m27221Z4(AgreementFragment agreementFragment, CompoundButton compoundButton, boolean z11) {
        agreementFragment.m27227W4().m27247i0(z11);
    }

    /* renamed from: a5 */
    public static final void m27222a5(AgreementFragment agreementFragment, C14270a c14270a, View view) {
        agreementFragment.m27227W4().m27249k0();
        agreementFragment.m27227W4().m27248j0(c14270a.f42115b.isChecked());
    }

    /* renamed from: b5 */
    public static final AgreementViewModel m27223b5(AgreementFragment agreementFragment) {
        return new AgreementViewModel(AbstractC22534b.m71866b(agreementFragment).m71879j(), AbstractC22534b.m71866b(agreementFragment).m71878i(), AbstractC22534b.m71866b(agreementFragment).m71876g());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        m27227W4().m27250l0();
        super.mo9527I3();
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: M */
    public void mo27224M(BaseNotificationsInfo baseNotificationsInfo) {
        this.screenInfo.setValue(this, f22472B0[2], baseNotificationsInfo);
    }

    @Override // li.InterfaceC18927a
    /* renamed from: P1 */
    public Activity getActivity() {
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: U4 */
    public final C14270a m27225U4() {
        return (C14270a) this.binding.getValue(this, f22472B0[0]);
    }

    /* renamed from: V4 */
    public final InterfaceC23241a m27226V4() {
        return (InterfaceC23241a) this.navigator.getValue();
    }

    /* renamed from: W4 */
    public final AgreementViewModel m27227W4() {
        return (AgreementViewModel) this.viewModel.getValue(this, f22472B0[1]);
    }

    @Override // p820zl.InterfaceC23426b
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: o0 */
    public BaseNotificationsInfo mo27228o0() {
        return (BaseNotificationsInfo) this.screenInfo.getValue(this, f22472B0[2]);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(AbstractC7126b.f22449a, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
