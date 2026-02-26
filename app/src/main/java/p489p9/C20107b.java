package p489p9;

import android.support.v4.media.AbstractC0272a;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import p315j$.util.DesugarCollections;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p773y8.C23156d;
import p808z8.AbstractC23361l;

/* renamed from: p9.b */
/* loaded from: classes4.dex */
public class C20107b extends AbstractC23361l {

    /* renamed from: c */
    public static C20107b f59019c;

    /* renamed from: d */
    public static final String[] f59020d = {"ap_stat", "ap_counter", "ap_alarm"};

    /* renamed from: a */
    public Map f59021a = DesugarCollections.synchronizedMap(new HashMap(3));

    /* renamed from: b */
    public int f59022b;

    public C20107b() {
        m64494q();
        for (EventType eventType : EventType.values()) {
            Class cls = eventType.getCls();
            m64482d(C23156d.m73331o().m73375l().m15070i(cls, null, "module,mp ASC ", -1));
            try {
                AbstractC0272a.m854a(cls.newInstance());
                throw null;
            } catch (Exception unused) {
                this.f59021a.put(eventType, null);
            }
        }
    }

    /* renamed from: h */
    public static C20107b m64478h() {
        if (f59019c == null) {
            synchronized (C20107b.class) {
                try {
                    if (f59019c == null) {
                        f59019c = new C20107b();
                    }
                } finally {
                }
            }
        }
        return f59019c;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return f59020d;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: b */
    public void mo64480b(String str) {
        super.mo64480b(str);
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public void mo64481c(String str, Map map) {
        AbstractC17461k.m57049f("", "namespace", str, "config:", map);
        if (AbstractC17472v.m57097e(str) || map == null) {
            return;
        }
        new ArrayList();
        EventType eventTypeByNameSpace = EventType.getEventTypeByNameSpace(str);
        Class cls = eventTypeByNameSpace.getCls();
        try {
            if (map.containsKey("event_type")) {
                m64492o(cls, JSON.parseObject((String) map.get("event_type")));
                map.remove("event_type");
                throw null;
            }
            try {
                AbstractC0272a.m854a(cls.newInstance());
                eventTypeByNameSpace.getDefaultSampling();
                throw null;
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            AbstractC17461k.m57052i("", "parse config error", th2);
        }
    }

    /* renamed from: d */
    public final AbstractC20106a m64482d(List list) {
        int size = list.size();
        if (size > 0) {
            AbstractC0272a.m854a(list.get(0));
            throw null;
        }
        if (size > 0) {
            AbstractC0272a.m854a(list.remove(0));
            AbstractC17461k.m57049f("remove root element", new Object[0]);
        } else {
            AbstractC17461k.m57063t("cannot found the root element", new Object[0]);
        }
        return null;
    }

    /* renamed from: e */
    public boolean m64483e(String str, String str2, Boolean bool, Map map) {
        return m64487j(str, str2, bool, map);
    }

    /* renamed from: f */
    public boolean m64484f(EventType eventType, String str, String str2) {
        return m64490m(eventType, str, str2, null);
    }

    /* renamed from: g */
    public boolean m64485g(EventType eventType, String str, String str2, Map map) {
        return m64490m(eventType, str, str2, map);
    }

    /* renamed from: i */
    public int m64486i() {
        return this.f59022b;
    }

    /* renamed from: j */
    public boolean m64487j(String str, String str2, Boolean bool, Map map) {
        AbstractC0272a.m854a(this.f59021a.get(EventType.ALARM));
        return false;
    }

    /* renamed from: k */
    public boolean m64488k(String str, String str2) {
        AbstractC0272a.m854a(this.f59021a.get(EventType.STAT));
        return false;
    }

    /* renamed from: l */
    public boolean m64489l(EventType eventType, String str, String str2) {
        if (m64491n(eventType, str, str2)) {
            return true;
        }
        AbstractC0272a.m854a(this.f59021a.get(eventType));
        return false;
    }

    /* renamed from: m */
    public boolean m64490m(EventType eventType, String str, String str2, Map map) {
        AbstractC0272a.m854a(this.f59021a.get(eventType));
        AbstractC17461k.m57049f("eventTypeSample  ==null", new Object[0]);
        return false;
    }

    /* renamed from: n */
    public final boolean m64491n(EventType eventType, String str, String str2) {
        if (eventType != null && eventType == EventType.COUNTER && "AppMonitor".equalsIgnoreCase(str)) {
            return "upload_traffic".equalsIgnoreCase(str2) || "tnet_request_send".equalsIgnoreCase(str2);
        }
        return false;
    }

    /* renamed from: o */
    public final AbstractC20106a m64492o(Class cls, JSONObject jSONObject) {
        try {
            AbstractC0272a.m854a(cls.newInstance());
            if (jSONObject.containsKey("offline")) {
                jSONObject.getString("offline");
                throw null;
            }
            if (!jSONObject.containsKey(IWaStat.KEY_CHECK_PARAM)) {
                return null;
            }
            jSONObject.getIntValue(IWaStat.KEY_CHECK_PARAM);
            throw null;
        } catch (Throwable unused) {
            AbstractC17461k.m57052i("new AppMonitorConfig error", new Object[0]);
            return null;
        }
    }

    /* renamed from: p */
    public void m64493p(EventType eventType, int i11) {
        AbstractC0272a.m854a(this.f59021a.get(eventType));
        AbstractC17461k.m57049f("setSampling end", new Object[0]);
    }

    /* renamed from: q */
    public void m64494q() {
        this.f59022b = new Random(System.currentTimeMillis()).nextInt(10000);
    }
}
