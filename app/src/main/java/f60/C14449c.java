package f60;

import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import e60.AbstractC14173b;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: f60.c */
/* loaded from: classes5.dex */
public final class C14449c {

    /* renamed from: b */
    public static final a f42753b = new a(null);

    /* renamed from: a */
    public final List f42754a;

    /* renamed from: f60.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C14449c(List responseTypeConverters) {
        Intrinsics.checkNotNullParameter(responseTypeConverters, "responseTypeConverters");
        this.f42754a = responseTypeConverters;
    }

    /* renamed from: a */
    public final JSONObject m50869a(InputStream inputStream, String str, String str2) throws JSONException, VKApiExecutionException {
        Object next;
        JSONObject jSONObjectMo50867a;
        if (inputStream == null) {
            return null;
        }
        if (str != null) {
            try {
                Iterator it = this.f42754a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((InterfaceC14448b) next).mo50868b(str)) {
                        break;
                    }
                }
                InterfaceC14448b interfaceC14448b = (InterfaceC14448b) next;
                jSONObjectMo50867a = interfaceC14448b == null ? null : interfaceC14448b.mo50867a(inputStream);
            } catch (JSONException e11) {
                throw new VKApiExecutionException(-2, str2 == null ? "no_path" : str2, true, '[' + ((Object) str2) + "] " + ((Object) e11.getLocalizedMessage()), null, null, null, null, 0, 496, null);
            }
        }
        if (jSONObjectMo50867a != null) {
            return jSONObjectMo50867a;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("root_response", AbstractC14173b.m50128b(inputStream, null, 1, null));
        return jSONObject;
    }
}
