package com.aliexpress.aer.change.p068ui.notAerAccount;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.change.p068ui.notAerAccount.NotAerAccountFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p741xd.AbstractC22972b;
import p812zd.C23394c;

@Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/notAerAccount/NotAerAccountFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lzd/c;", "t0", "Lby/kirich1409/viewbindingdelegate/f;", "N4", "()Lzd/c;", "binding", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNotAerAccountFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotAerAccountFragment.kt\ncom/aliexpress/aer/change/ui/notAerAccount/NotAerAccountFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,22:1\n68#2,3:23\n*S KotlinDebug\n*F\n+ 1 NotAerAccountFragment.kt\ncom/aliexpress/aer/change/ui/notAerAccount/NotAerAccountFragment\n*L\n12#1:23,3\n*E\n"})
/* loaded from: classes4.dex */
public final class NotAerAccountFragment extends Fragment {

    /* renamed from: u0 */
    public static final /* synthetic */ KProperty[] f16975u0 = {Reflection.property1(new PropertyReference1Impl(NotAerAccountFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/change/databinding/FragmentNotAerAccountBinding;", 0))};

    /* renamed from: t0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    public NotAerAccountFragment() {
        super(AbstractC22972b.f68194h);
        this.binding = AbstractC3468e.m15365a(this, new Function1<NotAerAccountFragment, C23394c>() { // from class: com.aliexpress.aer.change.ui.notAerAccount.NotAerAccountFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C23394c invoke(@NotNull NotAerAccountFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C23394c.m74042a(fragment.m9628u4());
            }
        });
    }

    /* renamed from: O4 */
    public static final void m19637O4(NotAerAccountFragment notAerAccountFragment, View view) {
        notAerAccountFragment.m9613p4().onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m19638N4().f69715b.setOnClickListener(new View.OnClickListener() { // from class: je.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                NotAerAccountFragment.m19637O4(this.f50572a, view2);
            }
        });
    }

    /* renamed from: N4 */
    public final C23394c m19638N4() {
        return (C23394c) this.binding.getValue(this, f16975u0[0]);
    }
}
