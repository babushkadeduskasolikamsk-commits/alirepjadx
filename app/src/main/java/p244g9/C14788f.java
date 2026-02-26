package p244g9;

import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.HashMap;

/* renamed from: g9.f */
/* loaded from: classes4.dex */
public class C14788f {

    /* renamed from: g */
    public static HashMap f43717g;

    /* renamed from: h */
    public static int f43718h;

    /* renamed from: i */
    public static int f43719i;

    /* renamed from: j */
    public static int f43720j;

    /* renamed from: k */
    public static int f43721k;

    /* renamed from: l */
    public static int f43722l;

    /* renamed from: m */
    public static int f43723m;

    /* renamed from: n */
    public static int f43724n;

    /* renamed from: o */
    public static int f43725o;

    /* renamed from: p */
    public static int f43726p;

    /* renamed from: q */
    public static int f43727q;

    /* renamed from: r */
    public static int f43728r;

    /* renamed from: s */
    public static int f43729s;

    /* renamed from: a */
    public String f43730a;

    /* renamed from: b */
    public EventType f43731b;

    /* renamed from: c */
    public String f43732c;

    /* renamed from: d */
    public Double f43733d;

    /* renamed from: e */
    public DimensionValueSet f43734e;

    /* renamed from: f */
    public MeasureValueSet f43735f;

    static {
        HashMap map = new HashMap();
        f43717g = map;
        f43718h = 1;
        f43719i = 2;
        f43720j = 3;
        f43721k = 4;
        f43722l = 5;
        f43723m = 6;
        f43724n = 7;
        f43725o = 8;
        f43726p = 9;
        f43727q = 10;
        f43728r = 11;
        f43729s = 12;
        map.put(1, "sampling_monitor");
        f43717g.put(Integer.valueOf(f43719i), "db_clean");
        f43717g.put(Integer.valueOf(f43722l), "db_monitor");
        f43717g.put(Integer.valueOf(f43720j), "upload_failed");
        f43717g.put(Integer.valueOf(f43721k), "upload_traffic");
        f43717g.put(Integer.valueOf(f43723m), "config_arrive");
        f43717g.put(Integer.valueOf(f43724n), "tnet_request_send");
        f43717g.put(Integer.valueOf(f43725o), "tnet_create_session");
        f43717g.put(Integer.valueOf(f43726p), "tnet_request_timeout");
        f43717g.put(Integer.valueOf(f43727q), "tent_request_error");
        f43717g.put(Integer.valueOf(f43728r), "datalen_overflow");
        f43717g.put(Integer.valueOf(f43729s), "logs_timeout");
    }

    public C14788f(String str, String str2, Double d11) {
        this.f43731b = null;
        this.f43730a = str;
        this.f43732c = str2;
        this.f43733d = d11;
        this.f43731b = EventType.COUNTER;
    }

    /* renamed from: a */
    public static C14788f m51964a(int i11, String str, Double d11) {
        return new C14788f(m51965b(i11), str, d11);
    }

    /* renamed from: b */
    public static String m51965b(int i11) {
        return (String) f43717g.get(Integer.valueOf(i11));
    }

    public String toString() {
        return "SelfMonitorEvent{arg='" + this.f43732c + "', monitorPoint='" + this.f43730a + "', type=" + this.f43731b + ", value=" + this.f43733d + ", dvs=" + this.f43734e + ", mvs=" + this.f43735f + '}';
    }
}
