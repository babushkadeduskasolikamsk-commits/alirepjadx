package f60;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import e60.AbstractC14173b;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* renamed from: f60.a */
/* loaded from: classes5.dex */
public final class C14447a implements InterfaceC14448b {
    @Override // f60.InterfaceC14448b
    /* renamed from: a */
    public JSONObject mo50867a(InputStream responseBodyStream) throws JSONException {
        Intrinsics.checkNotNullParameter(responseBodyStream, "responseBodyStream");
        Object objNextValue = new JSONTokener(AbstractC14173b.m50128b(responseBodyStream, null, 1, null)).nextValue();
        if (objNextValue instanceof JSONObject) {
            return (JSONObject) objNextValue;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("root_response", objNextValue);
        return jSONObject;
    }

    @Override // f60.InterfaceC14448b
    /* renamed from: b */
    public boolean mo50868b(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return StringsKt.contains((CharSequence) contentType, (CharSequence) MimeType.JSON, true) || StringsKt.contains((CharSequence) contentType, (CharSequence) "text/javascript", true);
    }
}
