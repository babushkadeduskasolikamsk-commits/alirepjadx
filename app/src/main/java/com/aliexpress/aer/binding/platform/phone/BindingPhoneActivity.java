package com.aliexpress.aer.binding.platform.phone;

import android.app.Activity;
import android.os.Bundle;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC0474v;
import androidx.view.OnBackPressedDispatcher;
import com.aliexpress.aer.binding.platform.phone.BindingPhoneActivity;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p040bl.InterfaceC3420i;
import p040bl.InterfaceC3421j;
import p388ld.InterfaceC18913a;
import p430nd.InterfaceC19428a;
import p430nd.InterfaceC19429b;
import p644ud.C22207b;
import tk.AbstractC21887d;
import tk.AbstractC21888e;

@Metadata(m57990d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/binding/platform/phone/BindingPhoneActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lli/b;", "Lli/a;", "Lbl/j;", "Lnd/b;", "<init>", "()V", "", "o2", "Lbl/i;", "H", "()Lbl/i;", "Lnd/a;", "X", "()Lnd/a;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "F", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "", "G", "I", "V0", "()I", "fragmentContainerId", "Lld/a;", "Lld/a;", "navigator", "module-binding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class BindingPhoneActivity extends LocaleActivity implements InterfaceC18928b, InterfaceC18927a, InterfaceC3421j, InterfaceC19429b {

    /* renamed from: F, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: G, reason: from kotlin metadata */
    public final int fragmentContainerId;

    /* renamed from: H, reason: from kotlin metadata */
    public final InterfaceC18913a navigator;

    public BindingPhoneActivity() {
        super(AbstractC21888e.f65138i);
        this.activity = this;
        this.fragmentContainerId = AbstractC21887d.f65120q;
        this.navigator = new C22207b(this, this);
    }

    /* renamed from: o2 */
    private final void m19390o2() {
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = mo1132N0();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcherMo1132N0, "<get-onBackPressedDispatcher>(...)");
        AbstractC0474v.m1274b(onBackPressedDispatcherMo1132N0, this, false, new Function1() { // from class: ud.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BindingPhoneActivity.m19391p2(this.f65902a, (AbstractC0472t) obj);
            }
        }, 2, null);
    }

    /* renamed from: p2 */
    public static final Unit m19391p2(BindingPhoneActivity bindingPhoneActivity, AbstractC0472t addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (bindingPhoneActivity.m9661l1().m9817z0() > 1) {
            bindingPhoneActivity.m9661l1().m9772i1();
        } else {
            if (bindingPhoneActivity.isTaskRoot()) {
                Nav.m30740h(bindingPhoneActivity).m30750D("aliexpress://home");
            }
            bindingPhoneActivity.finish();
        }
        return Unit.INSTANCE;
    }

    @Override // p040bl.InterfaceC3421j
    /* renamed from: H */
    public InterfaceC3420i mo15277H() {
        return this.navigator;
    }

    @Override // li.InterfaceC18927a
    /* renamed from: P1, reason: from getter */
    public Activity getActivity() {
        return this.activity;
    }

    @Override // li.InterfaceC18928b
    /* renamed from: V0, reason: from getter */
    public int getFragmentContainerId() {
        return this.fragmentContainerId;
    }

    @Override // p430nd.InterfaceC19429b
    /* renamed from: X */
    public InterfaceC19428a mo19380X() {
        return this.navigator;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m19390o2();
        if (savedInstanceState == null) {
            this.navigator.mo60813r();
        }
    }
}
