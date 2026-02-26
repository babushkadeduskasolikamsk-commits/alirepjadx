package com.aliexpress.aer.notifications.permission.presentation.view;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.aer.notifications.onboarding.AbstractC7126b;
import com.aliexpress.aer.notifications.permission.domain.model.NotificationsPermissionInfo;
import com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionFragment;
import com.aliexpress.aer.notifications.permission.presentation.viewmodel.PermissionViewModel;
import ii0.AbstractC15401a;
import ii0.C15403c;
import km.C17800a;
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
import p192em.C14273d;
import p350k0.C17624g;
import p679vl.AbstractC22534b;
import p749xl.AbstractC23017a;
import p785yl.InterfaceC23241a;
import p820zl.InterfaceC23425a;
import summer.C21609c;

@Metadata(m57990d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013RA\u0010\u001f\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00170\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R/\u00108\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001008V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006?"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/permission/presentation/view/NotificationsPermissionFragment;", "Lii0/a;", "Lzl/a;", "Lli/a;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "s3", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lem/d;", "v0", "Lby/kirich1409/viewbindingdelegate/f;", "V4", "()Lem/d;", "binding", "Lkotlin/Function1;", "Lyl/a;", "", "Lkotlin/ParameterName;", "name", "command", "w0", "Lkotlin/jvm/functions/Function1;", "getExecuteNavigation", "()Lkotlin/jvm/functions/Function1;", "executeNavigation", "Lcom/aliexpress/aer/notifications/permission/presentation/viewmodel/PermissionViewModel;", "x0", "Lii0/c;", "X4", "()Lcom/aliexpress/aer/notifications/permission/presentation/viewmodel/PermissionViewModel;", "viewModel", "Landroidx/activity/result/d;", "", "y0", "Landroidx/activity/result/d;", "requestPermissionLauncher", "z0", "Lkotlin/Lazy;", "W4", "()Lyl/a;", "navigator", "Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "<set-?>", "A0", "Lsummer/c;", "o0", "()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", "M", "(Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;)V", "screenInfo", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "B0", "a", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNotificationsPermissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationsPermissionFragment.kt\ncom/aliexpress/aer/notifications/permission/presentation/view/NotificationsPermissionFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,104:1\n68#2,3:105\n*S KotlinDebug\n*F\n+ 1 NotificationsPermissionFragment.kt\ncom/aliexpress/aer/notifications/permission/presentation/view/NotificationsPermissionFragment\n*L\n30#1:105,3\n*E\n"})
/* loaded from: classes4.dex */
public final class NotificationsPermissionFragment extends AbstractC15401a implements InterfaceC23425a, InterfaceC18927a {

    /* renamed from: A0, reason: from kotlin metadata */
    public final C21609c screenInfo;

