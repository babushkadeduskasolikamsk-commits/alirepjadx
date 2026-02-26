package com.aliexpress.aer.login.p077ui.login;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.FragmentActivity;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import kotlin.Lazy;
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
import p493pi.C20224v;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import sj.C21572q;

@Metadata(m57990d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/login/NeedJvRegistrationBottomSheetFragment;", "Lsj/q;", "<init>", "()V", "", "K5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lik/b;", "Z0", "Lkotlin/Lazy;", "J5", "()Lik/b;", "navigator", "Lpi/v;", "a1", "Lby/kirich1409/viewbindingdelegate/f;", "I5", "()Lpi/v;", "binding", "b1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNeedJvRegistrationBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NeedJvRegistrationBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/login/NeedJvRegistrationBottomSheetFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,36:1\n85#2,3:37\n70#2:40\n92#2:41\n70#2:42\n*S KotlinDebug\n*F\n+ 1 NeedJvRegistrationBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/login/NeedJvRegistrationBottomSheetFragment\n*L\n15#1:37,3\n15#1:40\n15#1:41\n15#1:42\n*E\n"})
/* loaded from: classes4.dex */
public final class NeedJvRegistrationBottomSheetFragment extends C21572q {

    /* renamed from: Z0, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: a1, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: c1 */
    public static final /* synthetic */ KProperty[] f19930c1 = {Reflection.property1(new PropertyReference1Impl(NeedJvRegistrationBottomSheetFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginNeedJvRegistrationPopupBinding;", 0))};

    /* renamed from: b1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.login.NeedJvRegistrationBottomSheetFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final NeedJvRegistrationBottomSheetFragment m23487a() {
            return new NeedJvRegistrationBottomSheetFragment();
        }

        public Companion() {
        }
    }

    public NeedJvRegistrationBottomSheetFragment() {
        super(Integer.valueOf(AbstractC23181c.f69025z), false, 2, null);
        this.navigator = AbstractC15412g.m53514c(new Function0() { // from class: com.aliexpress.aer.login.ui.login.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NeedJvRegistrationBottomSheetFragment.m23485M5(this.f19960a);
            }
        });
        final int i11 = AbstractC23180b.f68920d1;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C20224v>() { // from class: com.aliexpress.aer.login.ui.login.NeedJvRegistrationBottomSheetFragment$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20224v invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20224v.m64746a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
    }

    /* renamed from: J5 */
    private final C15407b m23482J5() {
        return (C15407b) this.navigator.getValue();
    }

    /* renamed from: K5 */
    private final void m23483K5() {
        m23486I5().f59461b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.login.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NeedJvRegistrationBottomSheetFragment.m23484L5(this.f19961a, view);
            }
        });
    }

    /* renamed from: L5 */
    public static final void m23484L5(NeedJvRegistrationBottomSheetFragment needJvRegistrationBottomSheetFragment, View view) {
        needJvRegistrationBottomSheetFragment.mo9956Q4();
        needJvRegistrationBottomSheetFragment.m23482J5().mo53479A();
    }

    /* renamed from: M5 */
    public static final FragmentActivity m23485M5(NeedJvRegistrationBottomSheetFragment needJvRegistrationBottomSheetFragment) {
        FragmentActivity fragmentActivityM9613p4 = needJvRegistrationBottomSheetFragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: I5 */
    public final C20224v m23486I5() {
        return (C20224v) this.binding.getValue(this, f19930c1[0]);
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m23483K5();
    }
}
