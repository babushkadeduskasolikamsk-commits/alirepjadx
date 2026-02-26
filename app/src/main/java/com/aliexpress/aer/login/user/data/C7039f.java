package com.aliexpress.aer.login.user.data;

import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p367kl.C17799b;
import p367kl.InterfaceC17798a;

/* renamed from: com.aliexpress.aer.login.user.data.f */
/* loaded from: classes.dex */
public final class C7039f implements InterfaceC7034a {

    /* renamed from: c */
    public static a f22167c;

    /* renamed from: a */
    public static final C7039f f22165a = new C7039f();

    /* renamed from: b */
    public static final Lazy f22166b = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.login.user.data.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C7039f.m26847p();
        }
    });

    /* renamed from: d */
    public static final InterfaceC18492a f22168d = MutexKt.m59323b(false, 1, null);

    /* renamed from: com.aliexpress.aer.login.user.data.f$a */
    public static final class a {

        /* renamed from: a */
        public final Object f22169a;

        public a(Object obj) {
            this.f22169a = obj;
        }

        /* renamed from: a */
        public final Object m26855a() {
            return this.f22169a;
        }

        public /* synthetic */ a(Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : obj);
        }
    }

    static {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.aer.login.user.data.c
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C7039f.m26844f(eventBean);
            }
        }, EventType.build(AbstractC14807a.f43793a, 103));
    }

    /* renamed from: f */
    public static final void m26844f(EventBean eventBean) {
        f22165a.m26854n();
    }

    /* renamed from: m */
    public static final Unit m26845m() {
        if (f22167c == null) {
            f22165a.m26854n();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final Unit m26846o() {
        f22167c = new a(f22165a.m26852k().mo57971d());
        return Unit.INSTANCE;
    }

    /* renamed from: p */
    public static final C17799b m26847p() {
        return new C17799b();
    }

    @Override // com.aliexpress.aer.login.user.data.InterfaceC7034a
    /* renamed from: a */
    public boolean mo26839a() {
        m26853l();
        a aVar = f22167c;
        return (aVar != null ? (LoginInfo) aVar.m26855a() : null) != null;
    }

    /* renamed from: g */
    public void m26848g() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f22167c = new a(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    /* renamed from: h */
    public String m26849h() {
        return m26852k().mo57972e();
    }

    /* renamed from: i */
    public LoginInfo m26850i() {
        LoginInfo loginInfoM26851j = m26851j();
        if (loginInfoM26851j != null) {
            return loginInfoM26851j;
        }
        throw new IllegalStateException("Try to get LoginInfo when user not logged in");
    }

    /* renamed from: j */
    public LoginInfo m26851j() {
        m26853l();
        a aVar = f22167c;
        if (aVar != null) {
            return (LoginInfo) aVar.m26855a();
        }
        return null;
    }

    /* renamed from: k */
    public final InterfaceC17798a m26852k() {
        return (InterfaceC17798a) f22166b.getValue();
    }

    /* renamed from: l */
    public final void m26853l() {
        if (f22167c == null) {
            UtilsKt.m26838a(f22168d, new Function0() { // from class: com.aliexpress.aer.login.user.data.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7039f.m26845m();
                }
            });
        }
    }

    /* renamed from: n */
    public void m26854n() {
        UtilsKt.m26838a(f22168d, new Function0() { // from class: com.aliexpress.aer.login.user.data.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7039f.m26846o();
            }
        });
    }
}
