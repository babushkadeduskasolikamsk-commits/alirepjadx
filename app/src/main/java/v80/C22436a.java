package v80;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.yandex.pay.AbstractC13751h;
import com.yandex.pay.C13778o;
import com.yandex.pay.C13781r;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o80.AbstractC19602a;
import w80.C22709a;
import w80.C22711c;
import x80.AbstractC22945g;

/* renamed from: v80.a */
/* loaded from: classes4.dex */
public final class C22436a extends AbstractC19602a {

    /* renamed from: b */
    public final C22711c f66666b;

    /* renamed from: c */
    public final List f66667c;

    /* renamed from: d */
    public final Set f66668d;

    public C22436a(C22711c payHost, List availablePackagesNames, Set requiredFeatureFlags) {
        Intrinsics.checkNotNullParameter(payHost, "payHost");
        Intrinsics.checkNotNullParameter(availablePackagesNames, "availablePackagesNames");
        Intrinsics.checkNotNullParameter(requiredFeatureFlags, "requiredFeatureFlags");
        this.f66666b = payHost;
        this.f66667c = availablePackagesNames;
        this.f66668d = requiredFeatureFlags;
    }

    @Override // o80.AbstractC19602a
    /* renamed from: a */
    public Intent mo62606a(Context context, C13781r yPayContractParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yPayContractParams, "yPayContractParams");
        C22709a c22709aMo60735e = AbstractC13751h.m48908b(yPayContractParams.m49002b()).m48906d().mo60735e();
        Intent intentM72314b = this.f66666b.m72314b();
        intentM72314b.putExtras(c22709aMo60735e.m72309a(yPayContractParams.m49001a(), this.f66668d));
        intentM72314b.putExtra("client_models_version", "1.0.0");
        C13778o c13778o = C13778o.f41077a;
        intentM72314b.putExtra("theme_overlay", c13778o.m48993b().name());
        intentM72314b.putExtra("locale_overlay", c13778o.m48992a().name());
        Bundle bundle = new Bundle();
        bundle.putInt("android.activity.splashScreenStyle", 1);
        intentM72314b.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        return intentM72314b;
    }

    @Override // o80.AbstractC19602a
    /* renamed from: b */
    public AbstractC19579b mo62607b() {
        return new AbstractC22945g.e(this.f66666b.m72313a(), this.f66667c);
    }
}
