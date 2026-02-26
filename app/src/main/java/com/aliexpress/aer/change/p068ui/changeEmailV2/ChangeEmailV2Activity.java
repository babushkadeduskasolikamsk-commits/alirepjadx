package com.aliexpress.aer.change.p068ui.changeEmailV2;

import ae.AbstractC0201r;
import ae.C0185b;
import ae.InterfaceC0184a;
import android.app.Activity;
import android.os.Bundle;
import androidx.view.AbstractC0472t;
import androidx.view.AbstractC0474v;
import androidx.view.OnBackPressedDispatcher;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.change.p068ui.changeEmailV2.ChangeEmailV2Activity;
import com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Config;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.service.nav.Nav;
import ee.C14225b;
import ee.InterfaceC14224a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import li.InterfaceC18927a;
import li.InterfaceC18928b;
import p057ce.C3670e;
import p712wk.C22779g;
import p741xd.AbstractC22971a;
import p741xd.AbstractC22972b;
import p741xd.AbstractC22973c;
import p748xk.C23016g;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\f\u0010\u0005R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/aer/change/ui/changeEmailV2/ChangeEmailV2Activity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lli/a;", "Lli/b;", "<init>", "()V", "", "o2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lae/a;", "F", "Lae/a;", "changeComponent", "Lee/a;", "G", "Lee/a;", "navigator", "Landroid/app/Activity;", "H", "Landroid/app/Activity;", "P1", "()Landroid/app/Activity;", "activity", "", "I", "V0", "()I", "fragmentContainerId", "module-change_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class ChangeEmailV2Activity extends LocaleActivity implements InterfaceC18927a, InterfaceC18928b {

    /* renamed from: F, reason: from kotlin metadata */
    public InterfaceC0184a changeComponent;

    /* renamed from: G, reason: from kotlin metadata */
    public final InterfaceC14224a navigator;

    /* renamed from: H, reason: from kotlin metadata */
    public final Activity activity;

    /* renamed from: I, reason: from kotlin metadata */
    public final int fragmentContainerId;

    public ChangeEmailV2Activity() {
        super(AbstractC22972b.f68188b);
        this.navigator = new C14225b(this, this);
        this.activity = this;
        this.fragmentContainerId = AbstractC22971a.f68175j;
    }

    /* renamed from: o2 */
    private final void m19505o2() {
        OnBackPressedDispatcher onBackPressedDispatcherMo1132N0 = mo1132N0();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcherMo1132N0, "<get-onBackPressedDispatcher>(...)");
        AbstractC0474v.m1274b(onBackPressedDispatcherMo1132N0, this, false, new Function1() { // from class: ge.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChangeEmailV2Activity.m19506p2(this.f43801a, (AbstractC0472t) obj);
            }
        }, 2, null);
    }

    /* renamed from: p2 */
    public static final Unit m19506p2(ChangeEmailV2Activity changeEmailV2Activity, AbstractC0472t addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (changeEmailV2Activity.m9661l1().m9817z0() > 1) {
            changeEmailV2Activity.m9661l1().m9772i1();
        } else {
            if (changeEmailV2Activity.isTaskRoot()) {
                Nav.m30740h(changeEmailV2Activity).m30750D("https://m.aliexpress.com/home.htm");
            }
            changeEmailV2Activity.finish();
        }
        return Unit.INSTANCE;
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

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m19505o2();
        InterfaceC0184a interfaceC0184aM650a = AbstractC0201r.m649a().m651b(new C0185b(this)).m650a();
        this.changeComponent = interfaceC0184aM650a;
        C23016g c23016g = C23016g.f68317b;
        InterfaceC0184a interfaceC0184a = null;
        if (interfaceC0184aM650a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeComponent");
            interfaceC0184aM650a = null;
        }
        c23016g.m72903b(interfaceC0184aM650a);
        C22779g c22779g = C22779g.f67637b;
        InterfaceC0184a interfaceC0184a2 = this.changeComponent;
        if (interfaceC0184a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeComponent");
            interfaceC0184a2 = null;
        }
        c22779g.m72434b(interfaceC0184a2);
        C3670e c3670e = C3670e.f12527b;
        InterfaceC0184a interfaceC0184a3 = this.changeComponent;
        if (interfaceC0184a3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("changeComponent");
        } else {
            interfaceC0184a = interfaceC0184a3;
        }
        c3670e.m15883b(interfaceC0184a);
        if (savedInstanceState == null) {
            String string = getString(AbstractC22973c.f68199c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.navigator.mo50280e(new ChooseVerificationMethodV2Config(string, InitVerifyConfigResponse.FlowType.EMAIL));
        }
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C23016g.f68317b.m72903b(null);
        C22779g.f67637b.m72434b(null);
        C3670e.f12527b.m15883b(null);
        super.onDestroy();
    }
}
