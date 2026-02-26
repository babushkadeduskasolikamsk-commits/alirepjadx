package p807z7;

import android.text.TextUtils;
import androidx.core.util.C1610e;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.aliexpress.service.utils.AbstractC8190i;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC8316d;
import com.bumptech.glide.load.model.GlideUrl;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import tv.C21937c;

/* renamed from: z7.b */
/* loaded from: classes4.dex */
public class C23345b implements InterfaceC8316d {

    /* renamed from: a */
    public final InterfaceC19693e.a f69490a;

    /* renamed from: b */
    public final GlideUrl f69491b;

    /* renamed from: c */
    public C23347d f69492c;

    /* renamed from: d */
    public InputStream f69493d;

    /* renamed from: e */
    public AbstractC19689b0 f69494e;

    /* renamed from: f */
    public volatile InterfaceC19693e f69495f;

    /* renamed from: g */
    public boolean f69496g;

    public C23345b(InterfaceC19693e.a aVar, GlideUrl glideUrl, C23347d c23347d, boolean z11) {
        this.f69490a = aVar;
        this.f69491b = glideUrl;
        this.f69492c = c23347d;
        this.f69496g = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m73870a(okhttp3.C19687a0 r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L20
            okhttp3.Protocol r3 = r3.m62855K()
            java.lang.String r3 = r3.getProtocol()
            java.lang.String r3 = r3.toLowerCase()
            java.lang.String r0 = "h2"
            boolean r1 = r3.contains(r0)
            if (r1 == 0) goto L17
            goto L21
        L17:
            java.lang.String r0 = "spdy"
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L20
            goto L21
        L20:
            r0 = 0
        L21:
            if (r0 != 0) goto L3b
            com.bumptech.glide.load.model.GlideUrl r3 = r2.f69491b
            java.lang.String r3 = r3.toStringUrl()
            com.bumptech.glide.load.model.GlideUrl r0 = r2.f69491b
            if (r0 == 0) goto L38
            if (r3 == 0) goto L38
            java.lang.String r0 = "https"
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L38
            return r0
        L38:
            java.lang.String r3 = "http"
            return r3
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p807z7.C23345b.m73870a(okhttp3.a0):java.lang.String");
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cancel() {
        InterfaceC19693e interfaceC19693e = this.f69495f;
        if (interfaceC19693e != null) {
            interfaceC19693e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void cleanup() throws IOException {
        try {
            InputStream inputStream = this.f69493d;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        AbstractC19689b0 abstractC19689b0 = this.f69494e;
        if (abstractC19689b0 != null) {
            abstractC19689b0.close();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public Class getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public DataSource getDataSource() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8316d
    public void loadData(Priority priority, InterfaceC8316d.a aVar) throws IOException {
        List list;
        C19770y.a aVarM63678l = new C19770y.a().m63678l(this.f69491b.toStringUrl());
        this.f69492c.f69506a.f42761a = System.currentTimeMillis();
        if (AbstractC4096a.m17282b()) {
            AbstractC8190i.m30867e("loadImg", "load url:" + this.f69491b.toStringUrl() + " && tag: " + this.f69492c.f69506a.f42773m + " && startTimeStamp:" + this.f69492c.f69506a.f42761a + priority.name(), new Object[0]);
        }
        for (Map.Entry<String, String> entry : this.f69491b.getHeaders().entrySet()) {
            String key = entry.getKey();
            if (key == null || !"User-Agent".equals(key)) {
                aVarM63678l.m63667a(key, entry.getValue());
            }
        }
        aVarM63678l.m63667a("User-Agent", "okhttp-3.0.1");
        C23347d c23347d = this.f69492c;
        if (c23347d != null && c23347d.m73878d() != null) {
            for (C1610e c1610e : this.f69492c.m73878d()) {
                if (!TextUtils.isEmpty((CharSequence) c1610e.f6275a) && !TextUtils.isEmpty((CharSequence) c1610e.f6276b)) {
                    aVarM63678l.m63667a((String) c1610e.f6275a, (String) c1610e.f6276b);
                }
            }
        }
        aVarM63678l.m63677k(this.f69492c.f69506a);
        this.f69495f = this.f69490a.mo62955a(aVarM63678l.m63668b());
        try {
            C19687a0 c19687a0Execute = FirebasePerfOkHttpClient.execute(this.f69495f);
            this.f69494e = c19687a0Execute.m62859a();
            Map mapM63267o = c19687a0Execute.m62868n().m63267o();
            this.f69492c.f69506a.f42765e = mapM63267o;
            if (this.f69496g && (list = (List) mapM63267o.get(AerWebViewHeaders.HEADER_KEY_CONTENT_TYPE)) != null && list.size() > 0) {
                String str = (String) list.get(0);
                if (!TextUtils.isEmpty(str) && !str.toLowerCase().contains("image")) {
                    throw new IOException("Invalid content-type:" + str);
                }
                this.f69492c.f69506a.f42777q = str;
            }
            this.f69492c.f69506a.f42767g = m73870a(c19687a0Execute);
            this.f69492c.f69506a.f42770j = c19687a0Execute.m62863g();
            if (!c19687a0Execute.m62851B0()) {
                throw new IOException("Request failed with code: " + c19687a0Execute.m62863g());
            }
            long jMo29879g = this.f69494e.mo29879g();
            this.f69492c.f69506a.f42771k = jMo29879g;
            InputStream inputStreamM70035b = C21937c.m70035b(new C23348e(this.f69494e.m62891a(), this.f69492c.f69506a), jMo29879g);
            this.f69493d = inputStreamM70035b;
            aVar.onDataReady(inputStreamM70035b);
        } catch (IOException e11) {
            aVar.onLoadFailed(e11);
        } catch (Exception e12) {
            aVar.onLoadFailed(new Exception("Fail load data", e12));
        }
    }
}
