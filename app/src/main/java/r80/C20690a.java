package r80;

import android.content.Context;
import android.content.Intent;
import com.yandex.pay.AbstractC13751h;
import com.yandex.pay.C13781r;
import com.yandex.pay.InterfaceC13752i;
import com.yandex.pay.PaymentData;
import com.yandex.pay.internal.strategy.chrome.presentation.C13771i;
import com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity;
import com.yandex.pay.internal.strategy.error.presentation.ErrorResultActivity;
import java.util.List;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import o80.AbstractC19602a;
import x80.AbstractC22945g;

/* renamed from: r80.a */
/* loaded from: classes4.dex */
public final class C20690a extends AbstractC19602a {

    /* renamed from: b */
    public final String f60891b;

    /* renamed from: c */
    public final List f60892c;

    /* renamed from: d */
    public final String f60893d;

    public C20690a(String packageName, List availablePackagesNames, String clientId) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(availablePackagesNames, "availablePackagesNames");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.f60891b = packageName;
        this.f60892c = availablePackagesNames;
        this.f60893d = clientId;
    }

    @Override // o80.AbstractC19602a
    /* renamed from: a */
    public Intent mo62606a(Context context, C13781r yPayContractParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(yPayContractParams, "yPayContractParams");
        PaymentData paymentDataM49001a = yPayContractParams.m49001a();
        PaymentData.PaymentUrlFlowData paymentUrlFlowData = paymentDataM49001a instanceof PaymentData.PaymentUrlFlowData ? (PaymentData.PaymentUrlFlowData) paymentDataM49001a : null;
        if (paymentUrlFlowData == null) {
            return new Intent(context, (Class<?>) ErrorResultActivity.class);
        }
        InterfaceC13752i interfaceC13752iM49002b = yPayContractParams.m49002b();
        String paymentUrl = paymentUrlFlowData.getPaymentUrl();
        String strM48980b = C13771i.f41056a.m48980b(this.f60893d, paymentUrlFlowData, interfaceC13752iM49002b);
        Intent intentM72309a = AbstractC13751h.m48907a(interfaceC13752iM49002b).mo60735e().m72309a(paymentUrlFlowData, SetsKt.emptySet());
        Intent intent = new Intent(context, (Class<?>) ChromeTabPaymentActivity.class);
        intent.putExtras(intentM72309a);
        intent.putExtra("browser_package_name", this.f60891b);
        intent.putExtra("payment_data", paymentUrlFlowData);
        intent.putExtra("payment_url", strM48980b);
        intent.putExtra("short_url", paymentUrl);
        intent.putExtra("env_key", interfaceC13752iM49002b.mo48903a().m48989a().name());
        return intent;
    }

    @Override // o80.AbstractC19602a
    /* renamed from: b */
    public AbstractC19579b mo62607b() {
        return new AbstractC22945g.b(this.f60891b, this.f60892c);
    }
}
