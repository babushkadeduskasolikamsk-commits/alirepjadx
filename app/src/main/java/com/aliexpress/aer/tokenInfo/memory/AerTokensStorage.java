package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.core.security.util.AbstractC5285a;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p652un.C22269a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AerTokensStorage implements InterfaceC7491q {

    /* renamed from: b */
    public static C7474a f23229b;

    /* renamed from: a */
    public static final AerTokensStorage f23228a = new AerTokensStorage();

    /* renamed from: c */
    public static final AerTokensEncryptedSharedPreferences f23230c = AerTokensEncryptedSharedPreferences.f23226a;

    /* renamed from: d */
    public static final Lazy f23231d = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerTokensStorage.m28422k();
        }
    });

    /* renamed from: e */
    public static final Lazy f23232e = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.tokenInfo.memory.o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerTokensStorage.m28421f();
        }
    });

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/tokenInfo/memory/AerTokensStorage$GetTokensFromLegacy;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "module-token-info_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class GetTokensFromLegacy extends RuntimeException {
    }

    /* renamed from: com.aliexpress.aer.tokenInfo.memory.AerTokensStorage$a */
    public static final class C7474a {

        /* renamed from: a */
        public final Object f23233a;

        public C7474a(Object obj) {
            this.f23233a = obj;
        }

        /* renamed from: a */
        public final Object m28430a() {
            return this.f23233a;
        }
    }

    static {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.aer.tokenInfo.memory.p
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                AerTokensStorage.m28420e(eventBean);
            }
        }, EventType.build(AbstractC14807a.f43793a, 103));
    }

    /* renamed from: e */
    public static final void m28420e(EventBean eventBean) {
        f23228a.m28424g("MTOP_SESSION_UPDATE_FAILED");
    }

    /* renamed from: f */
    public static final InterfaceC7476b m28421f() {
        return C22269a.f66101a.m70926d();
    }

    /* renamed from: k */
    public static final LegacyAerTokensLocalRepository m28422k() {
        return new LegacyAerTokensLocalRepository();
    }

    @Override // com.aliexpress.aer.tokenInfo.memory.InterfaceC7491q
    /* renamed from: a */
    public synchronized void mo28423a(AerTokenData tokenData, boolean z11) {
        Intrinsics.checkNotNullParameter(tokenData, "tokenData");
        C7475a c7475a = new C7475a(tokenData, z11);
        f23229b = m28429m(c7475a);
        boolean zM28416y = f23230c.m28416y(c7475a);
        m28426i().m28437g(c7475a);
        m28425h().mo23189a(zM28416y);
    }

    /* renamed from: g */
    public synchronized void m28424g(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        f23229b = m28429m(null);
        f23230c.m28411l();
        m28426i().m28434d();
        m28425h().mo23190b(reason);
    }

    /* renamed from: h */
    public final InterfaceC7476b m28425h() {
        return (InterfaceC7476b) f23232e.getValue();
    }

    /* renamed from: i */
    public final LegacyAerTokensLocalRepository m28426i() {
        return (LegacyAerTokensLocalRepository) f23231d.getValue();
    }

    /* renamed from: j */
    public synchronized C7475a m28427j() {
        try {
            C7475a c7475a = null;
            if (AbstractC5285a.m21492a()) {
                return null;
            }
            if (f23229b == null) {
                AerTokensEncryptedSharedPreferences aerTokensEncryptedSharedPreferences = f23230c;
                C7475a c7475aM28414s = aerTokensEncryptedSharedPreferences.m28414s();
                if (c7475aM28414s != null) {
                    c7475a = c7475aM28414s;
                    f23229b = m28429m(c7475a);
                } else {
                    c7475aM28414s = m28426i().m28435e();
                    if (c7475aM28414s != null) {
                        aerTokensEncryptedSharedPreferences.m28416y(c7475aM28414s);
                        C21415i.m68740b().m68743e(new GetTokensFromLegacy());
                        c7475a = c7475aM28414s;
                    }
                    f23229b = m28429m(c7475a);
                }
            }
            C7474a c7474a = f23229b;
            Intrinsics.checkNotNull(c7474a);
            return (C7475a) c7474a.m28430a();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: l */
    public synchronized void m28428l() {
        C7475a c7475a;
        C7474a c7474a = f23229b;
        if (c7474a != null && (c7475a = (C7475a) c7474a.m28430a()) != null) {
            f23229b = m28429m(new C7475a(c7475a.m28438a(), true));
            boolean zM28415v = f23230c.m28415v();
            m28426i().m28436f();
            m28425h().mo23195g(zM28415v);
        }
    }

    /* renamed from: m */
    public final C7474a m28429m(C7475a c7475a) {
        return new C7474a(c7475a);
    }
}
