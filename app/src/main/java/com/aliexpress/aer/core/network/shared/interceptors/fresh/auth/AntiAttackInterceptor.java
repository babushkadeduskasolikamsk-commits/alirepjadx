package com.aliexpress.aer.core.network.shared.interceptors.fresh.auth;

import android.content.Context;
import android.util.Log;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.core.auth.AbstractC4841b;
import com.aliexpress.aer.core.auth.baxia.AntiAttackHandler;
import com.aliexpress.aer.core.auth.baxia.InterfaceC4846a;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.service.app.AbstractC8160a;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.p369io.CloseableKt;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import org.jetbrains.annotations.NotNull;
import pe.C20168e;
import pe.C20171h;
import s30.C21415i;

/* loaded from: classes.dex */
public final class AntiAttackInterceptor extends AerInterceptor {

    /* renamed from: e */
    public static final C5217a f18091e = new C5217a(null);

    /* renamed from: a */
    public final Context f18092a;

    /* renamed from: b */
    public final InterfaceC4846a f18093b;

    /* renamed from: c */
    public final AntiAttackHandler f18094c;

    /* renamed from: d */
    public final List f18095d;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/fresh/auth/AntiAttackInterceptor$BaxiaException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class BaxiaException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BaxiaException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.auth.AntiAttackInterceptor$a */
    public static final class C5217a {
        public /* synthetic */ C5217a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5217a() {
        }
    }

