package com.p117my.tracker.obfuscated;

import android.text.TextUtils;
import com.p117my.tracker.MyTrackerConfig;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19770y;

/* renamed from: com.my.tracker.obfuscated.g0 */
/* loaded from: classes5.dex */
public final class C12666g0 extends AbstractC12719t<String> {

    /* renamed from: a */
    final MyTrackerConfig.OkHttpClientProvider f37996a;

    public C12666g0(MyTrackerConfig.OkHttpClientProvider okHttpClientProvider) {
        this.f37996a = okHttpClientProvider;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // com.p117my.tracker.obfuscated.AbstractC12719t
    /* renamed from: a */
    public AbstractC12719t.b<String> mo46050a(String str) {
        Throwable th2;
        C19687a0 c19687a0Execute;
        AbstractC12719t.b<String> bVarM46422c = AbstractC12719t.b.m46422c();
        try {
            C12728v0.m46439a("OkHttpGetRequest: send request to " + str);
            c19687a0Execute = this.f37996a.getOkHttpClient().mo62955a(new C19770y.a().m63678l(str).m63670d().m63668b()).execute();
            try {
                int iM62863g = c19687a0Execute.m62863g();
                if (iM62863g == 200) {
                    C12728v0.m46439a("OkHttpGetRequest: response successfully received");
                    bVarM46422c.f38355a = true;
                } else {
                    C12728v0.m46439a("OkHttpGetRequest error: response code " + iM62863g);
                    bVarM46422c.f38355a = false;
                }
                if (iM62863g == 200) {
                    C12728v0.m46439a("OkHttpGetRequest: processing server response");
                    AbstractC19689b0 abstractC19689b0M62859a = c19687a0Execute.m62859a();
                    ?? M62895k = abstractC19689b0M62859a != null ? abstractC19689b0M62859a.m62895k() : 0;
                    if (TextUtils.isEmpty(M62895k)) {
                        C12728v0.m46439a("OkHttpGetRequest: response data is empty");
                    } else {
                        bVarM46422c.f38356b = M62895k;
                    }
                }
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    C12728v0.m46440a("OkHttpGetRequest error: error while sending data", th2);
                    bVarM46422c.f38355a = false;
                    bVarM46422c.f38357c = "OkHttpGetRequest error: error while sending data";
                    return bVarM46422c;
                } finally {
                    if (c19687a0Execute != null) {
                        c19687a0Execute.close();
                    }
                }
            }
        } catch (Throwable th4) {
            th2 = th4;
            c19687a0Execute = null;
        }
        return bVarM46422c;
    }
}
