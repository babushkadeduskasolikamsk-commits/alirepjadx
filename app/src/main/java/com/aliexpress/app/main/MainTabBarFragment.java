package com.aliexpress.app.main;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.core.os.AbstractC1585c;
import androidx.core.os.AbstractC1586d;
import androidx.core.view.AbstractC1690m;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.AbstractC2150h;
import androidx.view.AbstractC2180w;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2179v0;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import androidx.view.OnBackPressedDispatcher;
import bj.C3410b;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpresshd.home.BottomNavigationConfigurator;
import com.alibaba.aliexpresshd.home.manager.ProfileItemManager;
import com.aliexpress.aer.core.navigation.NavigationFragment;
import com.aliexpress.aer.core.navigation.presenter.C5139b;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnboardingStep;
import com.aliexpress.aer.inappupdate.AppUpdateOnboardingStep;
import com.aliexpress.aer.notifications.permission.NotificationPermissionStep;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.app.AbstractC7770l;
import com.aliexpress.app.AbstractC7771m;
import com.aliexpress.app.navigation.AbstractC7804g;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.AbstractC18431j;
import od0.C19637b;
import od0.InterfaceC19638c;
import org.jetbrains.annotations.NotNull;
import p024ap.C3080b;
import p340jr.C17534b;
import p465ol.C19823c;
import p483p3.AbstractC20042a;
import p548r9.AbstractC20694c;
import p598s2.C21374c;
import rd0.C20766f;
import sg.C21540g;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000£\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\n*\u0001Z\u0018\u0000 a2\u00020\u0001:\u0001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0011\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u001b\u0010#\u001a\u00020\u0006*\u00020 2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010\u001bJ\u001a\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0003J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J!\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\u0003R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006c"}, m57991d2 = {"Lcom/aliexpress/app/main/MainTabBarFragment;", "Lcom/aliexpress/aer/core/navigation/NavigationFragment;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "e5", "(Landroid/content/Intent;)V", "r5", "c5", "()Landroid/content/Intent;", "n5", "Z4", "j5", "t5", "o5", "q5", "m5", "Lcom/aliexpress/aer/core/navigation/presenter/b;", "backstack", "f5", "(Lcom/aliexpress/aer/core/navigation/presenter/b;)V", "Y4", "Landroid/view/MenuItem;", "item", "h5", "(Landroid/view/MenuItem;)V", "", "i5", "(Landroid/view/MenuItem;)Z", "g5", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "", "itemId", "k5", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;I)V", "s5", "Landroidx/fragment/app/Fragment;", "fragment", "Lpe/d;", "u5", "(Landroidx/fragment/app/Fragment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l5", "X4", "Landroid/os/Bundle;", "savedInstanceState", "o3", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "v3", "Lap/b;", "w0", "Lby/kirich1409/viewbindingdelegate/f;", "a5", "()Lap/b;", "binding", "Lcom/aliexpress/app/main/g;", "x0", "Lkotlin/Lazy;", "d5", "()Lcom/aliexpress/app/main/g;", "viewModel", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "y0", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/app/main/k;", "z0", "Lcom/aliexpress/app/main/k;", "tabBadgeHelper", "Lcom/aliexpress/app/main/b;", "A0", "Lcom/aliexpress/app/main/b;", "avatarIconNavigationSubscriber", "Lcom/aliexpress/app/main/j;", "B0", "Lcom/aliexpress/app/main/j;", "shopCartItemCountSubscriber", "Lcom/alibaba/aliexpresshd/home/BottomNavigationConfigurator;", "Lcom/alibaba/aliexpresshd/home/BottomNavigationConfigurator;", "bottomNavigationConfigurator", "Lcom/aliexpress/app/main/AvailableMainTabsInterceptor;", "D0", "Lcom/aliexpress/app/main/AvailableMainTabsInterceptor;", "bottomNavigationInterceptor", "com/aliexpress/app/main/MainTabBarFragment$activityOnStartObserver$1", "E0", "Lcom/aliexpress/app/main/MainTabBarFragment$activityOnStartObserver$1;", "activityOnStartObserver", "b5", "()Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "bottomNavigation", "F0", "a", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMainTabBarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 View.kt\nandroidx/core/view/ViewKt\n+ 7 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 8 Menu.kt\nandroidx/core/view/MenuKt\n*L\n1#1,339:1\n68#2,3:340\n106#3,15:343\n18#4,8:358\n1#5:366\n262#6,2:367\n209#7,8:369\n29#8:377\n*S KotlinDebug\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment\n*L\n68#1:340,3\n69#1:343,15\n71#1:358,8\n210#1:367,2\n292#1:369,8\n312#1:377\n*E\n"})
/* loaded from: classes4.dex */
public final class MainTabBarFragment extends NavigationFragment {

