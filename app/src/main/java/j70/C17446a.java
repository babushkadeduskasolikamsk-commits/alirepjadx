package j70;

import com.yandex.pay.core.network.common.RestMethod;
import h70.AbstractC15054b;
import h70.InterfaceC15055c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j70.a */
/* loaded from: classes4.dex */
public final class C17446a extends AbstractC15054b {

    /* renamed from: b */
    public final String f50462b;

    /* renamed from: c */
    public final RestMethod f50463c;

    /* renamed from: d */
    public final String f50464d;

    /* renamed from: e */
    public final InterfaceC15055c f50465e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17446a(String merchantId, Function1 configure) {
        super(configure);
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(configure, "configure");
        this.f50462b = "public_data";
        this.f50463c = RestMethod.GET;
        this.f50464d = "api/v1/merchants/" + merchantId + "/public_data";
        this.f50465e = InterfaceC15055c.b.f44579a;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: b */
    public RestMethod mo15058b() {
        return this.f50463c;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: c */
    public InterfaceC15055c mo15059c() {
        return this.f50465e;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: d */
    public String mo15060d() {
        return this.f50462b;
    }

    @Override // h70.AbstractC15054b
    /* renamed from: e */
    public String mo15061e() {
        return this.f50464d;
    }
}
