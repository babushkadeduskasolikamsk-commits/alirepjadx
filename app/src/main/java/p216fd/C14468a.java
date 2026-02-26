package p216fd;

import com.aliexpress.aer.aernetwork.businessresult.data.MixerResponseBody;
import com.aliexpress.aer.aernetwork.businessresult.data.ResponseBody;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import kotlin.jvm.internal.Intrinsics;
import tf.C21853a;

/* renamed from: fd.a */
/* loaded from: classes.dex */
public final class C14468a {

    /* renamed from: a */
    public static final C14468a f42813a = new C14468a();

    /* renamed from: b */
    public static final Gson f42814b = new C12364d().m44616a(C21853a.f64909a).m44618c();

    /* renamed from: a */
    public final String m50933a(Object obj) {
        return f42814b.m44593w(obj);
    }

    /* renamed from: b */
    public final Object m50934b(Reader reader, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ResponseBody responseBody = (ResponseBody) (reader == null ? null : f42814b.m44583l(reader, TypeToken.m44862c(ResponseBody.class, type).m44864e()));
        if (responseBody != null) {
            return responseBody.getBody();
        }
        return null;
    }

    /* renamed from: c */
    public final MixerResponseBody m50935c(Reader reader, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (MixerResponseBody) (reader == null ? null : f42814b.m44583l(reader, TypeToken.m44862c(MixerResponseBody.class, type).m44864e()));
    }
}
