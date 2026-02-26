package pd0;

import android.app.Activity;
import android.os.Bundle;
import androidx.view.ComponentActivity;
import androidx.view.result.InterfaceC0464a;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: pd0.k */
/* loaded from: classes6.dex */
public final class C20162k extends AbstractC20154c {

    /* renamed from: a */
    public final String f59123a;

    /* renamed from: b */
    public final AbstractC17618a f59124b;

    /* renamed from: c */
    public final C20160i f59125c;

    /* renamed from: d */
    public final C20159h f59126d;

    public C20162k(String key, AbstractC17618a contract, C20160i launcherHolder, C20159h callbackHolder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(launcherHolder, "launcherHolder");
        Intrinsics.checkNotNullParameter(callbackHolder, "callbackHolder");
        this.f59123a = key;
        this.f59124b = contract;
        this.f59125c = launcherHolder;
        this.f59126d = callbackHolder;
    }

    /* renamed from: a */
    public final boolean m64614a(Bundle bundle) {
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(AbstractC20156e.m64601c(this.f59123a), 0)) : null;
        return numValueOf != null && numValueOf.intValue() == this.f59126d.m64610b();
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof ComponentActivity) && m64614a(bundle)) {
            InterfaceC0464a interfaceC0464aM64609a = this.f59126d.m64609a();
            if (interfaceC0464aM64609a == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            this.f59125c.m64613b(((ComponentActivity) activity).mo1154x().m1239j(this.f59123a, this.f59124b, interfaceC0464aM64609a));
        }
    }
}
