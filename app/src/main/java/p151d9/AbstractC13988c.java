package p151d9;

import com.alibaba.analytics.core.model.Log;
import java.util.HashMap;
import p262h9.C15069d;

/* renamed from: d9.c */
/* loaded from: classes4.dex */
public abstract class AbstractC13988c {

    /* renamed from: a */
    public static boolean f41487a = false;

    /* renamed from: b */
    public static int f41488b;

    /* renamed from: a */
    public static void m49529a(long j11) {
        HashMap map = new HashMap();
        map.put("type", "" + f41488b);
        map.put("time", "" + j11);
        C15069d.m52635o().m52636f(new Log("UT_ANALYTICS", "19999", "IPV6_DETECT", "", "", map));
    }

    /* renamed from: b */
    public static void m49530b(int i11, long j11) {
        HashMap map = new HashMap();
        map.put("errorCode", "" + i11);
        map.put("time", "" + j11);
        map.put("type", "" + f41488b);
        C15069d.m52635o().m52636f(new Log("UT_ANALYTICS", "19999", "IPV6_ERROR", "", "", map));
    }

    /* renamed from: c */
    public static void m49531c(boolean z11, int i11, long j11) {
        if (f41487a) {
            return;
        }
        f41487a = true;
        HashMap map = new HashMap();
        if (z11) {
            map.put("success", "1");
        } else {
            map.put("success", "0");
            map.put("errorCode", "" + i11);
        }
        map.put("time", "" + j11);
        map.put("type", "" + f41488b);
        C15069d.m52635o().m52636f(new Log("UT_ANALYTICS", "19999", "IPV6_INIT", "", "", map));
    }

    /* renamed from: d */
    public static void m49532d(int i11) {
        f41488b = i11;
    }
}
