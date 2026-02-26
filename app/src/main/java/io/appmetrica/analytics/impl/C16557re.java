package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.List;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.re */
/* loaded from: classes6.dex */
public final class C16557re extends AbstractC16607te {

    /* renamed from: d */
    public static final C16632ue f48477d = new C16632ue("UUID_RESULT", null);

    /* renamed from: e */
    public static final C16632ue f48478e = new C16632ue("DEVICE_ID_RESULT", null);

    /* renamed from: f */
    public static final C16632ue f48479f = new C16632ue("DEVICE_ID_HASH_RESULT", null);

    /* renamed from: g */
    public static final C16632ue f48480g = new C16632ue("AD_URL_GET_RESULT", null);

    /* renamed from: h */
    public static final C16632ue f48481h = new C16632ue("AD_URL_REPORT_RESULT", null);

    /* renamed from: i */
    public static final C16632ue f48482i = new C16632ue("CUSTOM_HOSTS", null);

    /* renamed from: j */
    public static final C16632ue f48483j = new C16632ue("SERVER_TIME_OFFSET", null);

    /* renamed from: k */
    public static final C16632ue f48484k = new C16632ue("RESPONSE_CLIDS_RESULT", null);

    /* renamed from: l */
    public static final C16632ue f48485l = new C16632ue("CUSTOM_SDK_HOSTS", null);

    /* renamed from: m */
    public static final C16632ue f48486m = new C16632ue("CLIENT_CLIDS", null);

    /* renamed from: n */
    public static final C16632ue f48487n = new C16632ue("DEFERRED_DEEP_LINK_WAS_CHECKED", null);

    /* renamed from: o */
    public static final C16632ue f48488o = new C16632ue("API_LEVEL", null);

    /* renamed from: p */
    public static final C16632ue f48489p = new C16632ue("NEXT_STARTUP_TIME", null);

    /* renamed from: q */
    public static final C16632ue f48490q = new C16632ue("GAID", null);

    /* renamed from: r */
    public static final C16632ue f48491r = new C16632ue("HOAID", null);

    /* renamed from: s */
    public static final C16632ue f48492s = new C16632ue("YANDEX_ADV_ID", null);

    /* renamed from: t */
    public static final C16632ue f48493t = new C16632ue("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE", null);

    /* renamed from: u */
    public static final C16632ue f48494u = new C16632ue("SCREEN_INFO", null);

    /* renamed from: v */
    public static final C16632ue f48495v = new C16632ue("SCREEN_SIZE_CHECKED_BY_DEPRECATED", null);

    /* renamed from: w */
    public static final C16632ue f48496w = new C16632ue("FEATURES", null);

    public C16557re(InterfaceC15495Aa interfaceC15495Aa) {
        super(interfaceC15495Aa);
    }

    /* renamed from: a */
    public final boolean m55319a(boolean z11) {
        return this.f48618a.getBoolean(f48493t.f48697b, z11);
    }

    /* renamed from: b */
    public final long m55320b(long j11) {
        return this.f48618a.getLong(f48483j.f48696a, j11);
    }

