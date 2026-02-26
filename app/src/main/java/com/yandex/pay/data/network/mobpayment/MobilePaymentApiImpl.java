package com.yandex.pay.data.network.mobpayment;

import com.yandex.pay.core.network.models.environment.Environment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import l70.InterfaceC18884a;
import okhttp3.C19769x;
import z70.AbstractC23349a;

/* loaded from: classes4.dex */
public final class MobilePaymentApiImpl extends AbstractC23349a {

    /* renamed from: e */
    public final Environment f40927e;

    /* renamed from: f */
    public final String f40928f;

    /* renamed from: com.yandex.pay.data.network.mobpayment.MobilePaymentApiImpl$a */
    public /* synthetic */ class C13717a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40929a;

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
            f40929a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobilePaymentApiImpl(Environment environment, InterfaceC18884a serializer, C19769x client) {
        String url;
        super(serializer, client);
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(client, "client");
        this.f40927e = environment;
        int i11 = C13717a.f40929a[environment.ordinal()];
        if (i11 == 1) {
            url = BaseUrl.MOBPAYMENT_DEV_URL.getUrl();
        } else {
            if (i11 != 2 && i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            url = BaseUrl.MOBPAYMENT_PROD_URL.getUrl();
        }
        this.f40928f = url;
    }

    @Override // z70.AbstractC23349a
    /* renamed from: h */
    public String mo48780h() {
        return this.f40928f;
    }

    /* renamed from: m */
    public final Object m48781m(String str, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new MobilePaymentApiImpl$getRedirectionConfig$2(str, this, null), continuation);
    }
}
