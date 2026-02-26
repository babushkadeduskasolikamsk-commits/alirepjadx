package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.AbstractC2995m;
import androidx.work.AbstractC3002t;
import androidx.work.AbstractC3003u;
import androidx.work.ExistingWorkPolicy;
import androidx.work.InterfaceC2997o;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p697w4.RunnableC22649c;

/* renamed from: androidx.work.impl.x */
/* loaded from: classes.dex */
public class C2989x extends AbstractC3002t {

    /* renamed from: j */
    public static final String f10860j = AbstractC2995m.m14049i("WorkContinuationImpl");

    /* renamed from: a */
    public final C2949e0 f10861a;

    /* renamed from: b */
    public final String f10862b;

    /* renamed from: c */
    public final ExistingWorkPolicy f10863c;

    /* renamed from: d */
    public final List f10864d;

    /* renamed from: e */
    public final List f10865e;

    /* renamed from: f */
    public final List f10866f;

    /* renamed from: g */
    public final List f10867g;

    /* renamed from: h */
    public boolean f10868h;

    /* renamed from: i */
    public InterfaceC2997o f10869i;

    public C2989x(C2949e0 c2949e0, List list) {
        this(c2949e0, null, ExistingWorkPolicy.KEEP, list, null);
    }

    /* renamed from: i */
    public static boolean m14025i(C2989x c2989x, Set set) {
        set.addAll(c2989x.m14029c());
        Set setM14026l = m14026l(c2989x);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (setM14026l.contains((String) it.next())) {
                return true;
            }
        }
        List listM14031e = c2989x.m14031e();
        if (listM14031e != null && !listM14031e.isEmpty()) {
            Iterator it2 = listM14031e.iterator();
            while (it2.hasNext()) {
                if (m14025i((C2989x) it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(c2989x.m14029c());
        return false;
    }

    /* renamed from: l */
    public static Set m14026l(C2989x c2989x) {
        HashSet hashSet = new HashSet();
        List listM14031e = c2989x.m14031e();
        if (listM14031e != null && !listM14031e.isEmpty()) {
            Iterator it = listM14031e.iterator();
            while (it.hasNext()) {
                hashSet.addAll(((C2989x) it.next()).m14029c());
            }
        }
        return hashSet;
    }

    /* renamed from: a */
    public InterfaceC2997o m14027a() {
        if (this.f10868h) {
            AbstractC2995m.m14047e().mo14057k(f10860j, "Already enqueued work ids (" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, this.f10865e) + ")");
        } else {
            RunnableC22649c runnableC22649c = new RunnableC22649c(this);
            this.f10861a.m13908v().mo72564c(runnableC22649c);
            this.f10869i = runnableC22649c.m72174d();
        }
        return this.f10869i;
    }

    /* renamed from: b */
    public ExistingWorkPolicy m14028b() {
        return this.f10863c;
    }

    /* renamed from: c */
    public List m14029c() {
        return this.f10865e;
    }

    /* renamed from: d */
    public String m14030d() {
        return this.f10862b;
    }

    /* renamed from: e */
    public List m14031e() {
        return this.f10867g;
    }

    /* renamed from: f */
    public List m14032f() {
        return this.f10864d;
    }

    /* renamed from: g */
    public C2949e0 m14033g() {
        return this.f10861a;
    }

    /* renamed from: h */
    public boolean m14034h() {
        return m14025i(this, new HashSet());
    }

    /* renamed from: j */
    public boolean m14035j() {
        return this.f10868h;
    }

    /* renamed from: k */
    public void m14036k() {
        this.f10868h = true;
    }

    public C2989x(C2949e0 c2949e0, String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        this(c2949e0, str, existingWorkPolicy, list, null);
    }

    public C2989x(C2949e0 c2949e0, String str, ExistingWorkPolicy existingWorkPolicy, List list, List list2) {
        this.f10861a = c2949e0;
        this.f10862b = str;
        this.f10863c = existingWorkPolicy;
        this.f10864d = list;
        this.f10867g = list2;
        this.f10865e = new ArrayList(list.size());
        this.f10866f = new ArrayList();
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                this.f10866f.addAll(((C2989x) it.next()).f10866f);
            }
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            String strM14070b = ((AbstractC3003u) list.get(i11)).m14070b();
            this.f10865e.add(strM14070b);
            this.f10866f.add(strM14070b);
        }
    }
}
