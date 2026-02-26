package i70;

import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.core.network.models.MerchantDataDto;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import va0.AbstractC22454i;

/* renamed from: i70.a */
/* loaded from: classes4.dex */
public final class C15327a extends AbstractC15054b {

    /* renamed from: b */
    public final MerchantDataDto f45336b;

    /* renamed from: c */
    public final String f45337c;

    /* renamed from: d */
    public final RestMethod f45338d;

    /* renamed from: e */
    public final String f45339e;

    /* renamed from: f */
    public final InterfaceC15055c f45340f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15327a(MerchantDataDto merchantDataDto, Function1 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(merchantDataDto, "merchantDataDto");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.f45336b = merchantDataDto;
        this.f45337c = "button-cashback";
        this.f45338d = RestMethod.POST;
        this.f45339e = "api/v1/button-cashback";
        this.f45340f = InterfaceC15055c.a.f44578a;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f45338d;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f45340f;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f45337c;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f45339e;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: f */
    public JsonObject mo49522f() {
        return new JsonObject(MapsKt.mapOf(TuplesKt.m57998to("merchant", m53317g(this.f45336b))));
    }

    /* renamed from: g */
    public final JsonObject m53317g(MerchantDataDto merchantDataDto) {
        return new JsonObject(MapsKt.mapOf(TuplesKt.m57998to("id", AbstractC22454i.m71700c(merchantDataDto.getId())), TuplesKt.m57998to("name", AbstractC22454i.m71700c(merchantDataDto.getName())), TuplesKt.m57998to("url", AbstractC22454i.m71700c(merchantDataDto.getUrl()))));
    }
}
