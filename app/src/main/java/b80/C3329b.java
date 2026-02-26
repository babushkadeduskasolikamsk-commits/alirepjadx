package b80;

import com.yandex.pay.core.network.common.Header;
import com.yandex.pay.core.network.common.RestMethod;
import com.yandex.pay.core.network.models.environment.Environment;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: b80.b */
/* loaded from: classes4.dex */
public final class C3329b extends AbstractC15054b {

    /* renamed from: b */
    public final String f11824b;

    /* renamed from: c */
    public final Environment f11825c;

    /* renamed from: d */
    public final String f11826d;

    /* renamed from: e */
    public final String f11827e;

    /* renamed from: f */
    public final InterfaceC15055c f11828f;

    /* renamed from: g */
    public final RestMethod f11829g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3329b(String merchantId, Environment environment) {
        super(new Function1() { // from class: b80.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C3329b.m15056h((AbstractC15054b.a) obj);
            }
        });
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.f11824b = merchantId;
        this.f11825c = environment;
        this.f11826d = "get_redirection_config";
        this.f11827e = "pay/v1/public/redirections/android";
        this.f11828f = InterfaceC15055c.b.f44579a;
        this.f11829g = RestMethod.GET;
    }

    /* renamed from: h */
    public static final Unit m15056h(AbstractC15054b.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        aVar.m52602a(false);
        return Unit.INSTANCE;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: a */
    public Map mo15057a() {
        return MapsKt.mapOf(TuplesKt.m57998to(Header.MerchantId.getValue(), this.f11824b), TuplesKt.m57998to(Header.Environment.getValue(), this.f11825c.getEnvironmentValue()));
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f11829g;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f11828f;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f11826d;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f11827e;
    }
}
