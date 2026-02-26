package ve;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.presenter.AbstractC5176k;
import com.aliexpress.aer.core.navigation.presenter.C5138a;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import se.AbstractC21520b;

/* renamed from: ve.a */
/* loaded from: classes4.dex */
public final class C22491a extends AbstractC5176k {

    /* renamed from: c */
    public final String f66817c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22491a(InterfaceC5141d presenter, String deeplink) {
        super(presenter);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.f66817c = deeplink;
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: a */
    public void mo20992a(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, C5138a activityFactory) {
        Intrinsics.checkNotNullParameter(activityFactory, "activityFactory");
        if (fragment == null) {
            m71777q(activityFactory.m20988b());
        }
        m71778r(fragment);
        super.mo20992a(fragment, str, interfaceC5178m, activityFactory);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: b */
    public void mo20993b(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        m71778r(screen);
        super.mo20993b(screen, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: e */
    public void mo20996e(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 bottomSheetFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(bottomSheetFragmentBuilder, "bottomSheetFragmentBuilder");
        if (fragment == null) {
            m71777q(fragmentData);
        }
        m71778r(fragment);
        super.mo20996e(fragment, str, interfaceC5178m, fragmentData, bottomSheetFragmentBuilder);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: i */
    public void mo21000i(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, Bundle fragmentData, Function1 dialogFragmentBuilder) {
        Intrinsics.checkNotNullParameter(fragmentData, "fragmentData");
        Intrinsics.checkNotNullParameter(dialogFragmentBuilder, "dialogFragmentBuilder");
        if (fragment == null) {
            m71777q(fragmentData);
        }
        m71778r(fragment);
        super.mo21000i(fragment, str, interfaceC5178m, fragmentData, dialogFragmentBuilder);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: k */
    public void mo21002k(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        m71778r(screen);
        super.mo21002k(screen, str, interfaceC5178m);
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.AbstractC5176k, com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d
    /* renamed from: o */
    public void mo21006o(Fragment screen, String str, InterfaceC5178m interfaceC5178m) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        m71778r(screen);
        super.mo21006o(screen, str, interfaceC5178m);
    }

    /* renamed from: q */
    public final void m71777q(Bundle bundle) {
        AbstractC21520b.m69058c(bundle, this.f66817c);
    }

    /* renamed from: r */
    public final void m71778r(Fragment fragment) {
        if (fragment != null) {
            AbstractC21520b.m69059d(fragment, this.f66817c);
        }
    }
}
