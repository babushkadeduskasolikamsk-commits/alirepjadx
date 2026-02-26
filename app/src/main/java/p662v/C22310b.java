package p662v;

import android.text.TextUtils;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: v.b */
/* loaded from: classes.dex */
public class C22310b {
    public static final String ZCACHE_INFO = "X-ZCache-Info";
    public String encoding;
    public Map<String, String> headers;
    public InputStream inputStream;
    public boolean isSuccess = false;
    public String mimeType;

    public void insertZCacheInfo(String str, long j11, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "0";
        }
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        this.headers.put(ZCACHE_INFO, str + "_" + j11 + "_" + str2);
    }
}
