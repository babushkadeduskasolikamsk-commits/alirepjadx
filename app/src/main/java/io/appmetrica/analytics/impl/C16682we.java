package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.we */
/* loaded from: classes6.dex */
public final class C16682we implements ProtobufConverter {

    /* renamed from: a */
    public final C15772Le f48824a;

    public C16682we() {
        this(new C15772Le());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15699Ie fromModel(@NonNull C16732ye c16732ye) {
        C15699Ie c15699Ie = new C15699Ie();
        if (!TextUtils.isEmpty(c16732ye.f48896a)) {
            c15699Ie.f46242a = c16732ye.f48896a;
        }
        c15699Ie.f46243b = c16732ye.f48897b.toString();
        c15699Ie.f46244c = this.f48824a.fromModel(c16732ye.f48898c).intValue();
        return c15699Ie;
    }

    public C16682we(C15772Le c15772Le) {
        this.f48824a = c15772Le;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16732ye toModel(@NonNull C15699Ie c15699Ie) {
        JSONObject jSONObject;
        String str = c15699Ie.f46242a;
        String str2 = c15699Ie.f46243b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new C16732ye(str, jSONObject, this.f48824a.toModel(Integer.valueOf(c15699Ie.f46244c)));
    }
}
