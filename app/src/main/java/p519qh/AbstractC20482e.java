package p519qh;

import android.net.Uri;
import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: qh.e */
/* loaded from: classes.dex */
public abstract class AbstractC20482e {
    /* renamed from: a */
    public static final String m65484a(Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        if (!request.getOptions().contains(Options.UNIQUE)) {
            return request.getKey();
        }
        return request.getKey() + UUID.randomUUID();
    }

    /* renamed from: b */
    public static final String m65485b(Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        Uri.Builder builderPath = new Uri.Builder().authority(request.getDomain()).scheme(request.getProtocol().toString()).path(request.getPath());
        for (Map.Entry<String, String> entry : request.getQueryParams().entrySet()) {
            builderPath.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderPath.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: c */
    public static final boolean m65486c(Request request) {
        Intrinsics.checkNotNullParameter(request, "<this>");
        return !Intrinsics.areEqual(request.getResponseClass(), Unit.class);
    }
}
