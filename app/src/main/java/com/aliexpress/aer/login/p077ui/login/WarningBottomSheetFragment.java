package com.aliexpress.aer.login.p077ui.login;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p493pi.C20227y;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;
import sj.C21572q;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/login/WarningBottomSheetFragment;", "Lsj/q;", "<init>", "()V", "", "I5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpi/y;", "Z0", "Lby/kirich1409/viewbindingdelegate/f;", "H5", "()Lpi/y;", "binding", "a1", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nWarningBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WarningBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/login/WarningBottomSheetFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,32:1\n85#2,3:33\n70#2:36\n92#2:37\n70#2:38\n*S KotlinDebug\n*F\n+ 1 WarningBottomSheetFragment.kt\ncom/aliexpress/aer/login/ui/login/WarningBottomSheetFragment\n*L\n12#1:33,3\n12#1:36\n12#1:37\n12#1:38\n*E\n"})
/* loaded from: classes4.dex */
public final class WarningBottomSheetFragment extends C21572q {

    /* renamed from: Z0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: b1 */
    public static final /* synthetic */ KProperty[] f19938b1 = {Reflection.property1(new PropertyReference1Impl(WarningBottomSheetFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginWarningForceLogoutPopupBinding;", 0))};

    /* renamed from: a1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.login.WarningBottomSheetFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final WarningBottomSheetFragment m23499a() {
            return new WarningBottomSheetFragment();
        }

        public Companion() {
        }
    }

    public WarningBottomSheetFragment() {
        super(Integer.valueOf(AbstractC23181c.f68989C), false, 2, null);
        final int i11 = AbstractC23180b.f68856B0;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C20227y>() { // from class: com.aliexpress.aer.login.ui.login.WarningBottomSheetFragment$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20227y invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C20227y.m64752a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
    }

    /* renamed from: H5 */
    private final C20227y m23496H5() {
        return (C20227y) this.binding.getValue(this, f19938b1[0]);
    }

    /* renamed from: I5 */
    private final void m23497I5() {
        m23496H5().f59497b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.login.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WarningBottomSheetFragment.m23498J5(this.f19964a, view);
            }
        });
    }

    /* renamed from: J5 */
    public static final void m23498J5(WarningBottomSheetFragment warningBottomSheetFragment, View view) {
        warningBottomSheetFragment.mo9956Q4();
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m23497I5();
    }
}
