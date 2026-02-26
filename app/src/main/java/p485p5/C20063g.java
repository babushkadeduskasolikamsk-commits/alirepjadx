package p485p5;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.util.ALog;
import com.taobao.orange.OConstant;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: p5.g */
/* loaded from: classes.dex */
public class C20063g {

    /* renamed from: a */
    public CopyOnWriteArraySet f58836a;

    /* renamed from: b */
    public C20058b f58837b;

    /* renamed from: c */
    public volatile boolean f58838c;

    /* renamed from: d */
    public Set f58839d;

    /* renamed from: e */
    public Set f58840e;

    /* renamed from: f */
    public AtomicBoolean f58841f;

    /* renamed from: p5.g$b */
    public interface b {
        void onEvent(C20061e c20061e);
    }

    /* renamed from: p5.g$c */
    public static class c {

        /* renamed from: a */
        public static C20063g f58842a = new C20063g();
    }

    /* renamed from: f */
    public static C20063g m64379f() {
        return c.f58842a;
    }

    /* renamed from: a */
    public synchronized void m64380a(List list) {
        if (list != null) {
            this.f58840e.addAll(list);
            this.f58839d.clear();
        }
    }

    /* renamed from: b */
    public void m64381b(b bVar) {
        this.f58836a.add(bVar);
    }

    /* renamed from: c */
    public final void m64382c() {
        if (this.f58841f.get() || AbstractC3018e.m14179c() == null || !this.f58841f.compareAndSet(false, true)) {
            return;
        }
        this.f58840e.add(AbstractC20059c.m64364a());
        if (AbstractC3018e.m14186j()) {
            this.f58840e.addAll(Arrays.asList(AbstractC20059c.f58828a));
        }
    }

    /* renamed from: d */
    public void m64383d(C20061e c20061e) {
        Iterator it = this.f58836a.iterator();
        while (it.hasNext()) {
            try {
                ((b) it.next()).onEvent(c20061e);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: e */
    public synchronized Set m64384e() {
        m64382c();
        return new HashSet(this.f58840e);
    }

    /* renamed from: g */
    public boolean m64385g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = this.f58839d.contains(str);
        if (!zContains) {
            this.f58839d.add(str);
        }
        return !zContains;
    }

    /* renamed from: h */
    public void m64386h(Set set, int i11) {
        if (!this.f58838c || set == null || set.isEmpty()) {
            ALog.m14359e("awcn.HttpDispatcher", "invalid parameter", null, new Object[0]);
            return;
        }
        if (ALog.m14361g(2)) {
            ALog.m14360f("awcn.HttpDispatcher", "sendAmdcRequest", null, OConstant.SYSKEY_PROBE_HOSTS, set.toString());
        }
        HashMap map = new HashMap();
        map.put(OConstant.SYSKEY_PROBE_HOSTS, set);
        map.put("cv", String.valueOf(i11));
        this.f58837b.m64363c(map);
    }

    /* renamed from: i */
    public void m64387i() {
        this.f58839d.clear();
        this.f58840e.clear();
        this.f58841f.set(false);
    }

    public C20063g() {
        this.f58836a = new CopyOnWriteArraySet();
        this.f58837b = new C20058b();
        this.f58838c = true;
        this.f58839d = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f58840e = new TreeSet();
        this.f58841f = new AtomicBoolean();
        m64382c();
    }
}