    public /* synthetic */ AntiAttackInterceptor(Context context, InterfaceC4846a interfaceC4846a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context, interfaceC4846a);
    }

    /* renamed from: a */
    public final String m21289a(String str) {
        String string = this.f18092a.getString(Intrinsics.areEqual(str, "wait") ? AbstractC4841b.f17321c : Intrinsics.areEqual(str, "deny") ? AbstractC4841b.f17319a : AbstractC4841b.f17320b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* renamed from: b */
    public final C19687a0 m21290b(InterfaceC19766u.a aVar, C19687a0 c19687a0) {
        C19770y c19770yMo57731b = aVar.mo57731b();
        String string = c19770yMo57731b.m63666l().toString();
        String strM63262b = c19687a0.m62868n().m63262b("location");
        if (strM63262b == null) {
            return m21292d(c19687a0);
        }
        m21294f();
        AntiAttackHandler.C4842a c4842aM20210d = this.f18094c.m20210d(string, strM63262b);
        if (c4842aM20210d.m20213a() == AntiAttackHandler.AwaitResult.FINISH) {
            m21293e();
        }
        if (c4842aM20210d.m20214b()) {
            c19687a0.close();
            C19687a0 c19687a0Mo57730a = aVar.mo57730a(c19770yMo57731b);
            return c19687a0Mo57730a.m62868n().m63262b("x-aer-bx-punish") == null ? c19687a0Mo57730a : m21292d(c19687a0Mo57730a);
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            URI uri = new URI(strM63262b);
            String str = "Cannot handle Baxia captcha. requestUrl=" + c19770yMo57731b.m63666l().m63298i() + c19770yMo57731b.m63666l().m63294d() + " baxiaUrl=" + uri.getHost() + uri.getPath() + " baxiaResult=" + c4842aM20210d.m20213a().name();
            Log.e("AntiAttack", str);
            C21415i.m68740b().m68743e(new BaxiaException(str));
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return m21292d(c19687a0);
    }

    /* renamed from: c */
    public final void m21291c(String str, C19687a0 c19687a0) {
        String strM63262b = c19687a0.m62868n().m63262b("location");
        if (strM63262b != null) {
            this.f18094c.m20210d(str, strM63262b);
        }
    }

    /* renamed from: d */
    public final C19687a0 m21292d(C19687a0 c19687a0) {
        String strM21289a = m21289a(c19687a0.m62868n().m63262b("x-aer-bx-punish"));
        int iM62863g = c19687a0.m62863g() == 200 ? 429 : c19687a0.m62863g();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "{\"error\":{\"code\":\"BAXIA_PUNISH\",\"message\":\"%s\",\"details\":null}}", Arrays.copyOf(new Object[]{strM21289a}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        try {
            C19687a0 c19687a0M62873c = c19687a0.m62852E().m62877g(iM62863g).m62872b(AbstractC19689b0.f57722b.m62897a(str, C19767v.f58299g.m63552a("application/json;charset=utf-8"))).m62873c();
            CloseableKt.closeFinally(c19687a0, null);
            return c19687a0M62873c;
        } finally {
        }
    }

    /* renamed from: e */
    public final void m21293e() {
        AbstractC4737k.m19789b(new C20168e("close_captcha", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "captcha")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: f */
    public final void m21294f() {
        AbstractC4737k.m19789b(new C20168e("view_captcha", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "captcha")), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public okhttp3.C19687a0 intercept(okhttp3.InterfaceC19766u.a r10) {
        /*
            r9 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            okhttp3.y r0 = r10.mo57731b()
            okhttp3.a0 r1 = r10.mo57730a(r0)
            okhttp3.t r0 = r0.m63666l()
            java.lang.String r0 = r0.toString()
            okhttp3.s r2 = r1.m62868n()
            java.lang.String r3 = "x-aer-bx-punish"
            java.lang.String r2 = r2.m63262b(r3)
            if (r2 == 0) goto Lbe
            int r3 = r2.length()
            if (r3 != 0) goto L29
            goto Lbe
        L29:
            java.util.List r3 = r9.f18095d
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L32
            return r1
        L32:
            s30.i r3 = s30.C21415i.m68740b()
            com.aliexpress.aer.core.auth.baxia.BaxiaPunishmentException r4 = new com.aliexpress.aer.core.auth.baxia.BaxiaPunishmentException
            android.content.Context r5 = r9.f18092a
            java.lang.String r5 = com.p129ut.device.UTDevice.getUtdid(r5)
            com.aliexpress.aer.login.user.data.f r6 = com.aliexpress.aer.login.user.data.C7039f.f22165a
            com.alibaba.sky.auth.user.pojo.LoginInfo r6 = r6.m26851j()
            if (r6 == 0) goto L4d
            long r6 = r6.memberSeq
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            goto L4e
        L4d:
            r6 = 0
        L4e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "User got punishment: "
            r7.append(r8)
            r7.append(r2)
            java.lang.String r8 = ", url="
            r7.append(r8)
            r7.append(r0)
            java.lang.String r8 = ", utdid="
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = ", memberSeq="
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            r4.<init>(r5)
            r3.m68743e(r4)
            if (r2 == 0) goto Lb9
            int r3 = r2.hashCode()
            switch(r3) {
                case 3079692: goto Lad;
                case 3641717: goto La4;
                case 103149417: goto L95;
                case 552567418: goto L87;
                default: goto L86;
            }
        L86:
            goto Lb9
        L87:
            java.lang.String r0 = "captcha"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L90
            goto Lb9
        L90:
            okhttp3.a0 r10 = r9.m21290b(r10, r1)
            return r10
        L95:
            java.lang.String r10 = "login"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto L9e
            goto Lb9
        L9e:
            com.aliexpress.aer.core.auth.baxia.a r10 = r9.f18093b
            r10.mo20218a()
            goto Lb9
        La4:
            java.lang.String r10 = "wait"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto Lb6
            goto Lb9
        Lad:
            java.lang.String r10 = "deny"
            boolean r10 = r2.equals(r10)
            if (r10 != 0) goto Lb6
            goto Lb9
        Lb6:
            r9.m21291c(r0, r1)
        Lb9:
            okhttp3.a0 r10 = r9.m21292d(r1)
            return r10
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.interceptors.fresh.auth.AntiAttackInterceptor.intercept(okhttp3.u$a):okhttp3.a0");
    }

    public AntiAttackInterceptor(Context context, InterfaceC4846a eventHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.f18092a = context;
        this.f18093b = eventHandler;
        this.f18094c = new AntiAttackHandler(context);
        this.f18095d = CollectionsKt.listOf((Object[]) new String[]{"captcha-verify", "captcha-complete", "login-complete"});
    }
}
