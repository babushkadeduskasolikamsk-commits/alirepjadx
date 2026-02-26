package anet.channel;

import android.text.TextUtils;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.Map;
import p409m5.AbstractC19039e;
import p409m5.InterfaceC19035a;
import p601s5.AbstractC21441n;

/* renamed from: anet.channel.c */
/* loaded from: classes.dex */
public final class C3010c {

    /* renamed from: e */
    public static Map f10919e = new HashMap();

    /* renamed from: f */
    public static final C3010c f10920f = new a().m14144f("[default]").m14141c("[default]").m14143e(ENV.ONLINE).m14139a();

    /* renamed from: a */
    public String f10921a;

    /* renamed from: b */
    public String f10922b;

    /* renamed from: c */
    public ENV f10923c = ENV.ONLINE;

    /* renamed from: d */
    public InterfaceC19035a f10924d;

    /* renamed from: anet.channel.c$a */
    public static class a {

        /* renamed from: a */
        public String f10925a;

        /* renamed from: b */
        public String f10926b;

        /* renamed from: c */
        public ENV f10927c = ENV.ONLINE;

        /* renamed from: d */
        public String f10928d;

        /* renamed from: e */
        public String f10929e;

        /* renamed from: a */
        public C3010c m14139a() {
            if (TextUtils.isEmpty(this.f10926b)) {
                throw new RuntimeException("appkey can not be null or empty!");
            }
            synchronized (C3010c.f10919e) {
                try {
                    for (C3010c c3010c : C3010c.f10919e.values()) {
                        if (c3010c.f10923c == this.f10927c && c3010c.f10922b.equals(this.f10926b)) {
                            ALog.m14365k("awcn.Config", "duplicated config exist!", null, "appkey", this.f10926b, "env", this.f10927c);
                            if (!TextUtils.isEmpty(this.f10925a)) {
                                C3010c.f10919e.put(this.f10925a, c3010c);
                            }
                            return c3010c;
                        }
                    }
                    C3010c c3010c2 = new C3010c();
                    c3010c2.f10922b = this.f10926b;
                    c3010c2.f10923c = this.f10927c;
                    if (TextUtils.isEmpty(this.f10925a)) {
                        c3010c2.f10921a = AbstractC21441n.m68856e(this.f10926b, "$", this.f10927c.toString());
                    } else {
                        c3010c2.f10921a = this.f10925a;
                    }
                    if (TextUtils.isEmpty(this.f10929e)) {
                        c3010c2.f10924d = AbstractC19039e.m61044a().mo61043b(this.f10928d);
                    } else {
                        c3010c2.f10924d = AbstractC19039e.m61044a().mo61042a(this.f10929e);
                    }
                    synchronized (C3010c.f10919e) {
                        C3010c.f10919e.put(c3010c2.f10921a, c3010c2);
                    }
                    return c3010c2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* renamed from: b */
        public a m14140b(String str) {
            this.f10929e = str;
            return this;
        }

        /* renamed from: c */
        public a m14141c(String str) {
            this.f10926b = str;
            return this;
        }

        /* renamed from: d */
        public a m14142d(String str) {
            this.f10928d = str;
            return this;
        }

        /* renamed from: e */
        public a m14143e(ENV env) {
            this.f10927c = env;
            return this;
        }

        /* renamed from: f */
        public a m14144f(String str) {
            this.f10925a = str;
            return this;
        }
    }

    /* renamed from: j */
    public static C3010c m14134j(String str, ENV env) {
        synchronized (f10919e) {
            try {
                for (C3010c c3010c : f10919e.values()) {
                    if (c3010c.f10923c == env && c3010c.f10922b.equals(str)) {
                        return c3010c;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public static C3010c m14135k(String str) {
        C3010c c3010c;
        synchronized (f10919e) {
            c3010c = (C3010c) f10919e.get(str);
        }
        return c3010c;
    }

    /* renamed from: i */
    public String m14136i() {
        return this.f10922b;
    }

    /* renamed from: l */
    public ENV m14137l() {
        return this.f10923c;
    }

    /* renamed from: m */
    public InterfaceC19035a m14138m() {
        return this.f10924d;
    }

    public String toString() {
        return this.f10921a;
    }
}
