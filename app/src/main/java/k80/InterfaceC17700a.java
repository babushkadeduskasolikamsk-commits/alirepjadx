package k80;

import a80.C0151a;
import com.yandex.pay.C13452c;
import com.yandex.pay.C13777n;
import com.yandex.pay.InternalSessionDependencies;
import com.yandex.pay.YPayApiEnvironment;
import com.yandex.pay.base.api.MerchantData;
import com.yandex.pay.base.core.models.config.BaseConfig;
import com.yandex.pay.core.network.interceptor.C13532b;
import com.yandex.pay.core.network.interceptor.C13534d;
import com.yandex.pay.core.network.models.environment.Environment;
import com.yandex.pay.core.network.models.trust.ServiceToken;
import f70.C14451a;
import h80.C15064c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import okhttp3.InterfaceC19766u;

/* renamed from: k80.a */
/* loaded from: classes4.dex */
public interface InterfaceC17700a {

    /* renamed from: a */
    public static final a f52545a = a.f52546a;

    /* renamed from: k80.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f52546a = new a();

        /* renamed from: k80.a$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C23764a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f52547a;

            static {
                int[] iArr = new int[Environment.values().length];
                try {
                    iArr[Environment.PROD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Environment.DEV.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Environment.SANDBOX.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f52547a = iArr;
            }
        }

        /* renamed from: d */
        public static final C19769x.a m57637d(C19769x.a aVar, List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                aVar.m63627a((InterfaceC19766u) it.next());
            }
            return aVar;
        }

        /* renamed from: e */
        public static final C19769x.a m57638e(C19769x.a aVar) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            aVar.m63622T(30L, timeUnit);
            aVar.m63626X(30L, timeUnit);
            aVar.m63633g(30L, timeUnit);
            return aVar;
        }

        /* renamed from: a */
        public final Environment m57639a(BaseConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return config.getEnvironment();
        }

        /* renamed from: b */
        public final MerchantData m57640b(BaseConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            return config.getMerchantData();
        }

        /* renamed from: c */
        public final C19769x m57641c(C13532b sessionIdInterceptor, C13534d versionInterceptor, C0151a serviceTokenInterceptor) {
            Intrinsics.checkNotNullParameter(sessionIdInterceptor, "sessionIdInterceptor");
            Intrinsics.checkNotNullParameter(versionInterceptor, "versionInterceptor");
            Intrinsics.checkNotNullParameter(serviceTokenInterceptor, "serviceTokenInterceptor");
            return m57637d(m57638e(new C19769x.a()), CollectionsKt.listOf((Object[]) new InterfaceC19766u[]{sessionIdInterceptor, versionInterceptor, serviceTokenInterceptor})).m63630d();
        }

        /* renamed from: f */
        public final ServiceToken m57642f(Environment environment) {
            String str;
            Intrinsics.checkNotNullParameter(environment, "environment");
            int i11 = C23764a.f52547a[environment.ordinal()];
            if (i11 == 1) {
                str = "yandex_pay_plus_backend_f8c528b768e7421ee0e3258995201aaa";
            } else if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "yandex_pay_plus_backend_f8c528b768e7421ee0e3258995201aaa";
            } else {
                str = "payment_sdk_19d9962ddd08e7d52a2668cbcd5f7b7e";
            }
            return new ServiceToken(str);
        }

        /* renamed from: g */
        public final C13777n m57643g(BaseConfig config, C14451a sessionId) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new C13777n(sessionId.m50879a(), new C13452c(config.getMerchantData().getId().getValue()), C23764a.f52547a[config.getEnvironment().ordinal()] == 1 ? YPayApiEnvironment.PROD : YPayApiEnvironment.SANDBOX);
        }

        /* renamed from: h */
        public final C14451a m57644h(InternalSessionDependencies internalSessionDependencies, C15064c sessionIdGenerator) {
            String sessionId;
            Intrinsics.checkNotNullParameter(sessionIdGenerator, "sessionIdGenerator");
            C14451a c14451a = (internalSessionDependencies == null || (sessionId = internalSessionDependencies.getSessionId()) == null) ? null : new C14451a(sessionId);
            return c14451a == null ? sessionIdGenerator.m52622b() : c14451a;
        }
    }
}
