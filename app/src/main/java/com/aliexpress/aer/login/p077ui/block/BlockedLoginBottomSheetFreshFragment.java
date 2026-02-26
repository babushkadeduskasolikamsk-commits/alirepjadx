package com.aliexpress.aer.login.p077ui.block;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.FragmentActivity;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
import p301ik.AbstractC15412g;
import p301ik.C15407b;
import p493pi.C20202c;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import sj.C21572q;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFreshFragment;", "Lsj/q;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpi/c;", "Z0", "Lby/kirich1409/viewbindingdelegate/f;", "J5", "()Lpi/c;", "binding", "Lik/b;", "a1", "Lkotlin/Lazy;", "K5", "()Lik/b;", "navigator", "", "b1", "L5", "()Ljava/lang/String;", "restoreUrl", "c1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBlockedLoginBottomSheetFreshFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BlockedLoginBottomSheetFreshFragment.kt\ncom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFreshFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,46:1\n85#2,3:47\n70#2:50\n92#2:51\n70#2:52\n*S KotlinDebug\n*F\n+ 1 BlockedLoginBottomSheetFreshFragment.kt\ncom/aliexpress/aer/login/ui/block/BlockedLoginBottomSheetFreshFragment\n*L\n13#1:47,3\n13#1:50\n13#1:51\n13#1:52\n*E\n"})
/* loaded from: classes4.dex */
public final class BlockedLoginBottomSheetFreshFragment extends C21572q {

    /* renamed from: Z0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: b1, reason: from kotlin metadata */
    public final Lazy restoreUrl;

    /* renamed from: d1 */
    public static final /* synthetic */ KProperty[] f19874d1 = {Reflection.property1(new PropertyReference1Impl(BlockedLoginBottomSheetFreshFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginBlockedFreshPopupBinding;", 0))};

    /* renamed from: c1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFreshFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final BlockedLoginBottomSheetFreshFragment m23404a(String restoreUrl) {
            Intrinsics.checkNotNullParameter(restoreUrl, "restoreUrl");
            BlockedLoginBottomSheetFreshFragment blockedLoginBottomSheetFreshFragment = new BlockedLoginBottomSheetFreshFragment();
            Bundle bundle = new Bundle();
            bundle.putString("restore_url", restoreUrl);
            blockedLoginBottomSheetFreshFragment.m9642z4(bundle);
            return blockedLoginBottomSheetFreshFragment;
        }

        public Companion() {
        }
    }

    public BlockedLoginBottomSheetFreshFragment() {
        super(Integer.valueOf(AbstractC23181c.f69005f), false, 2, null);
        final int i11 = AbstractC23180b.f68920d1;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C20202c>() { // from class: com.aliexpress.aer.login.ui.block.BlockedLoginBottomSheetFreshFragment$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20202c invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20202c.m64702a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.block.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedLoginBottomSheetFreshFragment.m23399M5(this.f19881a);
            }
        });
        this.restoreUrl = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.ui.block.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedLoginBottomSheetFreshFragment.m23401O5(this.f19882a);
            }
        });
    }

    /* renamed from: K5 */
    private final C15407b m23398K5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: M5 */
    public static final FragmentActivity m23399M5(BlockedLoginBottomSheetFreshFragment blockedLoginBottomSheetFreshFragment) {
        FragmentActivity fragmentActivityM9613p4 = blockedLoginBottomSheetFreshFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: N5 */
    public static final void m23400N5(BlockedLoginBottomSheetFreshFragment blockedLoginBottomSheetFreshFragment, View view) {
        blockedLoginBottomSheetFreshFragment.mo9956Q4();
        blockedLoginBottomSheetFreshFragment.m23398K5().mo53493k(blockedLoginBottomSheetFreshFragment.m23403L5());
    }

    /* renamed from: O5 */
    public static final String m23401O5(BlockedLoginBottomSheetFreshFragment blockedLoginBottomSheetFreshFragment) {
        String string;
        Bundle bundleM9588h2 = blockedLoginBottomSheetFreshFragment.m9588h2();
        return (bundleM9588h2 == null || (string = bundleM9588h2.getString("restore_url")) == null) ? "" : string;
    }

    /* renamed from: J5 */
    public final C20202c m23402J5() {
        return (C20202c) this.binding.getValue(this, f19874d1[0]);
    }

    /* renamed from: L5 */
    public final String m23403L5() {
        return (String) this.restoreUrl.getValue();
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m23402J5().f59205b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.block.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BlockedLoginBottomSheetFreshFragment.m23400N5(this.f19883a, view2);
            }
        });
    }
}