    /* renamed from: v0, reason: from kotlin metadata */
    public final InterfaceC3469f binding = AbstractC3468e.m15365a(this, new Function1<NotificationsPermissionFragment, C14273d>() { // from class: com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionFragment$special$$inlined$viewBindingFragment$default$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final C14273d invoke(@NotNull NotificationsPermissionFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return C14273d.m50370a(fragment.m9628u4());
        }
    });

    /* renamed from: w0, reason: from kotlin metadata */
    public final Function1 executeNavigation = new Function1() { // from class: lm.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return NotificationsPermissionFragment.m27296U4(this.f55288a, (Function1) obj);
        }
    };

    /* renamed from: x0, reason: from kotlin metadata */
    public final C15403c viewModel = getProvider().m15254a(this, new Function0() { // from class: lm.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationsPermissionFragment.m27303d5(this.f55289a);
        }
    });

    /* renamed from: y0, reason: from kotlin metadata */
    public final AbstractC0467d requestPermissionLauncher;

    /* renamed from: z0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: C0 */
    public static final /* synthetic */ KProperty[] f22521C0 = {Reflection.property1(new PropertyReference1Impl(NotificationsPermissionFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/notifications/onboarding/databinding/PermissionFragmentBinding;", 0)), Reflection.property1(new PropertyReference1Impl(NotificationsPermissionFragment.class, "viewModel", "getViewModel()Lcom/aliexpress/aer/notifications/permission/presentation/viewmodel/PermissionViewModel;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(NotificationsPermissionFragment.class, "screenInfo", "getScreenInfo()Lcom/aliexpress/aer/notifications/general/domain/model/BaseNotificationsInfo;", 0))};

    /* renamed from: B0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.notifications.permission.presentation.view.NotificationsPermissionFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NotificationsPermissionFragment m27306a() {
            return new NotificationsPermissionFragment();
        }

        public Companion() {
        }
    }

    public NotificationsPermissionFragment() {
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(new C17624g(), new InterfaceC0464a() { // from class: lm.d
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                NotificationsPermissionFragment.m27299Z4(this.f55290a, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResult(...)");
        this.requestPermissionLauncher = abstractC0467dMo1131M0;
        this.navigator = LazyKt.lazy(new Function0() { // from class: lm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NotificationsPermissionFragment.m27298Y4(this.f55291a);
            }
        });
        this.screenInfo = AbstractC15401a.INSTANCE.m53468a(new Function1() { // from class: lm.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NotificationsPermissionFragment.m27300a5(this.f55292a, (BaseNotificationsInfo) obj);
            }
        });
    }

    /* renamed from: U4 */
    public static final Unit m27296U4(NotificationsPermissionFragment notificationsPermissionFragment, Function1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.invoke(notificationsPermissionFragment.m27297W4());
        return Unit.INSTANCE;
    }

    /* renamed from: W4 */
    private final InterfaceC23241a m27297W4() {
        return (InterfaceC23241a) this.navigator.getValue();
    }

    /* renamed from: Y4 */
    public static final C17800a m27298Y4(NotificationsPermissionFragment notificationsPermissionFragment) {
        return new C17800a(notificationsPermissionFragment);
    }

    /* renamed from: Z4 */
    public static final void m27299Z4(NotificationsPermissionFragment notificationsPermissionFragment, Boolean bool) {
        notificationsPermissionFragment.m27305X4().m27310d0();
    }

    /* renamed from: a5 */
    public static final Unit m27300a5(final NotificationsPermissionFragment notificationsPermissionFragment, BaseNotificationsInfo baseNotificationsInfo) {
        final NotificationsPermissionInfo notificationsPermissionInfo = baseNotificationsInfo instanceof NotificationsPermissionInfo ? (NotificationsPermissionInfo) baseNotificationsInfo : null;
        if (notificationsPermissionInfo == null) {
            notificationsPermissionFragment.m27297W4().mo52289a(false);
            return Unit.INSTANCE;
        }
        C14273d c14273dM27304V4 = notificationsPermissionFragment.m27304V4();
        ImageView agreementPicture = c14273dM27304V4.f42127d;
        Intrinsics.checkNotNullExpressionValue(agreementPicture, "agreementPicture");
        AbstractC23017a.m72904a(agreementPicture, notificationsPermissionInfo.getImage());
        c14273dM27304V4.f42129f.setText(notificationsPermissionInfo.getTitle());
        c14273dM27304V4.f42128e.setText(notificationsPermissionInfo.getSubtitle());
        c14273dM27304V4.f42125b.setText(notificationsPermissionInfo.getTurnOnButtonTitle());
        c14273dM27304V4.f42126c.setText(notificationsPermissionInfo.getSkipButtonTitle());
        c14273dM27304V4.f42125b.setOnClickListener(new View.OnClickListener() { // from class: lm.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationsPermissionFragment.m27301b5(this.f55293a, notificationsPermissionInfo, view);
            }
        });
        c14273dM27304V4.f42126c.setOnClickListener(new View.OnClickListener() { // from class: lm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationsPermissionFragment.m27302c5(this.f55295a, notificationsPermissionInfo, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: b5 */
    public static final void m27301b5(NotificationsPermissionFragment notificationsPermissionFragment, NotificationsPermissionInfo notificationsPermissionInfo, View view) {
        if (ContextCompat.m6897a(notificationsPermissionFragment.m9619r4(), "android.permission.POST_NOTIFICATIONS") == 0) {
            notificationsPermissionFragment.m27305X4().m27310d0();
        } else if (Build.VERSION.SDK_INT >= 33) {
            notificationsPermissionFragment.requestPermissionLauncher.m1256a("android.permission.POST_NOTIFICATIONS");
        }
        notificationsPermissionFragment.m27305X4().m27312g0(notificationsPermissionInfo.getTurnOnButtonTitle(), true);
    }

    /* renamed from: c5 */
    public static final void m27302c5(NotificationsPermissionFragment notificationsPermissionFragment, NotificationsPermissionInfo notificationsPermissionInfo, View view) {
        notificationsPermissionFragment.m27305X4().m27312g0(notificationsPermissionInfo.getSkipButtonTitle(), false);
    }

    /* renamed from: d5 */
    public static final PermissionViewModel m27303d5(NotificationsPermissionFragment notificationsPermissionFragment) {
        return new PermissionViewModel(AbstractC22534b.m71867c(notificationsPermissionFragment).m71888h(), AbstractC22534b.m71867c(notificationsPermissionFragment).m71886f());
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: M */
    public void mo27224M(BaseNotificationsInfo baseNotificationsInfo) {
        this.screenInfo.setValue(this, f22521C0[2], baseNotificationsInfo);
    }

    @Override // li.InterfaceC18927a
    /* renamed from: P1 */
    public Activity getActivity() {
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: V4 */
    public final C14273d m27304V4() {
        return (C14273d) this.binding.getValue(this, f22521C0[0]);
    }

    /* renamed from: X4 */
    public final PermissionViewModel m27305X4() {
        return (PermissionViewModel) this.viewModel.getValue(this, f22521C0[1]);
    }

    @Override // p820zl.InterfaceC23426b
    public Function1 getExecuteNavigation() {
        return this.executeNavigation;
    }

    @Override // p820zl.InterfaceC23425a
    /* renamed from: o0 */
    public BaseNotificationsInfo mo27228o0() {
        return (BaseNotificationsInfo) this.screenInfo.getValue(this, f22521C0[2]);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(AbstractC7126b.f22452d, container, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}
