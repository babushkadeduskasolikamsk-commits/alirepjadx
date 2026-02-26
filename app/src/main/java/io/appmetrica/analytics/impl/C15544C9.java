package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.Map;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.C9 */
/* loaded from: classes6.dex */
public final class C15544C9 extends AbstractC16534qg {

    /* renamed from: b */
    public final C15569D9 f45962b;

    public C15544C9(@NotNull C16348j5 c16348j5, @NotNull TimeProvider timeProvider) {
        super(c16348j5);
        this.f45962b = new C15569D9(c16348j5, timeProvider);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NotNull C15954T5 c15954t5) {
        long jOptLong;
        C15569D9 c15569d9 = this.f45962b;
        C16727y9 c16727y9 = c15569d9.f45999a.m55007t().f48415C;
        Long lValueOf = c16727y9 != null ? Long.valueOf(c16727y9.f48894a) : null;
        if (lValueOf != null) {
            C16741yn c16741yn = c15569d9.f45999a.f47973v;
            synchronized (c16741yn) {
                jOptLong = c16741yn.f48915a.m55623a().optLong("external_attribution_window_start", -1L);
            }
            if (jOptLong < 0) {
                jOptLong = c15569d9.f46000b.currentTimeMillis();
                c15569d9.f45999a.f47973v.m55597a(jOptLong);
            }
            if (c15569d9.f46000b.currentTimeMillis() - jOptLong <= lValueOf.longValue()) {
                C16702x9 c16702x9 = (C16702x9) MessageNano.mergeFrom(new C16702x9(), c15954t5.getValueBytes());
                int i11 = c16702x9.f48857a;
                String str = new String(c16702x9.f48858b, Charsets.UTF_8);
                String str2 = this.f45962b.f45999a.f47954c.m55392j().get(Integer.valueOf(i11));
                if (str2 != null) {
                    try {
                        if (JsonUtils.isEqualTo(new JSONObject(str), new JSONObject(str2))) {
                            C16408lf c16408lf = this.f48404a.f47965n;
                            StringBuilder sb2 = new StringBuilder("Ignoring attribution of type `");
                            sb2.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "UNKNOWN" : "AIRBRIDGE" : "TENJIN" : "KOCHAVA" : "ADJUST" : "APPSFLYER");
                            sb2.append("` with value `");
                            sb2.append(str);
                            sb2.append("` since it is not new");
                            c16408lf.m54080a(4, sb2.toString());
                            return true;
                        }
                    } catch (Throwable unused) {
                    }
                }
                C15569D9 c15569d92 = this.f45962b;
                Map<Integer, String> mapM55392j = c15569d92.f45999a.f47954c.m55392j();
                mapM55392j.put(Integer.valueOf(i11), str);
                c15569d92.f45999a.f47954c.m55380a(mapM55392j);
                C16408lf c16408lf2 = this.f48404a.f47965n;
                StringBuilder sb3 = new StringBuilder("Handling attribution of type `");
                sb3.append(i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "UNKNOWN" : "AIRBRIDGE" : "TENJIN" : "KOCHAVA" : "ADJUST" : "APPSFLYER");
                sb3.append('`');
                c16408lf2.m54080a(4, sb3.toString());
                return false;
            }
        }
        this.f48404a.f47965n.m54080a(4, "Ignoring attribution since out of collecting interval");
        return true;
    }
}
