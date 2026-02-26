package com.aliexpress.aer.core.network.shared.interceptors.old.auth;

import android.content.Context;
import com.aliexpress.aer.core.auth.InterfaceC4840a;
import com.aliexpress.aer.core.auth.SessionVerifyHandler;
import com.aliexpress.aer.core.auth.TokenRefresher;
import com.aliexpress.aer.core.network.shared.interceptors.common.MtopHeaders;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import com.aliexpress.aer.tokenInfo.memory.AerTokensStorage;
import com.aliexpress.aer.tokenInfo.memory.C7475a;
import com.aliexpress.service.app.AbstractC8160a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.auth.a */
/* loaded from: classes.dex */
public final class C5223a implements InterfaceC19766u {

    /* renamed from: c */
    public static final a f18108c = new a(null);

    /* renamed from: a */
    public final InterfaceC4840a f18109a;

    /* renamed from: b */
    public final SessionVerifyHandler f18110b;

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.auth.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C19770y.a m21317a(C19770y.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            C19770y c19770yM63668b = aVar.m63668b();
            String strM63262b = c19770yM63668b.m63660f().m63262b("x-reqbiz-ext");
            aVar.m63675i("x-reqbiz-ext");
            for (Map.Entry entry : MtopHeaders.f18060a.m21218g(c19770yM63668b.m63666l(), strM63262b).entrySet()) {
                aVar.m63671e((String) entry.getKey(), (String) entry.getValue());
            }
            return aVar;
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.old.auth.a$b */
    /* loaded from: classes4.dex */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18111a;

        static {
            int[] iArr = new int[SessionVerifyHandler.AwaitResult.values().length];
            try {
                iArr[SessionVerifyHandler.AwaitResult.LOGOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18111a = iArr;
        }
    }

    public C5223a(Context context, InterfaceC4840a eventHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.f18109a = eventHandler;
        this.f18110b = new SessionVerifyHandler(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final okhttp3.C19770y m21310a(okhttp3.InterfaceC19766u.a r5, java.lang.String r6) {
        /*
            r4 = this;
            com.aliexpress.aer.core.network.shared.interceptors.old.auth.a$a r0 = com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a.f18108c
            okhttp3.y r5 = r5.mo57731b()
            okhttp3.y$a r5 = r5.m63663i()
            java.lang.String r1 = "Authorization"
            if (r6 == 0) goto L25
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Bearer "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            okhttp3.y$a r6 = r5.m63671e(r1, r6)
            if (r6 != 0) goto L28
        L25:
            r5.m63675i(r1)
        L28:
            okhttp3.y$a r5 = r0.m21317a(r5)
            okhttp3.y r5 = r5.m63668b()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a.m21310a(okhttp3.u$a, java.lang.String):okhttp3.y");
    }

    /* renamed from: b */
    private final String m21311b() {
        AerTokenData aerTokenDataM28438a;
        C7475a c7475aM28427j = AerTokensStorage.f23228a.m28427j();
        if (c7475aM28427j == null || (aerTokenDataM28438a = c7475aM28427j.m28438a()) == null) {
            return null;
        }
        return aerTokenDataM28438a.getAccessToken();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final okhttp3.C19687a0 m21312c(okhttp3.InterfaceC19766u.a r4, okhttp3.C19687a0 r5, java.lang.String r6) {
        /*
            r3 = this;
            okhttp3.s r0 = r5.m62868n()
            java.lang.String r1 = "x-aer-local-session-action"
            java.lang.String r0 = r0.m63262b(r1)
            if (r0 == 0) goto L9b
            int r1 = r0.hashCode()
            r2 = 1
            switch(r1) {
                case -2043999862: goto L8d;
                case 599297690: goto L47;
                case 609321068: goto L3e;
                case 1803427515: goto L16;
                default: goto L14;
            }
        L14:
            goto L9b
        L16:
            java.lang.String r1 = "REFRESH"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L9b
        L20:
            com.aliexpress.aer.core.auth.TokenRefresher r0 = com.aliexpress.aer.core.auth.TokenRefresher.f17314a
            com.aliexpress.aer.core.auth.a r1 = r3.f18109a
            boolean r6 = r0.m20200h(r6, r1)
            if (r6 != 0) goto L2e
            r3.m21315f(r2)
            return r5
        L2e:
            r5.close()
            java.lang.String r5 = r3.m21311b()
            okhttp3.y r5 = r3.m21310a(r4, r5)
            okhttp3.a0 r4 = r4.mo57730a(r5)
            return r4
        L3e:
            java.lang.String r6 = "VERIFY_BY_PHONE"
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L50
            goto L9b
        L47:
            java.lang.String r6 = "VERIFY_BY_EMAIL"
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L50
            goto L9b
        L50:
            okhttp3.s r6 = r5.m62868n()
            java.lang.String r0 = "x-aer-local-session-url"
            java.lang.String r6 = r6.m63262b(r0)
            if (r6 != 0) goto L5d
            goto L9b
        L5d:
            com.aliexpress.aer.login.user.data.f r0 = com.aliexpress.aer.login.user.data.C7039f.f22165a
            boolean r0 = r0.mo26839a()
            if (r0 != 0) goto L66
            goto L9b
        L66:
            com.aliexpress.aer.core.auth.SessionVerifyHandler r0 = r3.f18110b
            com.aliexpress.aer.core.auth.SessionVerifyHandler$AwaitResult r6 = r0.m20188d(r6)
            int[] r0 = com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a.b.f18111a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            if (r6 != r2) goto L7d
            com.aliexpress.aer.core.auth.a r4 = r3.f18109a
            r6 = 0
            r4.mo20205b(r6)
            return r5
        L7d:
            r5.close()
            java.lang.String r5 = r3.m21311b()
            okhttp3.y r5 = r3.m21310a(r4, r5)
            okhttp3.a0 r4 = r4.mo57730a(r5)
            return r4
        L8d:
            java.lang.String r4 = "LOGOUT"
            boolean r4 = r0.equals(r4)
            if (r4 != 0) goto L96
            goto L9b
        L96:
            com.aliexpress.aer.core.auth.a r4 = r3.f18109a
            r4.mo20205b(r2)
        L9b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a.m21312c(okhttp3.u$a, okhttp3.a0, java.lang.String):okhttp3.a0");
    }

    /* renamed from: d */
    private final C19687a0 m21313d(InterfaceC19766u.a aVar, C19687a0 c19687a0, String str) {
        boolean zAreEqual = Intrinsics.areEqual(c19687a0.m62868n().m63262b("x-aer-local-session"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        if (zAreEqual ? TokenRefresher.f17314a.m20200h(str, this.f18109a) : TokenRefresher.f17314a.m20201i()) {
            c19687a0.close();
            return aVar.mo57730a(m21310a(aVar, m21311b()));
        }
        m21315f(zAreEqual);
        return c19687a0;
    }

    /* renamed from: e */
    private final void m21314e() {
        C21415i.m68740b().m68743e(new RemoveLocalTokensWhenUserNotLoggedIn());
    }

    /* renamed from: f */
    private final void m21315f(boolean z11) {
        C21415i.m68740b().m68743e(z11 ? new AerTokenNotUpdated() : new MtopTokenNotUpdated());
    }

    /* renamed from: g */
    private final String m21316g(String str) {
        if (str == null || C7039f.f22165a.mo26839a()) {
            return str;
        }
        m21314e();
        AerTokensStorage.f23228a.m28424g("USER_NOT_LOGGED_IN");
        return null;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String strM21316g = m21316g(m21311b());
        C19687a0 c19687a0Mo57730a = chain.mo57730a(m21310a(chain, strM21316g));
        return c19687a0Mo57730a.m62863g() == 401 ? m21313d(chain, c19687a0Mo57730a, strM21316g) : m21312c(chain, c19687a0Mo57730a, strM21316g);
    }

    public /* synthetic */ C5223a(Context context, InterfaceC4840a interfaceC4840a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context, interfaceC4840a);
    }
}
