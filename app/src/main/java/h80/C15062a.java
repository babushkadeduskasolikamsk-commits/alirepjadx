package h80;

import com.yandex.pay.AbstractC13751h;
import com.yandex.pay.C13440b;
import com.yandex.pay.C13748e;
import com.yandex.pay.C13750g;
import com.yandex.pay.C13779p;
import com.yandex.pay.InterfaceC13752i;
import com.yandex.pay.InternalSessionDependencies;
import com.yandex.pay.PaymentSessionKey;
import com.yandex.pay.YPayApiEnvironment;
import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.base.api.MerchantId;
import com.yandex.pay.base.api.MerchantName;
import com.yandex.pay.base.api.MerchantUrl;
import com.yandex.pay.base.core.models.config.BaseConfig;
import com.yandex.pay.core.network.models.environment.Environment;
import com.yandex.pay.data.config.BoltConfig;
import kotlin.jvm.internal.Intrinsics;
import m80.InterfaceC19056a;
import p315j$.util.concurrent.ConcurrentHashMap;
import x80.AbstractC22944f;

/* renamed from: h80.a */
/* loaded from: classes4.dex */
public final class C15062a {

    /* renamed from: a */
    public final InterfaceC19056a.a f44587a;

    /* renamed from: b */
    public final ConcurrentHashMap f44588b;

    public C15062a(InterfaceC19056a.a sessionComponentFactory) {
        Intrinsics.checkNotNullParameter(sessionComponentFactory, "sessionComponentFactory");
        this.f44587a = sessionComponentFactory;
        this.f44588b = new ConcurrentHashMap();
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC13752i m52611c(C15062a c15062a, PaymentSessionKey paymentSessionKey, C13779p c13779p, InternalSessionDependencies internalSessionDependencies, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            internalSessionDependencies = null;
        }
        return c15062a.m52613b(paymentSessionKey, c13779p, internalSessionDependencies);
    }

    /* renamed from: a */
    public final InterfaceC13752i m52612a(PaymentSessionKey paymentSessionKey, BaseConfig baseConfig, InternalSessionDependencies internalSessionDependencies) {
        ConcurrentHashMap concurrentHashMap = this.f44588b;
        Object obj = concurrentHashMap.get(paymentSessionKey);
        if (obj == null) {
            InterfaceC19056a interfaceC19056aMo60728a = this.f44587a.mo60728a(paymentSessionKey, baseConfig, internalSessionDependencies);
            interfaceC19056aMo60728a.mo60733c().mo48052d(new AbstractC22944f.a(false));
            C13750g c13750g = new C13750g(interfaceC19056aMo60728a);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(paymentSessionKey, c13750g);
            obj = objPutIfAbsent == null ? c13750g : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return (InterfaceC13752i) obj;
    }

    /* renamed from: b */
    public final InterfaceC13752i m52613b(PaymentSessionKey sessionKey, C13779p config, InternalSessionDependencies internalSessionDependencies) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(config, "config");
        return m52612a(sessionKey, m52617g(config), internalSessionDependencies);
    }

    /* renamed from: d */
    public final InterfaceC19056a m52614d(PaymentSessionKey sessionKey, BaseConfig config, InternalSessionDependencies internalSessionDependencies) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(config, "config");
        return AbstractC13751h.m48908b(m52612a(sessionKey, config, internalSessionDependencies)).m48906d();
    }

    /* renamed from: e */
    public final MerchantData m52615e(C13440b c13440b) {
        MerchantId merchantId = new MerchantId(c13440b.m47924a().m47970a());
        MerchantName merchantName = new MerchantName(c13440b.m47925b().m48769a());
        C13748e c13748eM47926c = c13440b.m47926c();
        return new MerchantData(merchantId, merchantName, c13748eM47926c != null ? new MerchantUrl(c13748eM47926c.m48899a()) : null);
    }

    /* renamed from: f */
    public final Environment m52616f(YPayApiEnvironment yPayApiEnvironment) {
        return yPayApiEnvironment == YPayApiEnvironment.SANDBOX ? Environment.SANDBOX : Environment.PROD;
    }

    /* renamed from: g */
    public final BoltConfig m52617g(C13779p c13779p) {
        return new BoltConfig(m52615e(c13779p.m48998b()), m52616f(c13779p.m48997a()));
    }
}
