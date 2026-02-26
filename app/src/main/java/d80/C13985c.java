package d80;

import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoDto;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: d80.c */
/* loaded from: classes4.dex */
public final class C13985c extends AbstractC15054b {

    /* renamed from: b */
    public final PaymentUrlMetaInfoDto f41480b;

    /* renamed from: c */
    public final String f41481c;

    /* renamed from: d */
    public final RestMethod f41482d;

    /* renamed from: e */
    public final String f41483e;

    /* renamed from: f */
    public final InterfaceC15055c f41484f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13985c(PaymentUrlMetaInfoDto paymentUrlRequestDto) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(paymentUrlRequestDto, "paymentUrlRequestDto");
        this.f41480b = paymentUrlRequestDto;
        this.f41481c = "payment_url_info_meta";
        this.f41482d = RestMethod.GET;
        this.f41483e = "api/v1/orders/meta/by-payment-url";
        this.f41484f = InterfaceC15055c.b.f44579a;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f41482d;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f41484f;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f41481c;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f41483e;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: f */
    public JsonObject mo49522f() {
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        PaymentUrlMetaInfoDto paymentUrlMetaInfoDto = this.f41480b;
        aVar.mo65355a();
        return AbstractC22454i.m71709l(aVar.m71658e(PaymentUrlMetaInfoDto.INSTANCE.serializer(), paymentUrlMetaInfoDto));
    }
}
