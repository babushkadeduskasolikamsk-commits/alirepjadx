package android.taobao.windvane.cache;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.nio.ByteBuffer;
import p004a0.C0006a;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14663d;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.cache.a */
/* loaded from: classes.dex */
public class C0288a {

    /* renamed from: c */
    public static C0288a f717c;

    /* renamed from: a */
    public WVFileCache f718a;

    /* renamed from: b */
    public WVFileCache f719b;

    /* renamed from: c */
    public static synchronized C0288a m914c() {
        try {
            if (f717c == null) {
                f717c = new C0288a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f717c;
    }

    /* renamed from: a */
    public final boolean m915a() {
        return this.f718a == null || this.f719b == null;
    }

    /* renamed from: b */
    public String m916b(boolean z11) {
        if (m915a()) {
            return null;
        }
        return z11 ? this.f719b.m909h() : this.f718a.m909h();
    }

    /* renamed from: d */
    public synchronized void m917d(Context context, String str, int i11) {
        try {
            if (context == null) {
                throw new NullPointerException("CacheManager init error, context is null");
            }
            AbstractC14671l.m51719a("WVCacheManager", "start init.");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                WMLPrefetch.getInstance().registerHandler(new C0006a());
            } catch (Throwable th2) {
                AbstractC14671l.m51722d("WVCacheManager", "failed to call prefetch: " + th2.getMessage());
            }
            if (this.f718a == null) {
                this.f718a = C0290c.m922b().m923a(str, "wvcache", 250, true);
                this.f719b = C0290c.m922b().m923a(str, "wvimage", 300, true);
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVCacheManager", "init finish.  cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: e */
    public boolean m918e(String str) {
        if (!str.contains("_wvcrc=")) {
            return false;
        }
        Uri uri = Uri.parse(str);
        return (uri != null && uri.isHierarchical() && TextUtils.isEmpty(uri.getQueryParameter("_wvcrc=")) && "0".equals(uri.getQueryParameter("_wvcrc="))) ? false : true;
    }

    /* renamed from: f */
    public boolean m919f(C0291d c0291d, byte[] bArr) {
        if (m915a()) {
            return false;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (AbstractC14660a.m51667d(c0291d.f726d)) {
            return this.f719b.m913l(c0291d, byteBufferWrap);
        }
        String strM51689e = AbstractC14663d.m51689e(bArr);
        if (strM51689e == null) {
            return false;
        }
        c0291d.f727e = strM51689e;
        return this.f718a.m913l(c0291d, byteBufferWrap);
    }
}
