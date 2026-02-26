package com.aliexpress.aer.core.auth;

import android.util.Log;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.aliexpress.aer.tokenInfo.memory.AerTokensStorage;
import com.aliexpress.aer.tokenInfo.memory.C7475a;
import com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18384i;
import p153db.C14002a;
import p214fb.InterfaceC14462a;
import p652un.C22269a;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class TokenRefresher {

    /* renamed from: d */
    public static long f17317d;

    /* renamed from: a */
    public static final TokenRefresher f17314a = new TokenRefresher();

    /* renamed from: b */
    public static final Object f17315b = new Object();

    /* renamed from: c */
    public static final Object f17316c = new Object();

    /* renamed from: e */
    public static final Lazy f17318e = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.auth.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TokenRefresher.m20197e();
        }
    });

    /* renamed from: com.aliexpress.aer.core.auth.TokenRefresher$a */
    public static final class C4839a implements InterfaceC14462a {
        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
            if (str == null) {
                str = "Error occurred when refreshing token";
            }
            Log.e("TokenRefresher", str);
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            TokenRefresher tokenRefresher = TokenRefresher.f17314a;
            TokenRefresher.f17317d = System.currentTimeMillis();
            C7039f.f22165a.m26854n();
        }
    }

    /* renamed from: e */
    public static final InterfaceC7476b m20197e() {
        return C22269a.f66101a.m70926d();
    }

    /* renamed from: f */
    public final InterfaceC7476b m20198f() {
        return (InterfaceC7476b) f17318e.getValue();
    }

    /* renamed from: g */
    public final boolean m20199g(InterfaceC4840a interfaceC4840a, String str) {
        if (str == null) {
            str = "UNKNOWN";
        }
        C21415i.m68740b().m68743e(new OnInvalidToken());
        interfaceC4840a.mo20204a(str);
        Log.e("TokenRefresher", "Error occurred when refreshing token");
        m20198f().mo23192d(false, "SERVER_ERROR_" + str);
        return false;
    }

    /* renamed from: h */
    public final boolean m20200h(String str, InterfaceC4840a eventHandler) {
        AerTokenData aerTokenDataM28438a;
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        synchronized (f17316c) {
            try {
                C7475a c7475aM28427j = AerTokensStorage.f23228a.m28427j();
                String accessToken = (c7475aM28427j == null || (aerTokenDataM28438a = c7475aM28427j.m28438a()) == null) ? null : aerTokenDataM28438a.getAccessToken();
                if (!Intrinsics.areEqual(str, accessToken)) {
                    return true;
                }
                if (accessToken != null) {
                    return ((Boolean) AbstractC18384i.m58950b(null, new TokenRefresher$refreshAerTokens$1$1(eventHandler, null), 1, null)).booleanValue();
                }
                C21415i.m68740b().m68743e(new UpdateTokensWhenTokensIsNull());
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final boolean m20201i() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f17315b) {
            if (!C7039f.f22165a.mo26839a()) {
                return false;
            }
            if (jCurrentTimeMillis > f17317d) {
                C14002a.m49571a().m49572b(3, new C4839a());
            }
            return true;
        }
    }
}
