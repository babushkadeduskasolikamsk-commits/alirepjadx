package k70;

import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.core.network.models.UpgradeTokenRequestDto;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import va0.AbstractC22443a;
import va0.AbstractC22454i;

/* renamed from: k70.a */
/* loaded from: classes4.dex */
public final class C17696a extends AbstractC15054b {

    /* renamed from: b */
    public final UpgradeTokenRequestDto f52540b;

    /* renamed from: c */
    public final String f52541c;

    /* renamed from: d */
    public final String f52542d;

    /* renamed from: e */
    public final RestMethod f52543e;

    /* renamed from: f */
    public final InterfaceC15055c f52544f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17696a(UpgradeTokenRequestDto upgradeTokenRequestDto, Function1 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(upgradeTokenRequestDto, "upgradeTokenRequestDto");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.f52540b = upgradeTokenRequestDto;
        this.f52541c = "exchange-user-token";
        this.f52542d = "api/v1/exchange-user-token";
        this.f52543e = RestMethod.POST;
        this.f52544f = InterfaceC15055c.a.f44578a;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f52543e;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f52544f;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f52541c;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f52542d;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: f */
    public JsonObject mo49522f() {
        AbstractC22443a.a aVar = AbstractC22443a.f66721d;
        UpgradeTokenRequestDto upgradeTokenRequestDto = this.f52540b;
        aVar.mo65355a();
        return AbstractC22454i.m71709l(aVar.m71658e(UpgradeTokenRequestDto.INSTANCE.serializer(), upgradeTokenRequestDto));
    }
}
