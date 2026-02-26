package com.aliexpress.aer.core.redirect;

import android.os.Bundle;
import by.kirich1409.viewbindingdelegate.AbstractC3465b;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p647uh.C22244a;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/NetworkRedirectActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Luh/a;", "D", "Lby/kirich1409/viewbindingdelegate/f;", "h2", "()Luh/a;", "binding", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNetworkRedirectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRedirectActivity.kt\ncom/aliexpress/aer/core/redirect/NetworkRedirectActivity\n+ 2 ActivityViewBindings.kt\nby/kirich1409/viewbindingdelegate/ActivityViewBindings\n*L\n1#1,24:1\n44#2,3:25\n*S KotlinDebug\n*F\n+ 1 NetworkRedirectActivity.kt\ncom/aliexpress/aer/core/redirect/NetworkRedirectActivity\n*L\n11#1:25,3\n*E\n"})
/* loaded from: classes.dex */
public final class NetworkRedirectActivity extends CoreActivity {

    /* renamed from: E */
    public static final /* synthetic */ KProperty[] f18156E = {Reflection.property1(new PropertyReference1Impl(NetworkRedirectActivity.class, "binding", "getBinding()Lcom/aliexpress/aer/core/redirect/databinding/NetworkRedirectActivityBinding;", 0))};

    /* renamed from: D, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    public NetworkRedirectActivity() {
        super(AbstractC5261p.f18197a);
        this.binding = AbstractC3465b.m15362a(this, new Function1<NetworkRedirectActivity, C22244a>() { // from class: com.aliexpress.aer.core.redirect.NetworkRedirectActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22244a invoke(@NotNull NetworkRedirectActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C22244a.m70884a(AbstractC15050a.m52595a(activity));
            }
        });
    }

    /* renamed from: h2 */
    public final C22244a m21363h2() {
        return (C22244a) this.binding.getValue(this, f18156E[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            NavigationTracer.m21113k(this);
            m9661l1().m9794r().m10017b(m21363h2().f65963b.getId(), NetworkRedirectFragment.INSTANCE.m21388a(getIntent().getData())).mo9919h();
        }
    }
}
