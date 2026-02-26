package m80;

import com.yandex.pay.C13777n;
import com.yandex.pay.InternalSessionDependencies;
import com.yandex.pay.PayContractEventsReporter;
import com.yandex.pay.PaymentSessionKey;
import com.yandex.pay.base.core.models.config.BaseConfig;
import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase;
import e80.InterfaceC14184a;
import j80.InterfaceC17448a;
import w80.C22709a;

/* renamed from: m80.a */
/* loaded from: classes4.dex */
public interface InterfaceC19056a {

    /* renamed from: m80.a$a */
    public interface a {
        /* renamed from: a */
        InterfaceC19056a mo60728a(PaymentSessionKey paymentSessionKey, BaseConfig baseConfig, InternalSessionDependencies internalSessionDependencies);
    }

    /* renamed from: a */
    C13777n mo60731a();

    /* renamed from: b */
    InterfaceC17448a.a mo60732b();

    /* renamed from: c */
    Metrica mo60733c();

    /* renamed from: d */
    InterfaceC14184a mo60734d();

    /* renamed from: e */
    C22709a mo60735e();

    /* renamed from: f */
    UpgradeAndSavePersonalizationTokenUseCase.InterfaceC13741a mo60736f();

    /* renamed from: g */
    PayContractEventsReporter mo60737g();
}
