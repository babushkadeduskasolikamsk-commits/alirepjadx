package com.p117my.tracker.obfuscated;

import android.text.TextUtils;
import com.p117my.tracker.MyTrackerConfig;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19767v;
import okhttp3.C19770y;

/* renamed from: com.my.tracker.obfuscated.h0 */
/* loaded from: classes5.dex */
public final class C12671h0 extends AbstractC12719t<String> {

    /* renamed from: d */
    static final C19767v f38007d = C19767v.m63548g("application/octet-stream");

    /* renamed from: a */
    final AbstractC12719t.a f38008a;

    /* renamed from: b */
    final MyTrackerConfig.OkHttpClientProvider f38009b;

    /* renamed from: c */
    final boolean f38010c;

    public C12671h0(AbstractC12719t.a aVar, MyTrackerConfig.OkHttpClientProvider okHttpClientProvider, boolean z11) {
        this.f38008a = aVar;
        this.f38009b = okHttpClientProvider;
        this.f38010c = z11;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.p117my.tracker.obfuscated.AbstractC12719t
    /* renamed from: a */
    public AbstractC12719t.b<String> mo46050a(String str) {
        C19687a0 c19687a0Execute;
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        AbstractC12719t.b<String> bVarM46422c = AbstractC12719t.b.m46422c();
        C19687a0 c19687a0 = null;
        try {
            C12728v0.m46439a("OkHttpPostRequest: send request to " + str);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    if (this.f38010c) {
                        C12728v0.m46439a("OkHttpPostRequest: populating post request body using gzip");
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            this.f38008a.mo46259a(gZIPOutputStream);
                            gZIPOutputStream.finish();
                        } catch (Throwable th2) {
                            th = th2;
                            if (gZIPOutputStream != null) {
                                gZIPOutputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            throw th;
                        }
                    } else {
                        C12728v0.m46439a("OkHttpPostRequest: populating post request body without using gzip");
                        this.f38008a.mo46259a(byteArrayOutputStream);
                        byteArrayOutputStream.flush();
                        gZIPOutputStream = null;
                    }
                    C19770y c19770yM63668b = new C19770y.a().m63678l(str).m63671e("Content-Encoding", "gzip").m63674h(AbstractC19771z.create(byteArrayOutputStream.toByteArray(), f38007d)).m63668b();
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    byteArrayOutputStream.close();
                    c19687a0Execute = this.f38009b.getOkHttpClient().mo62955a(c19770yM63668b).execute();
                    try {
                        int iM62863g = c19687a0Execute.m62863g();
                        if (iM62863g == 200 || iM62863g == 204) {
                            C12728v0.m46439a("OkHttpPostRequest: response successfully received");
                            bVarM46422c.f38355a = true;
                        } else {
                            C12728v0.m46439a("OkHttpPostRequest error: response code " + iM62863g);
                            bVarM46422c.f38355a = false;
                        }
                        if (iM62863g == 200) {
                            C12728v0.m46439a("OkHttpPostRequest: processing server response");
                            AbstractC19689b0 abstractC19689b0M62859a = c19687a0Execute.m62859a();
                            ?? M62895k = abstractC19689b0M62859a != null ? abstractC19689b0M62859a.m62895k() : 0;
                            if (TextUtils.isEmpty(M62895k)) {
                                C12728v0.m46439a("OkHttpPostRequest: response data is empty");
                            } else {
                                bVarM46422c.f38356b = M62895k;
                            }
                        }
                    } catch (Throwable th3) {
                        c19687a0 = c19687a0Execute;
                        th = th3;
                        try {
                            C12728v0.m46440a("OkHttpPostRequest error: error while sending data", th);
                            bVarM46422c.f38355a = false;
                            bVarM46422c.f38357c = "OkHttpPostRequest error: error while sending data";
                            if (c19687a0 != null) {
                                c19687a0Execute = c19687a0;
                                c19687a0Execute.close();
                            }
                            return bVarM46422c;
                        } catch (Throwable th4) {
                            if (c19687a0 != null) {
                                c19687a0.close();
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        c19687a0Execute.close();
        return bVarM46422c;
    }
}
