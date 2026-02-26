package com.alibaba.aliexpress.gundam.ocean;

import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConstant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import p210f7.C14450a;
import p374ku.C18780e;

/* loaded from: classes.dex */
public class GdmDnsDispatcher {

    /* renamed from: i */
    public static GdmDnsDispatcher f13833i;

    /* renamed from: f */
    public String f13839f;

    /* renamed from: h */
    public String f13841h;

    /* renamed from: a */
    public List f13834a = new LinkedList();

    /* renamed from: b */
    public Map f13835b = new HashMap();

    /* renamed from: c */
    public List f13836c = new LinkedList();

    /* renamed from: d */
    public int f13837d = 0;

    /* renamed from: e */
    public IpState f13838e = IpState.NORMAL;

    /* renamed from: g */
    public InterfaceC4058a f13840g = null;

    public enum IpState {
        NORMAL,
        FIRSTRETRY,
        SECONDRETRY,
        FINAL
    }

    /* renamed from: com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher$a */
    public interface InterfaceC4058a {
        /* renamed from: a */
        void mo17046a();
    }

    public GdmDnsDispatcher() {
        this.f13835b.clear();
        this.f13839f = C14450a.m50870c().m50871a();
    }

    /* renamed from: d */
    public static GdmDnsDispatcher m17037d() {
        if (f13833i == null) {
            synchronized (GdmDnsDispatcher.class) {
                try {
                    if (f13833i == null) {
                        f13833i = new GdmDnsDispatcher();
                    }
                } finally {
                }
            }
        }
        return f13833i;
    }

    /* renamed from: a */
    public void m17038a(List list) {
        synchronized (this) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (list != null && list.size() != 0) {
                    this.f13835b.clear();
                    this.f13834a.clear();
                    this.f13834a.addAll(list);
                    Collections.sort(this.f13834a);
                    AbstractC8190i.m30868f("GdmDnsDispatcher", "addCachedIps end:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public final boolean m17039b(List list, String str) {
        String str2;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4061c c4061c = (C4061c) it.next();
                if (c4061c != null && (str2 = c4061c.f13848a) != null && str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public LinkedList m17040c(String str) {
        String str2;
        synchronized (this) {
            try {
                if (C18780e.m60429b().m60430a().mo30723a()) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(new C4061c(null, null, 0, OConstant.HTTP));
                    return linkedList;
                }
                if (this.f13836c.size() > 0) {
                    int iOrdinal = this.f13838e.ordinal();
                    if (iOrdinal == 0) {
                        this.f13837d++;
                        this.f13838e = IpState.FIRSTRETRY;
                    } else if (iOrdinal == 1) {
                        int i11 = this.f13837d + 1;
                        this.f13837d = i11;
                        if (i11 > 5) {
                            this.f13838e = IpState.SECONDRETRY;
                            this.f13837d = 0;
                            this.f13836c.clear();
                            this.f13835b.clear();
                        }
                    } else if (iOrdinal == 2) {
                        int i12 = this.f13837d + 1;
                        this.f13837d = i12;
                        if (i12 > 10) {
                            this.f13838e = IpState.FINAL;
                            this.f13837d = 0;
                            this.f13836c.clear();
                            this.f13835b.clear();
                        }
                    }
                    AbstractC8190i.m30868f("GdmDnsDispatcher", "mIpState :" + this.f13838e + "  failedIpRetryTimes:" + this.f13837d, new Object[0]);
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                LinkedList linkedList2 = (LinkedList) this.f13835b.get(str);
                if (linkedList2 != null && linkedList2.size() > 0) {
                    AbstractC8190i.m30868f("GdmDnsDispatcher", "findCachedIp hitmap:" + linkedList2.toString() + " url:" + str, new Object[0]);
                    return linkedList2;
                }
                LinkedList linkedList3 = new LinkedList();
                LinkedList linkedList4 = new LinkedList();
                for (C4061c c4061c : this.f13834a) {
                    if (Pattern.matches(c4061c.f13849b, str) && (str2 = c4061c.f13848a) != null && str2.length() > 0) {
                        if (this.f13836c.size() <= 0 || !this.f13836c.contains(c4061c.f13848a)) {
                            linkedList3.add(c4061c);
                        } else {
                            linkedList4.add(c4061c);
                        }
                    }
                }
                if (linkedList4.size() > 0) {
                    linkedList3.addAll(linkedList4);
                }
                if (!m17039b(linkedList3, C14450a.m50870c().m50871a())) {
                    linkedList3.add(new C4061c(C14450a.m50870c().m50871a(), null, 0, OConstant.HTTP));
                }
                linkedList3.add(new C4061c(null, null, 0, OConstant.HTTP));
                if (linkedList3.size() > 0) {
                    this.f13835b.put(str, linkedList3);
                }
                AbstractC8190i.m30868f("GdmDnsDispatcher", "findCachedIp:" + linkedList3.toString(), new Object[0]);
                AbstractC8190i.m30868f("GdmDnsDispatcher", "findCachedIp end:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
                return linkedList3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public List m17041e() {
        if (this.f13838e == IpState.NORMAL || this.f13836c.size() == 0) {
            return null;
        }
        return this.f13836c;
    }

    /* renamed from: f */
    public void m17042f(String str, boolean z11) {
        synchronized (this) {
            try {
                AbstractC8190i.m30868f("GdmDnsDispatcher", "failedIpList begin:" + this.f13836c.toString(), new Object[0]);
                if (str != null && str.length() > 0) {
                    if (z11) {
                        if (this.f13836c.contains(str)) {
                            this.f13836c.clear();
                            this.f13835b.clear();
                        }
                    } else {
                        if (this.f13836c.contains(str)) {
                            return;
                        }
                        this.f13836c.add(str);
                        this.f13835b.clear();
                        AbstractC8190i.m30868f("GdmDnsDispatcher", "failedIpList end:" + this.f13836c.toString(), new Object[0]);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: g */
    public void m17043g(String str) {
        AbstractC8190i.m30863a("GdmDnsDispatcher", "set accs ip:" + str + hashCode(), new Object[0]);
        if (AbstractC8194m.m30880a(this.f13839f, str)) {
            return;
        }
        AbstractC8190i.m30863a("GdmDnsDispatcher", "setAccsIp ip valid", new Object[0]);
        this.f13839f = str;
        if (this.f13840g != null) {
            AbstractC8190i.m30863a("GdmDnsDispatcher", "setAccsIp listener callback", new Object[0]);
            this.f13840g.mo17046a();
        }
    }

    /* renamed from: h */
    public void m17044h(String str) {
        this.f13841h = str;
    }

    /* renamed from: i */
    public void m17045i(InterfaceC4058a interfaceC4058a) {
        this.f13840g = interfaceC4058a;
    }
}
