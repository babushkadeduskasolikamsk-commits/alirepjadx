package p244g9;

import android.text.TextUtils;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p315j$.util.DesugarCollections;
import p326j9.AbstractC17461k;
import p808z8.C23353d;

/* renamed from: g9.e */
/* loaded from: classes4.dex */
public class C14787e implements C23353d.a {

    /* renamed from: i */
    public static C14787e f43708i = new C14787e();

    /* renamed from: a */
    public final String f43709a = "sampling_monitor_ut";

    /* renamed from: b */
    public final String f43710b = "sampling_monitor_ap";

    /* renamed from: c */
    public final String f43711c = "abtest_bucket";

    /* renamed from: d */
    public final String f43712d = "abtest_offline";

    /* renamed from: e */
    public Set f43713e = Collections.synchronizedSet(new HashSet());

    /* renamed from: f */
    public Set f43714f = Collections.synchronizedSet(new HashSet());

    /* renamed from: g */
    public Map f43715g = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: h */
    public Set f43716h = Collections.synchronizedSet(new HashSet());

    public C14787e() {
        C23353d.m73898h().m73905k("sampling_monitor_ut", this);
        C23353d.m73898h().m73905k("sampling_monitor_ap", this);
        C23353d.m73898h().m73905k("abtest_bucket", this);
        C23353d.m73898h().m73905k("abtest_offline", this);
        m51963g(this.f43713e, C23353d.m73898h().m73902g("sampling_monitor_ut"));
        m51963g(this.f43714f, C23353d.m73898h().m73902g("sampling_monitor_ap"));
        m51963g(this.f43716h, C23353d.m73898h().m73902g("abtest_offline"));
        m51962f("abtest_bucket", C23353d.m73898h().m73902g("abtest_bucket"));
        new C14783a().m51948b();
        C14786d.m51953c().m51955d();
    }

    /* renamed from: b */
    public static C14787e m51958b() {
        return f43708i;
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        Set set = "sampling_monitor_ut".equalsIgnoreCase(str) ? this.f43713e : "sampling_monitor_ap".equalsIgnoreCase(str) ? this.f43714f : "abtest_offline".equalsIgnoreCase(str) ? this.f43716h : null;
        if (set != null) {
            m51963g(set, str2);
        }
        if ("abtest_bucket".equalsIgnoreCase(str)) {
            m51962f("abtest_bucket", str2);
        }
    }

    /* renamed from: c */
    public MeasureSet m51959c(String str, String str2) {
        return (MeasureSet) this.f43715g.get(str + StringUtils.PROCESS_POSTFIX_DELIMITER + str2);
    }

    /* renamed from: d */
    public boolean m51960d(String str, String str2) {
        return m51959c(str, str2) != null;
    }

    /* renamed from: e */
    public boolean m51961e(EventType eventType, String str, String str2) {
        Set set = this.f43716h;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(eventType);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(str);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(str2);
        return set.contains(sb2.toString());
    }

    /* renamed from: f */
    public final void m51962f(String str, String str2) {
        Set<String> setKeySet;
        String[] strArrSplit;
        this.f43715g.clear();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONArray array = JSON.parseArray(str2);
            if (array != null) {
                for (int i11 = 0; i11 < array.size(); i11++) {
                    JSONObject jSONObject = (JSONObject) array.get(i11);
                    if (jSONObject != null) {
                        String string = jSONObject.getString("module");
                        String string2 = jSONObject.getString("mp");
                        JSONObject jSONObject2 = (JSONObject) jSONObject.get("buckets");
                        if (jSONObject2 != null && (setKeySet = jSONObject2.keySet()) != null) {
                            MeasureSet measureSetCreate = MeasureSet.create();
                            for (String str3 : setKeySet) {
                                String string3 = jSONObject2.getString(str3);
                                if (!TextUtils.isEmpty(string3) && (strArrSplit = string3.split(",")) != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (String str4 : strArrSplit) {
                                        try {
                                            arrayList.add(Double.valueOf(str4));
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    measureSetCreate.addMeasure(new Measure(str3, Double.valueOf(0.0d), arrayList));
                                }
                            }
                            this.f43715g.put(string + StringUtils.PROCESS_POSTFIX_DELIMITER + string2, measureSetCreate);
                            Metric metric = MetricRepo.getRepo().getMetric(string, string2);
                            if (metric != null) {
                                MetricRepo.getRepo().add(new Metric(string + "_abtest", string2, measureSetCreate, metric.getDimensionSet(), false));
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC17461k.m57062s("Parse Monitor Bucket error ", th2, new Object[0]);
        }
    }

    /* renamed from: g */
    public final void m51963g(Set set, String str) {
        String[] strArrSplit;
        if (set != null) {
            set.clear();
            if (TextUtils.isEmpty(str) || (strArrSplit = str.split(",")) == null || strArrSplit.length <= 0) {
                return;
            }
            set.addAll(Arrays.asList(strArrSplit));
        }
    }
}
