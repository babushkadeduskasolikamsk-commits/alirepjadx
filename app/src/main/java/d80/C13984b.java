package d80;

import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdDto;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: d80.b */
/* loaded from: classes4.dex */
public final class C13984b extends AbstractC15054b {

    /* renamed from: b */
    public final CreateRedirectIdDto f41475b;

    /* renamed from: c */
    public final String f41476c;

    /* renamed from: d */
    public final RestMethod f41477d;

    /* renamed from: e */
    public final String f41478e;

    /* renamed from: f */
    public final InterfaceC15055c f41479f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13984b(CreateRedirectIdDto redirectIdRequestDto) {
        super(new Function1() { // from class: d80.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13984b.m49521h((AbstractC15054b.a) obj);
            }
        });
        Intrinsics.checkNotNullParameter(redirectIdRequestDto, "redirectIdRequestDto");
        this.f41475b = redirectIdRequestDto;
        this.f41476c = "redirect_id";
        this.f41477d = RestMethod.POST;
        this.f41478e = "api/v1/orders/by-payment-url/redirect";
        this.f41479f = InterfaceC15055c.b.f44579a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public static final Unit m49521h(AbstractC15054b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.m52602a(false);
        return Unit.INSTANCE;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f41477d;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f41479f;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f41476c;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f41478e;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: f */
    public JsonObject mo49522f() {
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        CreateRedirectIdDto createRedirectIdDto = this.f41475b;
        aVar.mo65355a();
        return AbstractC22454i.m71709l(aVar.m71658e(CreateRedirectIdDto.INSTANCE.serializer(), createRedirectIdDto));
    }
}
