package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import p315j$.util.concurrent.ConcurrentHashMap;
import p485p5.AbstractC20059c;
import p508q5.AbstractC20366a;
import p508q5.AbstractC20367b;

/* renamed from: anet.channel.strategy.f */
/* loaded from: classes.dex */
public class C3050f {

    /* renamed from: a */
    public final ConcurrentHashMap f11114a = new ConcurrentHashMap();

    /* renamed from: b */
    public final HashMap f11115b = new HashMap();

    /* renamed from: anet.channel.strategy.f$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f11116a;

        /* renamed from: b */
        public final /* synthetic */ Object f11117b;

        public a(String str, Object obj) {
            this.f11116a = str;
            this.f11117b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    String hostAddress = InetAddress.getByName(this.f11116a).getHostAddress();
                    LinkedList linkedList = new LinkedList();
                    ConnProtocol connProtocolM14353a = C3056l.m14352b().m14353a(this.f11116a);
                    if (connProtocolM14353a != null) {
                        linkedList.add(IPConnStrategy.create(hostAddress, (connProtocolM14353a.protocol.equalsIgnoreCase("https") || !TextUtils.isEmpty(connProtocolM14353a.publicKey)) ? Constants.PORT : 80, connProtocolM14353a, 0, 0, 1, 45000));
                    }
                    linkedList.add(IPConnStrategy.create(hostAddress, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
                    linkedList.add(IPConnStrategy.create(hostAddress, Constants.PORT, ConnProtocol.HTTPS, 0, 0, 0, 0));
                    C3050f.this.f11114a.put(this.f11116a, linkedList);
                    if (ALog.m14361g(1)) {
                        ALog.m14357c("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, Constants.KEY_HOST, this.f11116a, "ip", hostAddress, "list", linkedList);
                    }
                    synchronized (C3050f.this.f11115b) {
                        C3050f.this.f11115b.remove(this.f11116a);
                    }
                    synchronized (this.f11117b) {
                        this.f11117b.notifyAll();
                    }
                } catch (Exception unused) {
                    if (ALog.m14361g(1)) {
                        ALog.m14357c("awcn.LocalDnsStrategyTable", "resolve ip by local dns failed", null, Constants.KEY_HOST, this.f11116a);
                    }
                    C3050f.this.f11114a.put(this.f11116a, Collections.EMPTY_LIST);
                    synchronized (C3050f.this.f11115b) {
                        C3050f.this.f11115b.remove(this.f11116a);
                        synchronized (this.f11117b) {
                            this.f11117b.notifyAll();
                        }
                    }
                }
            } catch (Throwable th2) {
                synchronized (C3050f.this.f11115b) {
                    C3050f.this.f11115b.remove(this.f11116a);
                    synchronized (this.f11117b) {
                        this.f11117b.notifyAll();
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m14331a(String str, InterfaceC3046b interfaceC3046b, C3045a c3045a) {
        List list;
        if (c3045a.f11111a || TextUtils.isEmpty(str) || c3045a.f11113c || (list = (List) this.f11114a.get(str)) == null || list == Collections.EMPTY_LIST) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == interfaceC3046b) {
                it.remove();
            }
        }
        if (list.isEmpty()) {
            this.f11114a.put(str, Collections.EMPTY_LIST);
        }
    }

    /* renamed from: b */
    public List m14332b(String str) {
        Object obj;
        if (TextUtils.isEmpty(str) || !AbstractC20367b.m65193a(str) || AbstractC20059c.m64364a().equalsIgnoreCase(str)) {
            return Collections.EMPTY_LIST;
        }
        if (ALog.m14361g(1)) {
            ALog.m14357c("awcn.LocalDnsStrategyTable", "try resolve ip with local dns", null, Constants.KEY_HOST, str);
        }
        List arrayList = Collections.EMPTY_LIST;
        if (!this.f11114a.containsKey(str)) {
            synchronized (this.f11115b) {
                try {
                    if (this.f11115b.containsKey(str)) {
                        obj = this.f11115b.get(str);
                    } else {
                        obj = new Object();
                        this.f11115b.put(str, obj);
                        m14334d(str, obj);
                    }
                } finally {
                }
            }
            if (obj != null) {
                try {
                    synchronized (obj) {
                        obj.wait(500L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
        List list = (List) this.f11114a.get(str);
        if (list != null && list != Collections.EMPTY_LIST) {
            arrayList = new ArrayList(list);
        }
        ALog.m14360f("awcn.LocalDnsStrategyTable", "get local strategy", null, "strategyList", list);
        return arrayList;
    }

    /* renamed from: c */
    public void m14333c(String str, ConnProtocol connProtocol) {
        List list = (List) this.f11114a.get(str);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((IPConnStrategy) it.next()).getProtocol().equals(connProtocol)) {
                return;
            }
        }
        list.add(IPConnStrategy.create(((IPConnStrategy) list.get(0)).getIp(), (connProtocol.protocol.equalsIgnoreCase("https") || !TextUtils.isEmpty(connProtocol.publicKey)) ? Constants.PORT : 80, connProtocol, 0, 0, 1, 45000));
        ALog.m14360f("awcn.LocalDnsStrategyTable", "setProtocolForHost", null, "strategyList", list);
    }

    /* renamed from: d */
    public final void m14334d(String str, Object obj) {
        AbstractC20366a.m65192d(new a(str, obj));
    }
}
