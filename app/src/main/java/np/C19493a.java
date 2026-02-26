package np;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

/* renamed from: np.a */
/* loaded from: classes4.dex */
public final class C19493a {

    /* renamed from: a */
    public static final C19493a f57157a = new C19493a();

    /* renamed from: a */
    public final String m62454a(Intent intent) {
        Uri data;
        Uri data2;
        String queryParameter = null;
        String queryParameter2 = (intent == null || (data2 = intent.getData()) == null) ? null : data2.getQueryParameter("afTraceInfo");
        if (TextUtils.isEmpty(queryParameter2)) {
            if (intent != null && (data = intent.getData()) != null) {
                queryParameter = data.getQueryParameter("af_trace_info");
            }
            queryParameter2 = queryParameter;
        }
        if (!TextUtils.isEmpty(queryParameter2)) {
            return queryParameter2;
        }
        if (intent != null && intent.hasExtra("afTraceInfo")) {
            queryParameter2 = intent.getStringExtra("afTraceInfo");
        }
        return (TextUtils.isEmpty(queryParameter2) && intent != null && intent.hasExtra("af_trace_info")) ? intent.getStringExtra("af_trace_info") : queryParameter2;
    }
}
