package xb0;

import android.content.Context;
import com.taobao.orange.OConstant;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import mb0.C19087b;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONException;
import org.json.JSONObject;
import yb0.AbstractC23178d;
import yb0.C23175a;
import yb0.C23177c;

/* renamed from: xb0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC22957a implements InterfaceC22958b, InterfaceC22959c {

    /* renamed from: f */
    public static volatile boolean f68130f;

    /* renamed from: g */
    public static volatile boolean f68131g;

    /* renamed from: h */
    public static AtomicBoolean f68132h = new AtomicBoolean(false);

    /* renamed from: a */
    public C23175a f68133a;

    /* renamed from: b */
    public Context f68134b;

    /* renamed from: c */
    public volatile boolean f68135c;

    /* renamed from: d */
    public Future f68136d;

    /* renamed from: e */
    public String f68137e;

    /* renamed from: xb0.a$a */
    public class a extends AbstractC23178d {

        /* renamed from: b */
        public final /* synthetic */ Map f68138b;

        /* renamed from: c */
        public final /* synthetic */ byte[] f68139c;

        public a(Map map, byte[] bArr) {
            this.f68138b = map;
            this.f68139c = bArr;
        }

        @Override // yb0.AbstractC23178d
        /* renamed from: a */
        public byte[] mo72782a() {
            return this.f68139c;
        }
    }

    public AbstractC22957a(C23175a c23175a, Context context) {
        this.f68133a = c23175a;
        if (c23175a != null) {
            this.f68137e = c23175a.f68793e;
        }
        this.f68134b = context;
        if (context == null || !f68132h.compareAndSet(false, true)) {
            return;
        }
        f68131g = AbstractC19213c.m61574g(this.f68134b);
        f68130f = AbstractC19213c.m61575h(this.f68134b);
        TBSdkLog.m61551i("mtopsdk.AbstractCallImpl", this.f68137e, "isDebugApk=" + f68131g + ",isOpenMock=" + f68130f);
    }

    @Override // xb0.InterfaceC22958b
    /* renamed from: b */
    public C23175a mo72779b() {
        return this.f68133a;
    }

    @Override // xb0.InterfaceC22958b
    public void cancel() {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.AbstractCallImpl", "try to cancel call.");
        }
        this.f68135c = true;
        Future future = this.f68136d;
        if (future != null) {
            future.cancel(true);
        }
    }

    /* renamed from: d */
    public C23177c m72780d(C23175a c23175a, int i11, String str, Map map, byte[] bArr, NetworkStats networkStats) {
        return new C23177c.b().m73484f(c23175a).m73481c(i11).m73483e(str).m73482d(map).m73479a(new a(map, bArr)).m73485g(networkStats).m73480b();
    }

    /* renamed from: e */
    public C19087b m72781e(String str) throws JSONException, IOException {
        C19087b c19087b;
        Exception e11;
        if (str == null) {
            TBSdkLog.m61547e("mtopsdk.AbstractCallImpl", this.f68137e, "[getMockResponse] apiName is null!");
            return null;
        }
        if (this.f68134b == null) {
            TBSdkLog.m61547e("mtopsdk.AbstractCallImpl", this.f68137e, "[getMockResponse] mContext is null!");
            return null;
        }
        try {
            byte[] bArrM61579l = AbstractC19213c.m61579l(this.f68134b.getFilesDir().getCanonicalPath() + "/mock/deMock/" + str + ".json");
            if (bArrM61579l == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArrM61579l));
                c19087b = new C19087b();
                try {
                    c19087b.f55567a = str;
                    String strOptString = jSONObject.optString("mock_body");
                    if (strOptString != null) {
                        c19087b.f55570d = strOptString.getBytes(OConstant.UTF_8);
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("response_header");
                    if (jSONObjectOptJSONObject != null) {
                        c19087b.f55569c = new HashMap();
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String string = jSONObjectOptJSONObject.getString(next);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(string);
                            c19087b.f55569c.put(next, arrayList);
                        }
                    }
                    String strOptString2 = jSONObject.optString("response_status");
                    if (strOptString2 != null) {
                        c19087b.f55568b = Integer.parseInt(strOptString2);
                    }
                    return c19087b;
                } catch (Exception e12) {
                    e11 = e12;
                    TBSdkLog.m61548f("mtopsdk.AbstractCallImpl", this.f68137e, "[getMockData] get MockData error.api=" + str, e11);
                    return c19087b;
                }
            } catch (Exception e13) {
                c19087b = null;
                e11 = e13;
            }
        } catch (IOException e14) {
            TBSdkLog.m61548f("mtopsdk.AbstractCallImpl", this.f68137e, "[getMockResponse] parse ExternalFilesDir/mock/deMock/" + str + ".json filePath error.", e14);
            return null;
        }
    }
}
