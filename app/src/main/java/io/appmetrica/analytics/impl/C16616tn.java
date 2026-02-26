package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.tn */
/* loaded from: classes6.dex */
public final class C16616tn implements InterfaceC16591sn {

    /* renamed from: a */
    public final C16751z8 f48655a;

    public C16616tn() {
        this(new C16751z8());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16591sn
    @NonNull
    /* renamed from: a */
    public final byte[] mo53700a(@NonNull C15718J8 c15718j8, @NonNull C15798Mg c15798Mg) {
        if (!((C16348j5) c15798Mg.f46530m).m54988B() && !TextUtils.isEmpty(c15718j8.f46319b)) {
            try {
                JSONObject jSONObject = new JSONObject(c15718j8.f46319b);
                jSONObject.remove("preloadInfo");
                c15718j8.f46319b = jSONObject.toString();
            } catch (Throwable unused) {
            }
        }
        return this.f48655a.mo53700a(c15718j8, c15798Mg);
    }

    public C16616tn(C16751z8 c16751z8) {
        this.f48655a = c16751z8;
    }
}
