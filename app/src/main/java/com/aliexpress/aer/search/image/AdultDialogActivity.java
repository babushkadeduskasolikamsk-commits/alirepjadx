package com.aliexpress.aer.search.image;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import by.kirich1409.viewbindingdelegate.AbstractC3465b;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.localization.LocaleActivity;
import java.util.function.Consumer;
import kn.C17801a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p315j$.util.function.Consumer$CC;

@Metadata(m57990d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m57991d2 = {"Lcom/aliexpress/aer/search/image/AdultDialogActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/search/image/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "z1", "d1", "", "enabled", "s2", "(Z)V", "Lkn/a;", "F", "Lby/kirich1409/viewbindingdelegate/f;", "p2", "()Lkn/a;", "binding", "module-aer-search-image_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAdultDialogActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdultDialogActivity.kt\ncom/aliexpress/aer/search/image/AdultDialogActivity\n+ 2 ActivityViewBindings.kt\nby/kirich1409/viewbindingdelegate/ActivityViewBindings\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,68:1\n44#2,3:69\n28#3,12:72\n*S KotlinDebug\n*F\n+ 1 AdultDialogActivity.kt\ncom/aliexpress/aer/search/image/AdultDialogActivity\n*L\n13#1:69,3\n18#1:72,12\n*E\n"})
/* loaded from: classes4.dex */
public final class AdultDialogActivity extends LocaleActivity implements InterfaceC7406c {

    /* renamed from: G */
    public static final /* synthetic */ KProperty[] f23047G = {Reflection.property1(new PropertyReference1Impl(AdultDialogActivity.class, "binding", "getBinding()Lcom/aliexpress/aer/search/image/databinding/AdultDialogActivityBinding;", 0))};

    /* renamed from: F, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    public AdultDialogActivity() {
        super(AbstractC7414f0.f23131a);
        this.binding = AbstractC3465b.m15362a(this, new Function1<AdultDialogActivity, C17801a>() { // from class: com.aliexpress.aer.search.image.AdultDialogActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C17801a invoke(@NotNull AdultDialogActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return C17801a.m57974a(AbstractC15050a.m52595a(activity));
            }
        });
    }

    /* renamed from: q2 */
    public static final void m28119q2(AdultDialogActivity adultDialogActivity, View view) {
        C7411e.f23098a.m28216d();
        adultDialogActivity.finish();
        adultDialogActivity.overridePendingTransition(0, 0);
    }

    /* renamed from: r2 */
    public static final void m28120r2(AdultDialogActivity adultDialogActivity, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        adultDialogActivity.m28123s2(bool.booleanValue());
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7406c
    /* renamed from: d1 */
    public void mo28121d1() {
        C7411e.f23098a.m28216d();
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C7411e.f23098a.m28216d();
        super.onBackPressed();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            FragmentManager fragmentManagerM9661l1 = m9661l1();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
            AbstractC2075o0 abstractC2075o0M9794r = fragmentManagerM9661l1.m9794r();
            abstractC2075o0M9794r.m10028u(true);
            abstractC2075o0M9794r.m10017b(AbstractC7412e0.f23116m, C7415g.INSTANCE.m28223a());
            abstractC2075o0M9794r.mo9919h();
        }
        m28122p2().f53124c.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.search.image.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AdultDialogActivity.m28119q2(this.f23076a, view);
            }
        });
        if (Build.VERSION.SDK_INT < 31) {
            m28123s2(false);
        } else {
            m28123s2(getWindowManager().isCrossWindowBlurEnabled());
            getWindowManager().addCrossWindowBlurEnabledListener(new Consumer() { // from class: com.aliexpress.aer.search.image.b
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void m56376n(Object obj) {
                    AdultDialogActivity.m28120r2(this.f23078a, (Boolean) obj);
                }

                public /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
    }

    /* renamed from: p2 */
    public final C17801a m28122p2() {
        return (C17801a) this.binding.getValue(this, f23047G[0]);
    }

    /* renamed from: s2 */
    public final void m28123s2(boolean enabled) {
        m28122p2().f53124c.setBackgroundColor(enabled ? 0 : Color.parseColor("#cccccc"));
    }

    @Override // com.aliexpress.aer.search.image.InterfaceC7406c
    /* renamed from: z1 */
    public void mo28124z1() {
        C7411e.f23098a.m28215c();
        finish();
        overridePendingTransition(0, 0);
    }
}
