package com.yandex.pay.data.network.pay;

import com.yandex.pay.core.network.models.UpgradeTokenRequestDto;
import com.yandex.pay.core.network.models.environment.Environment;
import com.yandex.pay.data.network.pay.models.redirect.CreateRedirectIdDto;
import com.yandex.pay.data.network.pay.models.redirect.PaymentUrlMetaInfoDto;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import l70.InterfaceC18884a;
import okhttp3.C19769x;
import z70.AbstractC23349a;

/* loaded from: classes4.dex */
public final class PayApi extends AbstractC23349a {

    /* renamed from: e */
    public final String f40948e;

    /* renamed from: com.yandex.pay.data.network.pay.PayApi$a */
    public /* synthetic */ class C13722a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40949a;

        static {
            int[] iArr = new int[Environment.values().length];
            try {
                iArr[Environment.DEV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Environment.SANDBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Environment.PROD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40949a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayApi(Environment env, InterfaceC18884a serializer, C19769x client) {
        String url;
        super(serializer, client);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(client, "client");
        int i11 = C13722a.f40949a[env.ordinal()];
        if (i11 == 1) {
            url = BaseUrl.PAY_DEV_URL.getUrl();
        } else if (i11 == 2) {
            url = BaseUrl.PAY_SANDBOX_URL.getUrl();
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            url = BaseUrl.PAY_PROD_URL.getUrl();
        }
        this.f40948e = url;
    }

    @Override // z70.AbstractC23349a
    /* renamed from: h */
    public String mo48780h() {
        return this.f40948e;
    }

    /* renamed from: l */
    public final Object m48805l(CreateRedirectIdDto createRedirectIdDto, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new PayApi$createRedirectId$2(createRedirectIdDto, this, null), continuation);
    }

    /* renamed from: m */
    public final Object m48806m(PaymentUrlMetaInfoDto paymentUrlMetaInfoDto, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new PayApi$getPaymentUrlMetaInfo$2(paymentUrlMetaInfoDto, this, null), continuation);
    }

    /* renamed from: n */
    public final Object m48807n(UpgradeTokenRequestDto upgradeTokenRequestDto, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new PayApi$upgradePersonalizationToken$2(upgradeTokenRequestDto, this, null), continuation);
    }
}
