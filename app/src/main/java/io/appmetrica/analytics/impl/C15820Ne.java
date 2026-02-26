package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Ne */
/* loaded from: classes6.dex */
public final class C15820Ne implements ProtobufConverter {

    /* renamed from: a */
    public final C15772Le f46590a = new C15772Le();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15674He fromModel(@NonNull C15796Me c15796Me) {
        C15674He c15674He = new C15674He();
        if (!TextUtils.isEmpty(c15796Me.f46512a)) {
            c15674He.f46202a = c15796Me.f46512a;
        }
        c15674He.f46203b = c15796Me.f46513b.toString();
        c15674He.f46204c = c15796Me.f46514c;
        c15674He.f46205d = c15796Me.f46515d;
        c15674He.f46206e = this.f46590a.fromModel(c15796Me.f46516e).intValue();
        return c15674He;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15796Me toModel(@NonNull C15674He c15674He) {
        JSONObject jSONObject;
        String str = c15674He.f46202a;
        String str2 = c15674He.f46203b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
        } else {
            jSONObject = new JSONObject();
        }
        return new C15796Me(str, jSONObject, c15674He.f46204c, c15674He.f46205d, this.f46590a.toModel(Integer.valueOf(c15674He.f46206e)));
    }
}
