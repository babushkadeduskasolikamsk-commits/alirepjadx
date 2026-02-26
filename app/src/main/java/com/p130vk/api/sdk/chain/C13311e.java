package com.p130vk.api.sdk.chain;

import android.support.v4.media.AbstractC0272a;
import com.p130vk.api.sdk.InterfaceC13328j;
import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.okhttp.C13347e;
import com.p130vk.api.sdk.okhttp.OkHttpExecutor;
import com.p130vk.api.sdk.utils.AbstractC13364a;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* renamed from: com.vk.api.sdk.chain.e */
/* loaded from: classes5.dex */
public class C13311e extends AbstractC13308b {

    /* renamed from: b */
    public final OkHttpExecutor f39655b;

    /* renamed from: c */
    public final C13347e.a f39656c;

    /* renamed from: d */
    public String f39657d;

    /* renamed from: e */
    public final String f39658e;

    /* renamed from: f */
    public final InterfaceC13328j f39659f;

    /* renamed from: g */
    public final Lazy f39660g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13311e(VKApiManager manager, OkHttpExecutor okHttpExecutor, C13347e.a callBuilder, String defaultDeviceId, String defaultLang, InterfaceC13328j interfaceC13328j) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(okHttpExecutor, "okHttpExecutor");
        Intrinsics.checkNotNullParameter(callBuilder, "callBuilder");
        Intrinsics.checkNotNullParameter(defaultDeviceId, "defaultDeviceId");
        Intrinsics.checkNotNullParameter(defaultLang, "defaultLang");
        this.f39655b = okHttpExecutor;
        this.f39656c = callBuilder;
        this.f39657d = defaultDeviceId;
        this.f39658e = defaultLang;
        this.f39659f = interfaceC13328j;
        this.f39660g = manager.m47500f().m47485r();
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.m47526d()) {
            this.f39656c.m47663b("captcha_sid", args.m47524b()).m47663b("captcha_key", args.m47523a());
        }
        if (args.m47525c()) {
            this.f39656c.m47663b("confirm", "1");
        }
        String strM47665d = this.f39656c.m47665d("device_id");
        if (strM47665d == null) {
            strM47665d = "";
        }
        if (StringsKt.isBlank(strM47665d)) {
            strM47665d = this.f39657d;
        }
        C13347e.a aVar = this.f39656c;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase = strM47665d.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        aVar.m47663b("device_id", lowerCase);
        String strM47665d2 = this.f39656c.m47665d("lang");
        String str = strM47665d2 != null ? strM47665d2 : "";
        if (StringsKt.isBlank(str)) {
            str = this.f39658e;
        }
        C13347e.a aVar2 = this.f39656c;
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
        String lowerCase2 = str.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        aVar2.m47663b("lang", lowerCase2);
        return m47536g(this.f39656c.m47666e());
    }

    /* renamed from: e */
    public final InterfaceC13328j m47534e() {
        return this.f39659f;
    }

    /* renamed from: f */
    public final Object m47535f(OkHttpExecutor.C13341b methodResponse, String methodName, boolean z11, int[] iArr) throws VKApiException {
        Intrinsics.checkNotNullParameter(methodResponse, "methodResponse");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        JSONObject jSONObjectM47642b = methodResponse.m47642b();
        if (jSONObjectM47642b == null) {
            throw new VKApiException("Response returned null instead of valid string response");
        }
        VKApiException vKApiExceptionM47776d = AbstractC13364a.m47774b(jSONObjectM47642b) ? AbstractC13364a.m47776d(jSONObjectM47642b, methodName, methodResponse.m47641a()) : AbstractC13364a.m47773a(jSONObjectM47642b, iArr) ? AbstractC13364a.m47775c(jSONObjectM47642b, methodName, iArr) : null;
        if (vKApiExceptionM47776d != null) {
            throw vKApiExceptionM47776d;
        }
        try {
            Lazy lazy = this.f39660g;
            if (lazy != null) {
                AbstractC0272a.m854a(lazy.getValue());
            }
        } catch (Throwable unused) {
        }
        InterfaceC13328j interfaceC13328jM47534e = m47534e();
        if (interfaceC13328jM47534e == null) {
            return null;
        }
        return interfaceC13328jM47534e.mo47554a(jSONObjectM47642b);
    }

    /* renamed from: g */
    public Object m47536g(C13347e mc2) {
        Intrinsics.checkNotNullParameter(mc2, "mc");
        return m47535f(this.f39655b.m47623e(mc2), mc2.m47657c(), mc2.m47661g(), null);
    }
}
