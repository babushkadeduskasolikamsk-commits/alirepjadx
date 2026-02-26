package p80;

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
import q80.C20401a;
import x80.AbstractC22945g;

/* renamed from: p80.a */
/* loaded from: classes4.dex */
public final class C20104a extends AbstractC19602a {

    /* renamed from: b */
    public final C20401a f59012b;

    /* renamed from: c */
    public final List f59013c;

    /* renamed from: d */
    public final String f59014d;

    public C20104a(C20401a amHostInfo, List availablePackagesNames, String clientId) {
        Intrinsics.checkNotNullParameter(amHostInfo, "amHostInfo");
        Intrinsics.checkNotNullParameter(availablePackagesNames, "availablePackagesNames");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        this.f59012b = amHostInfo;
        this.f59013c = availablePackagesNames;
        this.f59014d = clientId;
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
        C13771i c13771i = C13771i.f41056a;
        String strM48979a = c13771i.m48979a(c13771i.m48980b(this.f59014d, paymentUrlFlowData, interfaceC13752iM49002b), interfaceC13752iM49002b);
        Intent intentM72309a = AbstractC13751h.m48907a(interfaceC13752iM49002b).mo60735e().m72309a(paymentUrlFlowData, SetsKt.emptySet());
        Intent intent = new Intent(context, (Class<?>) ChromeTabPaymentActivity.class);
        intent.putExtras(intentM72309a);
        intent.putExtra("browser_package_name", this.f59012b.m65309a());
        intent.putExtra("payment_data", paymentUrlFlowData);
        intent.putExtra("payment_url", strM48979a);
        intent.putExtra("short_url", paymentUrl);
        intent.putExtra("env_key", interfaceC13752iM49002b.mo48903a().m48989a().name());
        return intent;
    }

    @Override // o80.AbstractC19602a
    /* renamed from: b */
    public AbstractC19579b mo62607b() {
        return new AbstractC22945g.a(this.f59012b.m65309a(), this.f59013c);
    }
}
