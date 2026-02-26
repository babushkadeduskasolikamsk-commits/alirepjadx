package p502q;

import android.content.Context;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.InterfaceC13869b;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* renamed from: q.g */
/* loaded from: classes3.dex */
public class C20320g implements InterfaceC13869b {
    public static final int APP_STATUS = 1;
    public static final int LOADURL_STATUS = 3;
    public static final int WEBVIEW_STATUS = 2;

    /* renamed from: g */
    public static String f59785g = "g";

    /* renamed from: h */
    public static boolean f59786h = false;

    /* renamed from: i */
    public static C20320g f59787i;

    /* renamed from: f */
    public HashMap f59793f;
    public float cpu_app = 0.0f;
    public float mem_app = 0.0f;
    public float cpu_webview = 0.0f;
    public float mem_webview = 0.0f;

    /* renamed from: a */
    public long f59788a = 0;

    /* renamed from: b */
    public long f59789b = 0;
    public float cpu_loadurl = 0.0f;
    public float mem_loadurl = 0.0f;

    /* renamed from: c */
    public long f59790c = 0;

    /* renamed from: d */
    public long f59791d = 0;

    /* renamed from: e */
    public boolean f59792e = false;

    public static C20320g getInstance() {
        if (f59787i == null) {
            synchronized (C20323j.class) {
                f59787i = new C20320g();
            }
        }
        return f59787i;
    }

    public static boolean isOpenLocPerformanceMonitor() {
        return f59786h;
    }

    public static void setOpenLocPerformanceMonitor(boolean z11) {
        f59786h = z11;
    }

    public HashMap<String, Object> getMonitorData() {
        return this.f59793f;
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        if (3009 == i11) {
            setCpuAndMemery(C14319a.f42267y, 1);
            return null;
        }
        if (3008 == i11) {
            this.f59788a = System.currentTimeMillis();
            return null;
        }
        if (3010 == i11) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f59790c = jCurrentTimeMillis;
            this.f59789b = jCurrentTimeMillis - this.f59788a;
            setCpuAndMemery(C14319a.f42267y, 2);
            return null;
        }
        if (1001 == i11) {
            this.f59790c = System.currentTimeMillis();
            return null;
        }
        if (1002 != i11) {
            return null;
        }
        try {
            this.f59791d = System.currentTimeMillis() - this.f59790c;
            setCpuAndMemery(C14319a.f42267y, 3);
            InterfaceC17370c interfaceC17370c = c13868a.f41215a;
            InterfaceC17370c.f50315i0.clear();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void reset() {
        this.cpu_app = 0.0f;
        this.mem_app = 0.0f;
        this.cpu_webview = 0.0f;
        this.mem_webview = 0.0f;
        this.f59789b = 0L;
        this.cpu_loadurl = 0.0f;
        this.mem_loadurl = 0.0f;
        this.f59791d = 0L;
        this.f59792e = false;
    }

    public void setCpuAndMemery(Context context, int i11) {
        if (!isOpenLocPerformanceMonitor()) {
            AbstractC14671l.m51719a(f59785g, "非debug状态，不开启性能数据采集模式");
            return;
        }
        if (i11 == 1) {
            this.cpu_app = 0.0f;
            this.mem_app = 0.0f;
        } else if (i11 == 2) {
            this.cpu_webview = 0.0f;
            this.mem_webview = 0.0f;
        } else if (i11 == 3) {
            this.cpu_loadurl = 0.0f;
            this.mem_loadurl = 0.0f;
        }
        this.f59792e = true;
    }

    public void setMonitorData(HashMap<String, Object> map) {
        this.f59793f = map;
        setCpuAndMemery(C14319a.f42267y, 3);
    }

    public String toString() {
        if (!this.f59792e) {
            AbstractC14671l.m51719a(f59785g, "性能数据未初始化");
            return null;
        }
        try {
            String jSONString = JSON.toJSONString(getInstance());
            AbstractC14671l.m51719a(f59785g, "data: " + jSONString);
            return jSONString;
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC14671l.m51719a(f59785g, "性能数据采集失败，json解析异常 json 解析异常：" + e11.getMessage());
            return null;
        }
    }
}