    @NonNull
    /* renamed from: c */
    public final C16557re m55324c(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48485l.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: d */
    public final IdentifiersResult m55327d() {
        return m55331e(f48480g.f48697b);
    }

    @NonNull
    /* renamed from: e */
    public final IdentifiersResult m55330e() {
        return m55331e(f48481h.f48697b);
    }

    /* renamed from: f */
    public final List<String> m55334f() {
        String string = this.f48618a.getString(f48482i.f48697b, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return AbstractC16055Xa.m54438b(string);
    }

    @NonNull
    /* renamed from: g */
    public final IdentifiersResult m55337g() {
        return m55331e(f48485l.f48697b);
    }

    @NonNull
    /* renamed from: h */
    public final IdentifiersResult m55340h() {
        return m55331e(f48479f.f48697b);
    }

    @NonNull
    /* renamed from: i */
    public final IdentifiersResult m55342i() {
        return m55331e(f48478e.f48697b);
    }

    @NonNull
    /* renamed from: j */
    public final C15863P9 m55343j() {
        String string = this.f48618a.getString(f48496w.f48697b, null);
        try {
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                return new C15863P9(JsonUtils.optBooleanOrNull(jSONObject, "libSslEnabled"), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, "STATUS")), JsonUtils.optStringOrNull(jSONObject, "ERROR_EXPLANATION"));
            }
        } catch (Throwable unused) {
        }
        return new C15863P9(null, IdentifierStatus.UNKNOWN, null);
    }

    @NonNull
    /* renamed from: k */
    public final IdentifiersResult m55345k() {
        return m55331e(f48490q.f48697b);
    }

    @NonNull
    /* renamed from: l */
    public final IdentifiersResult m55346l() {
        return m55331e(f48491r.f48697b);
    }

    @NonNull
    /* renamed from: m */
    public final long m55347m() {
        return this.f48618a.getLong(f48489p.f48697b, 0L);
    }

    @NonNull
    /* renamed from: n */
    public final IdentifiersResult m55348n() {
        return m55331e(f48484k.f48697b);
    }

    @Nullable
    /* renamed from: o */
    public final ScreenInfo m55349o() {
        return AbstractC16055Xa.m54441e(this.f48618a.getString(f48494u.f48697b, null));
    }

    @NonNull
    /* renamed from: p */
    public final IdentifiersResult m55350p() {
        return m55331e(f48477d.f48697b);
    }

    @NonNull
    /* renamed from: q */
    public final IdentifiersResult m55351q() {
        return m55331e(f48492s.f48697b);
    }

    /* renamed from: r */
    public final boolean m55352r() {
        return this.f48618a.getBoolean(f48487n.f48697b, false);
    }

    /* renamed from: s */
    public final boolean m55353s() {
        return this.f48618a.getBoolean(f48495v.f48697b, false);
    }

    /* renamed from: t */
    public final C16557re m55354t() {
        return (C16557re) m55440b(f48487n.f48697b, true);
    }

    /* renamed from: u */
    public final void m55355u() {
        m55440b(f48495v.f48697b, true);
    }

    /* renamed from: a */
    public final long m55313a(long j11) {
        return this.f48618a.getLong(f48488o.f48697b, j11);
    }

    @NonNull
    /* renamed from: b */
    public final C16557re m55321b(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48481h.f48697b, identifiersResult);
    }

    /* renamed from: c */
    public final C16557re m55323c(long j11) {
        return (C16557re) m55438b(f48488o.f48697b, j11);
    }

    @NonNull
    /* renamed from: d */
    public final C16557re m55326d(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48479f.f48697b, identifiersResult);
    }

    /* renamed from: e */
    public final IdentifiersResult m55331e(String str) {
        IdentifiersResult identifiersResult;
        String string;
        try {
            string = this.f48618a.getString(str, null);
        } catch (Throwable unused) {
        }
        if (string != null) {
            JSONObject jSONObject = new JSONObject(string);
            identifiersResult = new IdentifiersResult(JsonUtils.optStringOrNull(jSONObject, "ID"), IdentifierStatus.from(JsonUtils.optStringOrNull(jSONObject, "STATUS")), JsonUtils.optStringOrNull(jSONObject, "ERROR_EXPLANATION"));
        } else {
            identifiersResult = null;
        }
        return identifiersResult == null ? new IdentifiersResult(null, IdentifierStatus.UNKNOWN, "no identifier in preferences") : identifiersResult;
    }

    @NonNull
    /* renamed from: g */
    public final C16557re m55335g(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48491r.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: h */
    public final C16557re m55338h(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48484k.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: i */
    public final C16557re m55341i(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48477d.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: f */
    public final C16557re m55332f(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48490q.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: a */
    public final C16557re m55315a(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48480g.f48697b, identifiersResult);
    }

    /* renamed from: b */
    public final C16557re m55322b(boolean z11) {
        return (C16557re) m55440b(f48493t.f48697b, z11);
    }

    @NonNull
    /* renamed from: d */
    public final C16557re m55325d(long j11) {
        return (C16557re) m55438b(f48489p.f48697b, j11);
    }

    /* renamed from: g */
    public final C16557re m55336g(@Nullable String str) {
        return (C16557re) m55439b(f48486m.f48697b, str);
    }

    @NonNull
    /* renamed from: h */
    public final C16557re m55339h(@NonNull String str) {
        return (C16557re) m55444d(new C16632ue(str, null).f48697b);
    }

    @Nullable
    /* renamed from: f */
    public final String m55333f(@Nullable String str) {
        return this.f48618a.getString(f48486m.f48697b, str);
    }

    @NonNull
    /* renamed from: a */
    public final C16557re m55314a(@NonNull C15863P9 c15863p9) {
        String str = f48496w.f48697b;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("libSslEnabled", c15863p9.f46659a).put("STATUS", c15863p9.f46660b.getValue()).putOpt("ERROR_EXPLANATION", c15863p9.f46661c);
        } catch (Throwable unused) {
        }
        return (C16557re) m55439b(str, jSONObject.toString());
    }

    @NonNull
    /* renamed from: e */
    public final C16557re m55329e(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48478e.f48697b, identifiersResult);
    }

    @NonNull
    /* renamed from: j */
    public final C16557re m55344j(@Nullable IdentifiersResult identifiersResult) {
        return m55316a(f48492s.f48697b, identifiersResult);
    }

    /* renamed from: e */
    public final C16557re m55328e(long j11) {
        return (C16557re) m55438b(f48483j.f48697b, j11);
    }

    /* renamed from: a */
    public final C16557re m55317a(List<String> list) {
        return (C16557re) m55439b(f48482i.f48697b, AbstractC16055Xa.m54436b(list));
    }

    /* renamed from: a */
    public final void m55318a(@Nullable ScreenInfo screenInfo) {
        m55439b(f48494u.f48697b, AbstractC16055Xa.m54429a(screenInfo));
    }

    /* renamed from: a */
    public final C16557re m55316a(String str, IdentifiersResult identifiersResult) {
        String string;
        if (identifiersResult != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ID", identifiersResult.f48947id).put("STATUS", identifiersResult.status.getValue()).put("ERROR_EXPLANATION", identifiersResult.errorExplanation);
                } catch (Throwable unused) {
                }
                string = jSONObject.toString();
            } catch (Throwable unused2) {
            }
        } else {
            string = null;
        }
        if (string != null) {
            m55439b(str, string);
        }
        return this;
    }
}
