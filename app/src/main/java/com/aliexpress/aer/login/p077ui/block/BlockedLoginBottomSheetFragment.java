package com.aliexpress.aer.login.p077ui.block;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.login.p077ui.AbstractC5818f;
import com.aliexpress.aer.login.p077ui.C6456o;
import com.aliexpress.aer.login.p077ui.login.LoginActivity;
import com.aliexpress.aer.login.p077ui.loginByEmail.AbstractC6074r;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p483p3.AbstractC20042a;
import p493pi.C20204d;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFragment;", "Lcom/aliexpress/aer/login/ui/f;", "Lcom/aliexpress/aer/login/ui/block/g;", "<init>", "()V", "", "W5", "Landroid/os/Bundle;", "savedInstanceState", "i3", "(Landroid/os/Bundle;)V", "Lpi/d;", "i1", "Lby/kirich1409/viewbindingdelegate/f;", "U5", "()Lpi/d;", "binding", "Lcom/aliexpress/aer/login/ui/block/j;", "j1", "Lkotlin/Lazy;", "V5", "()Lcom/aliexpress/aer/login/ui/block/j;", "viewModel", "Lkotlin/Function0;", "k1", "Lkotlin/jvm/functions/Function0;", "H1", "()Lkotlin/jvm/functions/Function0;", "displayOtherError", "l1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBlockedLoginBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockedLoginBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n*L\n1#1,56:1\n85#2,3:57\n70#2:60\n92#2:61\n70#2:62\n106#3,15:63\n*S KotlinDebug\n*F\n+ 1 BlockedLoginBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFragment\n*L\n17#1:57,3\n17#1:60\n17#1:61\n17#1:62\n22#1:63,15\n*E\n"})
/* loaded from: classes4.dex */
public final class BlockedLoginBottomSheetFragment extends AbstractC5818f implements InterfaceC5811g {

    /* renamed from: i1, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: j1, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* renamed from: k1, reason: from kotlin metadata */
    public final Function0 displayOtherError;

    /* renamed from: m1 */
    public static final /* synthetic */ KProperty[] f19869m1 = {Reflection.property1(new PropertyReference1Impl(BlockedLoginBottomSheetFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginBlockedPopupBinding;", 0))};

    /* renamed from: l1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BlockedLoginBottomSheetFragment m23394a(String restoreUrl) {
            Intrinsics.checkNotNullParameter(restoreUrl, "restoreUrl");
            BlockedLoginBottomSheetFragment blockedLoginBottomSheetFragment = new BlockedLoginBottomSheetFragment();
            Bundle bundle = new Bundle();
            bundle.putString("restore_url", restoreUrl);
            blockedLoginBottomSheetFragment.m9642z4(bundle);
            return blockedLoginBottomSheetFragment;
        }

        public Companion() {
        }
    }

    public BlockedLoginBottomSheetFragment() {
        super(AbstractC23181c.f69006g);
        final int i11 = AbstractC23180b.f68919d0;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C20204d>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20204d invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20204d.m64706a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
        Function0 function0 = new Function0() { // from class: com.aliexpress.aer.login.ui.block.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedLoginBottomSheetFragment.m23390Y5(this.f19879a);
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$special$$inlined$viewModels$default$1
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
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InterfaceC2179v0>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$special$$inlined$viewModels$default$2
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
        this.viewModel = FragmentViewModelLazyKt.m9859c(this, Reflection.getOrCreateKotlinClass(C5814j.class), new Function0<C2177u0>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C2177u0 invoke() {
                return FragmentViewModelLazyKt.m9861e(lazy).mo1134W();
            }
        }, new Function0<AbstractC20042a>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFragment$special$$inlined$viewModels$default$4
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
        this.displayOtherError = new Function0() { // from class: com.aliexpress.aer.login.ui.block.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedLoginBottomSheetFragment.m23387T5(this.f19880a);
            }
        };
    }

    /* renamed from: T5 */
    public static final Unit m23387T5(BlockedLoginBottomSheetFragment blockedLoginBottomSheetFragment) {
        AbstractC6074r.m24172c(blockedLoginBottomSheetFragment);
        return Unit.INSTANCE;
    }

    /* renamed from: W5 */
    private final void m23388W5() {
        m23392U5().f59231c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.block.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlockedLoginBottomSheetFragment.m23389X5(this.f19878a, view);
            }
        });
    }

    /* renamed from: X5 */
    public static final void m23389X5(BlockedLoginBottomSheetFragment blockedLoginBottomSheetFragment, View view) {
        blockedLoginBottomSheetFragment.mo21596H5().m23409e0();
    }

    /* renamed from: Y5 */
    public static final C2169q0.b m23390Y5(BlockedLoginBottomSheetFragment blockedLoginBottomSheetFragment) {
        FragmentActivity fragmentActivityM9613p4 = blockedLoginBottomSheetFragment.m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.aliexpress.aer.login.ui.login.LoginActivity");
        return new C6456o((LoginActivity) fragmentActivityM9613p4);
    }

    @Override // com.aliexpress.aer.login.p077ui.block.InterfaceC5811g
    /* renamed from: H1, reason: from getter */
    public Function0 getDisplayOtherError() {
        return this.displayOtherError;
    }

    /* renamed from: U5 */
    public final C20204d m23392U5() {
        return (C20204d) this.binding.getValue(this, f19869m1[0]);
    }

    @Override // com.aliexpress.aer.core.utils.summer.AbstractC5305c
    /* renamed from: V5, reason: merged with bridge method [inline-methods] */
    public C5814j mo21596H5() {
        return (C5814j) this.viewModel.getValue();
    }

    @Override // sj.AbstractC21559d, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle savedInstanceState) {
        String string;
        super.mo9592i3(savedInstanceState);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 == null || (string = bundleM9588h2.getString("restore_url")) == null) {
            string = "";
        }
        mo21596H5().m23408d0(string);
        m23388W5();
    }
}
