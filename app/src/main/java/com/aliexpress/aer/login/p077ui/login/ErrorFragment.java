package com.aliexpress.aer.login.p077ui.login;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.analytics.AbstractC4774e;
import com.aliexpress.aer.core.analytics.C4777h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p493pi.C20227y;
import p777yc.AbstractC23180b;
import p777yc.AbstractC23181c;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\u00188\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/login/ui/login/ErrorFragment;", "Lcom/aliexpress/aer/core/analytics/e;", "<init>", "()V", "", "k5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lpi/y;", "A0", "Lby/kirich1409/viewbindingdelegate/f;", "j5", "()Lpi/y;", "binding", "Lcom/aliexpress/aer/core/analytics/h;", "B0", "Lcom/aliexpress/aer/core/analytics/h;", "R4", "()Lcom/aliexpress/aer/core/analytics/h;", "analytics", "", "C0", "Ljava/lang/String;", "U4", "()Ljava/lang/String;", "localTrackerPageName", "D0", "a", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorFragment.kt\ncom/aliexpress/aer/login/ui/login/ErrorFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n1#1,36:1\n85#2,3:37\n70#2:40\n92#2:41\n70#2:42\n*S KotlinDebug\n*F\n+ 1 ErrorFragment.kt\ncom/aliexpress/aer/login/ui/login/ErrorFragment\n*L\n13#1:37,3\n13#1:40\n13#1:41\n13#1:42\n*E\n"})
/* loaded from: classes4.dex */
public final class ErrorFragment extends AbstractC4774e {

    /* renamed from: A0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: B0, reason: from kotlin metadata */
    public final C4777h analytics;

    /* renamed from: C0, reason: from kotlin metadata */
    public final String localTrackerPageName;

    /* renamed from: E0 */
    public static final /* synthetic */ KProperty[] f19908E0 = {Reflection.property1(new PropertyReference1Impl(ErrorFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/databinding/LoginWarningForceLogoutPopupBinding;", 0))};

    /* renamed from: D0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.login.ui.login.ErrorFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ErrorFragment m23431a() {
            return new ErrorFragment();
        }

        public Companion() {
        }
    }

    public ErrorFragment() {
        super(AbstractC23181c.f68989C);
        final int i11 = AbstractC23180b.f68856B0;
        this.binding = AbstractC3468e.m15365a(this, new Function1<ErrorFragment, C20227y>() { // from class: com.aliexpress.aer.login.ui.login.ErrorFragment$special$$inlined$viewBindingFragment$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C20227y invoke(@NotNull ErrorFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                View viewM9628u4 = fragment.m9628u4();
                Intrinsics.checkNotNullExpressionValue(viewM9628u4, "fragment.requireView()");
                View viewM7298w0 = ViewCompat.m7298w0(viewM9628u4, i11);
                Intrinsics.checkNotNullExpressionValue(viewM7298w0, "ViewCompat.requireViewById(this, id)");
                return C20227y.m64752a(viewM7298w0);
            }
        });
        this.analytics = new C4777h("ErrorScreen");
        this.localTrackerPageName = getAnalytics().m19967x();
    }

    /* renamed from: k5 */
    private final void m23428k5() {
        m23430j5().f59497b.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.login.ui.login.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ErrorFragment.m23429l5(this.f19940a, view);
            }
        });
    }

    /* renamed from: l5 */
    public static final void m23429l5(ErrorFragment errorFragment, View view) {
        errorFragment.m9613p4().finish();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m23428k5();
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: R4, reason: from getter */
    public C4777h getAnalytics() {
        return this.analytics;
    }

    @Override // com.aliexpress.aer.core.analytics.AbstractC4774e
    /* renamed from: U4, reason: from getter */
    public String getLocalTrackerPageName() {
        return this.localTrackerPageName;
    }

    /* renamed from: j5 */
    public final C20227y m23430j5() {
        return (C20227y) this.binding.getValue(this, f19908E0[0]);
    }
}
