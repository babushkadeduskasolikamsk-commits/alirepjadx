package ao;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.webview.data.pojo.Whitelist;
import com.taobao.orange.OConstant;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p745xh.C22991a;

/* renamed from: ao.b */
/* loaded from: classes4.dex */
public final class C3078b {

    /* renamed from: a */
    public static final a f11226a = new a(null);

    /* renamed from: ao.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final JSONArray m14440a(String str) {
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("app_whitelist");
        if (jSONObjectM72853l == null) {
            return null;
        }
        return jSONObjectM72853l.getJSONArray(str);
    }

    /* renamed from: b */
    public final Whitelist m14441b() {
        return new Whitelist(m14442c(OConstant.SYSKEY_PROBE_HOSTS), m14442c("schemes"));
    }

    /* renamed from: c */
    public final Set m14442c(String str) {
        JSONArray jSONArrayM14440a = m14440a(str);
        if (jSONArrayM14440a == null) {
            return SetsKt.emptySet();
        }
        int size = jSONArrayM14440a.size();
        String[] strArr = new String[size];
        for (int i11 = 0; i11 < size; i11++) {
            strArr[i11] = jSONArrayM14440a.getString(i11);
        }
        return SetsKt.setOf((Object[]) strArr);
    }
}
