package com.aliexpress.aer.core.navigation;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/NavigationFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "", "contentLayoutId", "<init>", "(I)V", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "t0", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "u0", "M4", "()Lsg/e;", "navigator", "", "v0", "getResultSender", "()Ljava/lang/Object;", "resultSender", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationFragment.kt\ncom/aliexpress/aer/core/navigation/NavigationFragment\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,19:1\n15#2,11:20\n172#3,9:31\n*S KotlinDebug\n*F\n+ 1 NavigationFragment.kt\ncom/aliexpress/aer/core/navigation/NavigationFragment\n*L\n14#1:20,11\n17#1:31,9\n*E\n"})
/* loaded from: classes4.dex */
public abstract class NavigationFragment extends Fragment implements InterfaceC5175j {

    /* renamed from: t0, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: u0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy resultSender;

    /* renamed from: com.aliexpress.aer.core.navigation.NavigationFragment$a */
    public static final class C5125a implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ Fragment f17895a;

        /* renamed from: b */
        public final /* synthetic */ int f17896b;

        /* renamed from: c */
        public final /* synthetic */ Fragment f17897c;

        public C5125a(Fragment fragment, int i11, Fragment fragment2) {
            this.f17895a = fragment;
            this.f17896b = i11;
            this.f17897c = fragment2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20978d(InterfaceC5141d.f17912a, this.f17895a, this.f17897c.m9502A2(), this.f17896b);
        }
    }

    public NavigationFragment() {
        this(0, 1, null);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: M4 */
    public final InterfaceC21538e m20968M4() {
        return (InterfaceC21538e) this.navigator.getValue();
    }

    public /* synthetic */ NavigationFragment(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i11);
    }

    public NavigationFragment(int i11) {
        super(i11);
        this.presenter = LazyKt.lazy(new C5125a(this, 0, this));
        this.navigator = AbstractC21542i.m69149b(new PropertyReference0Impl(this) { // from class: com.aliexpress.aer.core.navigation.NavigationFragment$navigator$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((NavigationFragment) this.receiver).mo20627C0();
            }
        });
        final Function0 function0 = null;
        this.resultSender = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(C5129d.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.core.navigation.NavigationFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return this.m9613p4().mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.core.navigation.NavigationFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a invoke() {
                AbstractC20042a abstractC20042a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC20042a = (AbstractC20042a) function02.invoke()) == null) ? this.m9613p4().mo1137c1() : abstractC20042a;
            }
        }, new Function0<C2169q0.b>() { // from class: com.aliexpress.aer.core.navigation.NavigationFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2169q0.b invoke() {
                return this.m9613p4().mo1136b1();
            }
        });
    }
}
