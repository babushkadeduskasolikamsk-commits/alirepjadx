package p828zu;

import com.alipay.p087a.p088a.p089a.p090a.C8213s;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.reflect.Type;
import org.json.JSONException;
import org.json.JSONObject;
import p025av.AbstractC3095e;

/* renamed from: zu.d */
/* loaded from: classes4.dex */
public final class C23445d extends AbstractC23442a {
    public C23445d(Type type, byte[] bArr) {
        super(type, bArr);
    }

    @Override // p828zu.InterfaceC23444c
    /* renamed from: a */
    public final Object mo74193a() throws JSONException {
        try {
            String str = new String(this.f69867b);
            Thread.currentThread().getId();
            JSONObject jSONObject = new JSONObject(str);
            int i11 = jSONObject.getInt("resultStatus");
            if (i11 == 1000) {
                return this.f69866a == String.class ? jSONObject.optString(IWaStat.KEY_VERIFY_RESULT) : AbstractC3095e.m14456b(jSONObject.optString(IWaStat.KEY_VERIFY_RESULT), this.f69866a);
            }
            throw new C8213s(Integer.valueOf(i11), jSONObject.optString("tips"));
        } catch (Exception e11) {
            StringBuilder sb2 = new StringBuilder("response  =");
            sb2.append(new String(this.f69867b));
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(e11);
            throw new C8213s(10, sb2.toString() == null ? "" : e11.getMessage());
        }
    }
}
