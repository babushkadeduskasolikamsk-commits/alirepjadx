package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ti */
/* loaded from: classes6.dex */
public final class C16611ti extends AbstractC16534qg {

    /* renamed from: b */
    public final C15868Pe f48623b;

    public C16611ti(@NonNull C16348j5 c16348j5) {
        this(c16348j5, C16278ga.m54855h().m54872q());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        JSONObject jSONObjectOptJSONObject;
        try {
            jSONObjectOptJSONObject = new JSONObject(c15954t5.getValue()).optJSONObject("preloadInfo");
        } catch (Throwable unused) {
            jSONObjectOptJSONObject = null;
        }
        this.f48623b.m54007b(C15796Me.m54014a(jSONObjectOptJSONObject));
        return false;
    }

    public C16611ti(C16348j5 c16348j5, C15868Pe c15868Pe) {
        super(c16348j5);
        this.f48623b = c15868Pe;
    }
}