    /* renamed from: A0, reason: from kotlin metadata */
    public C7781b avatarIconNavigationSubscriber;

    /* renamed from: B0, reason: from kotlin metadata */
    public C7789j shopCartItemCountSubscriber;

    /* renamed from: C0, reason: from kotlin metadata */
    public BottomNavigationConfigurator bottomNavigationConfigurator;

    /* renamed from: D0, reason: from kotlin metadata */
    public AvailableMainTabsInterceptor bottomNavigationInterceptor;

    /* renamed from: E0, reason: from kotlin metadata */
    public final MainTabBarFragment$activityOnStartObserver$1 activityOnStartObserver;

    /* renamed from: w0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: x0, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: y0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: z0, reason: from kotlin metadata */
    public final C7790k tabBadgeHelper;

    /* renamed from: G0 */
    public static final /* synthetic */ KProperty[] f23866G0 = {Reflection.property1(new PropertyReference1Impl(MainTabBarFragment.class, "binding", "getBinding()Lcom/aliexpress/app/databinding/FragmentMainTabBarBinding;", 0))};

    /* renamed from: F0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.app.main.MainTabBarFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final Object m29300b(Bundle bundle, String str, Class cls) {
            return AbstractC1585c.m7062b(bundle, str, cls);
        }

        /* renamed from: c */
        public final MainTabBarFragment m29301c(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            MainTabBarFragment mainTabBarFragment = new MainTabBarFragment();
            Bundle bundleM7067a = AbstractC1586d.m7067a();
            bundleM7067a.putParcelable("delayedIntent", intent);
            mainTabBarFragment.m9642z4(bundleM7067a);
            return mainTabBarFragment;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.app.main.MainTabBarFragment$b */
    public static final class C7776b implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f23879a;

        /* renamed from: b */
        public final /* synthetic */ int f23880b;

        /* renamed from: c */
        public final /* synthetic */ MainTabBarFragment f23881c;

        public C7776b(Fragment fragment, int i11, MainTabBarFragment mainTabBarFragment) {
            this.f23879a = fragment;
            this.f23880b = i11;
            this.f23881c = mainTabBarFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            InterfaceC5141d.a aVar = InterfaceC5141d.f17912a;
            Fragment fragment = this.f23879a;
            FragmentManager fragmentManagerM9591i2 = this.f23881c.m9591i2();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9591i2, "getChildFragmentManager(...)");
            return PresenterExtensionsKt.m20978d(aVar, fragment, fragmentManagerM9591i2, this.f23880b);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [com.aliexpress.app.main.MainTabBarFragment$activityOnStartObserver$1] */
    public MainTabBarFragment() {
        super(AbstractC7771m.f23861b);
        this.binding = AbstractC3468e.m15365a(this, new Function1<MainTabBarFragment, C3080b>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C3080b invoke(@NotNull MainTabBarFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C3080b.m14446a(fragment.m9628u4());
            }
        });
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC2179v0 invoke() {
                return (InterfaceC2179v0) function0.invoke();
            }
        });
        final Function0 function02 = null;
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(C7786g.class), new Function0<C2177u0>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function03 = function02;
                if (function03 != null && (abstractC20042a = (AbstractC20042a) function03.invoke()) != null) {
                    return abstractC20042a;
                }
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
            }
        }, new Function0<C2169q0.b>() { // from class: com.aliexpress.app.main.MainTabBarFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                C2169q0.b bVarMo1136b1;
                InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(lazy);
                InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
                return (interfaceC2164o == null || (bVarMo1136b1 = interfaceC2164o.mo1136b1()) == null) ? this.mo1136b1() : bVarMo1136b1;
            }
        });
        this.presenter = LazyKt.lazy(new C7776b(this, AbstractC7770l.f23859f, this));
        this.tabBadgeHelper = new C7790k();
        this.activityOnStartObserver = new InterfaceC2152i() { // from class: com.aliexpress.app.main.MainTabBarFragment$activityOnStartObserver$1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10350a(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10351b(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10352c(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onResume(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10353d(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public void onStart(InterfaceC2178v owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.f23878a.m29279X4();
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10355f(this, interfaceC2178v);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e5 */
    public final void m29275e5(Intent intent) {
        AbstractC7804g.m29388a(m20968M4(), intent);
    }

    /* renamed from: o5 */
    private final void m29276o5() {
        ViewCompat.m7230R0(m29282a5().f11234f, new InterfaceC1706u() { // from class: com.aliexpress.app.main.d
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return MainTabBarFragment.m29277p5(this.f23896a, view, windowInsetsCompat);
            }
        });
    }

    /* renamed from: p5 */
    public static final WindowInsetsCompat m29277p5(MainTabBarFragment mainTabBarFragment, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7478b());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        C21374c c21374cM68588b = C21374c.m68588b(0, 0, 0, RangesKt.coerceAtMost(mainTabBarFragment.m29283b5().getHeight(), c21374cM7460f.f63319d));
        Intrinsics.checkNotNullExpressionValue(c21374cM68588b, "of(...)");
        C21374c c21374cM68590d = C21374c.m68590d(c21374cM7460f, c21374cM68588b);
        Intrinsics.checkNotNullExpressionValue(c21374cM68590d, "subtract(...)");
        return new WindowInsetsCompat.C1653b(insets).m7486b(WindowInsetsCompat.Type.m7481e(), C21374c.f63315e).m7486b(WindowInsetsCompat.Type.m7478b(), c21374cM68590d).m7485a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: u5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m29278u5(androidx.fragment.app.Fragment r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$1 r0 = (com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$1 r0 = new com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4b
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.time.Duration$Companion r9 = kotlin.time.Duration.INSTANCE
            kotlin.time.DurationUnit r9 = kotlin.time.DurationUnit.MINUTES
            long r5 = kotlin.time.DurationKt.toDuration(r4, r9)
            com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2 r9 = new com.aliexpress.app.main.MainTabBarFragment$waitCurrentAerPage$2
            r9.<init>(r8, r3)
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.m58311f(r5, r9, r0)
            if (r9 != r1) goto L4b
            return r1
        L4b:
            pe.d r9 = (pe.C20167d) r9
            if (r9 == 0) goto L54
            java.util.Map r8 = r9.m75830unboximpl()
            return r8
        L54:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.main.MainTabBarFragment.m29278u5(androidx.fragment.app.Fragment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.core.navigation.NavigationFragment, com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Lifecycle lifecycleMo1133U1;
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null && (lifecycleMo1133U1 = fragmentActivityM9576d2.mo1133U1()) != null) {
            lifecycleMo1133U1.mo10257a(this.activityOnStartObserver);
        }
        m29294n5();
        m29276o5();
        m29295q5();
        m29293m5();
    }

    /* renamed from: X4 */
    public final void m29279X4() {
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = m9613p4().mo1132N0();
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        onBackPressedDispatcherMo1132N0.m1172i(interfaceC2178vM9551T2, new C7782c(mo20627C0(), m29283b5()));
    }

    /* renamed from: Y4 */
    public final void m29280Y4() {
        this.tabBadgeHelper.m29334b();
        BottomNavigationConfigurator bottomNavigationConfigurator = this.bottomNavigationConfigurator;
        if (bottomNavigationConfigurator != null) {
            bottomNavigationConfigurator.m17565q();
        }
        this.bottomNavigationConfigurator = null;
    }

    /* renamed from: Z4 */
    public final void m29281Z4() {
        C7781b c7781b = this.avatarIconNavigationSubscriber;
        if (c7781b != null) {
            c7781b.m29325c();
        }
        this.avatarIconNavigationSubscriber = null;
        C7789j c7789j = this.shopCartItemCountSubscriber;
        if (c7789j != null) {
            c7789j.m29332c();
        }
        this.shopCartItemCountSubscriber = null;
        m29298t5();
    }

    /* renamed from: a5 */
    public final C3080b m29282a5() {
        return (C3080b) this.binding.getValue(this, f23866G0[0]);
    }

    /* renamed from: b5 */
    public final BottomNavigationView m29283b5() {
        BottomNavigationView navigation = m29282a5().f11233e;
        Intrinsics.checkNotNullExpressionValue(navigation, "navigation");
        return navigation;
    }

    /* renamed from: c5 */
    public final Intent m29284c5() {
        Bundle bundleM9588h2 = m9588h2();
        Intent intent = bundleM9588h2 != null ? (Intent) INSTANCE.m29300b(bundleM9588h2, "delayedIntent", Intent.class) : null;
        Bundle bundleM9588h22 = m9588h2();
        if (bundleM9588h22 != null) {
            bundleM9588h22.putParcelable("delayedIntent", null);
        }
        return intent;
    }

    /* renamed from: d5 */
    public final C7786g m29285d5() {
        return (C7786g) this.viewModel.getValue();
    }

    /* renamed from: f5 */
    public final void m29286f5(C5139b backstack) {
        Object next;
        String strM20990b = backstack.m20990b();
        if (strM20990b == null) {
            return;
        }
        Menu menu = m29283b5().getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        Iterator it = AbstractC1690m.m7657a(menu).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(AbstractC7791l.m29338a((MenuItem) next), strM20990b)) {
                    break;
                }
            }
        }
        MenuItem menuItem = (MenuItem) next;
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            if (m29283b5().getSelectedItemId() != iIntValue) {
                m29291k5(m29283b5(), iIntValue);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Unknown backstack tag " + backstack.m20990b() + "; all tags should be registered in itemIdTags").toString());
    }

    /* renamed from: g5 */
    public final boolean m29287g5(MenuItem item) {
        Intent intent = item.getIntent();
        Uri data = intent != null ? intent.getData() : null;
        if (data == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C19637b c19637b = new C19637b(true);
        String strM29338a = AbstractC7791l.m29338a(item);
        InterfaceC21538e.b.m69138b(m20968M4(), data, MapsKt.mapOf(TuplesKt.m57998to("openType", "switchBackstack"), TuplesKt.m57998to("backstackTag", strM29338a), TuplesKt.m57998to("tag", strM29338a), TuplesKt.m57998to("switchStrategy", "keep"), TuplesKt.m57998to("tabOptions", c19637b)), null, 4, null);
        return c19637b.m62721a();
    }

    /* renamed from: h5 */
    public final void m29288h5(MenuItem item) {
        InterfaceC2770e interfaceC2770eMo21001j = mo20627C0().mo21001j();
        if (interfaceC2770eMo21001j instanceof InterfaceC19638c) {
            ((InterfaceC19638c) interfaceC2770eMo21001j).mo22201Q0();
        } else {
            mo20627C0().mo20997f();
        }
    }

    /* renamed from: i5 */
    public final boolean m29289i5(MenuItem item) {
        m29297s5(item);
        return m29287g5(item);
    }

    /* renamed from: j5 */
    public final void m29290j5() {
        if (this.bottomNavigationInterceptor != null) {
            return;
        }
        AvailableMainTabsInterceptor availableMainTabsInterceptor = new AvailableMainTabsInterceptor(mo20627C0(), m29283b5());
        C21540g.m69141e(availableMainTabsInterceptor);
        this.bottomNavigationInterceptor = availableMainTabsInterceptor;
    }

    /* renamed from: k5 */
    public final void m29291k5(BottomNavigationView bottomNavigationView, int i11) {
        bottomNavigationView.setOnItemSelectedListener(null);
        bottomNavigationView.setSelectedItemId(i11);
        bottomNavigationView.setOnItemSelectedListener(new C7784e(this));
    }

    /* renamed from: l5 */
    public final void m29292l5() {
        if (mo20627C0().mo20999h().m20989a().isEmpty()) {
            Menu menu = m29283b5().getMenu();
            Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
            m29287g5(menu.getItem(0));
        }
    }

    /* renamed from: m5 */
    public final void m29293m5() {
        m29283b5().setOnItemSelectedListener(new C7784e(this));
        m29283b5().setOnItemReselectedListener(new NavigationBarView.InterfaceC10972b() { // from class: com.aliexpress.app.main.f
            @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC10972b
            /* renamed from: a */
            public final void mo29328a(MenuItem menuItem) {
                this.f23898a.m29288h5(menuItem);
            }
        });
        BottomNavigationConfigurator bottomNavigationConfigurator = new BottomNavigationConfigurator(m29283b5());
        bottomNavigationConfigurator.m17559j();
        bottomNavigationConfigurator.m17563n();
        this.bottomNavigationConfigurator = bottomNavigationConfigurator;
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(interfaceC2178vM9551T2), null, null, new MainTabBarFragment$setupBottomNavigationMenu$4(this, null), 3, null);
    }

    /* renamed from: n5 */
    public final void m29294n5() {
        this.avatarIconNavigationSubscriber = new C7781b(new ProfileItemManager(m29283b5())).m29324b();
        AbstractC20694c serviceInstance = AbstractC20694c.getServiceInstance(AerShopcartService.class);
        Intrinsics.checkNotNullExpressionValue(serviceInstance, "getServiceInstance(...)");
        InterfaceC2178v interfaceC2178vM9551T2 = m9551T2();
        Intrinsics.checkNotNullExpressionValue(interfaceC2178vM9551T2, "getViewLifecycleOwner(...)");
        LayoutInflater layoutInflaterM9626u2 = m9626u2();
        Intrinsics.checkNotNullExpressionValue(layoutInflaterM9626u2, "getLayoutInflater(...)");
        ShopCartItemCountManager shopCartItemCountManager = new ShopCartItemCountManager((AerShopcartService) serviceInstance, interfaceC2178vM9551T2, layoutInflaterM9626u2, m29283b5(), this.tabBadgeHelper, m29285d5().m29329R());
        shopCartItemCountManager.m29316g();
        shopCartItemCountManager.m29318i();
        this.shopCartItemCountSubscriber = new C7789j(shopCartItemCountManager).m29331b();
        m29290j5();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66502f(this);
        if (savedInstanceState == null) {
            AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MainTabBarFragment$onCreate$1(this, null), 3, null);
        }
    }

    /* renamed from: q5 */
    public final void m29295q5() {
        View debugLine = m29282a5().f11230b;
        Intrinsics.checkNotNullExpressionValue(debugLine, "debugLine");
        debugLine.setVisibility(8);
    }

    /* renamed from: r5 */
    public final void m29296r5() {
        C19823c.f58553a.m64038e(new AppUpdateOnboardingStep(mo20627C0()), new NotificationPermissionStep(mo20627C0()), new ConfirmGeoOnboardingStep(mo20627C0(), new C3410b(), new C17534b(C7940a.f24493a)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s5 */
    public final void m29297s5(MenuItem item) {
        String spm_b;
        int i11;
        Fragment fragmentMo21001j = mo20627C0().mo21001j();
        InterfaceC4085d interfaceC4085d = fragmentMo21001j instanceof InterfaceC4085d ? (InterfaceC4085d) fragmentMo21001j : null;
        if (interfaceC4085d == null || (spm_b = interfaceC4085d.getSPM_B()) == null) {
            spm_b = "null";
        }
        String str = spm_b;
        Menu menu = m29283b5().getMenu();
        Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
        Iterator it = AbstractC1690m.m7657a(menu).iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            }
            Object next = it.next();
            if (i12 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (((MenuItem) next).getItemId() == item.getItemId()) {
                i11 = i12;
                break;
            }
            i12++;
        }
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new MainTabBarFragment$trackItemSelected$1(fragmentMo21001j, item, i11, str, this, null), 3, null);
    }

    /* renamed from: t5 */
    public final void m29298t5() {
        AvailableMainTabsInterceptor availableMainTabsInterceptor = this.bottomNavigationInterceptor;
        if (availableMainTabsInterceptor != null) {
            C21540g.m69144h(availableMainTabsInterceptor);
        }
        this.bottomNavigationInterceptor = null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        Lifecycle lifecycleMo1133U1;
        super.mo792v3();
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null && (lifecycleMo1133U1 = fragmentActivityM9576d2.mo1133U1()) != null) {
            lifecycleMo1133U1.mo10260d(this.activityOnStartObserver);
        }
        m29281Z4();
        m29280Y4();
    }
}
