package y40;

import com.google.firebase.perf.p116v1.C12236i;
import com.google.firebase.perf.util.Constants$CounterNames;
import java.util.Iterator;
import java.util.Map;
import w40.C22673a;

/* renamed from: y40.d */
/* loaded from: classes.dex */
public final class C23140d extends AbstractC23141e {

    /* renamed from: b */
    public static final C22673a f68615b = C22673a.m72213e();

    /* renamed from: a */
    public final C12236i f68616a;

    public C23140d(C12236i c12236i) {
        this.f68616a = c12236i;
    }

    @Override // y40.AbstractC23141e
    /* renamed from: c */
    public boolean mo73265c() {
        if (!m73287o(this.f68616a, 0)) {
            f68615b.m72222j("Invalid Trace:" + this.f68616a.m44114p0());
            return false;
        }
        if (!m73282j(this.f68616a) || m73280h(this.f68616a)) {
            return true;
        }
        f68615b.m72222j("Invalid Counters for Trace:" + this.f68616a.m44114p0());
        return false;
    }

    /* renamed from: g */
    public final boolean m73279g(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            try {
                AbstractC23141e.m73292d((String) entry.getKey(), (String) entry.getValue());
            } catch (IllegalArgumentException e11) {
                f68615b.m72222j(e11.getLocalizedMessage());
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public final boolean m73280h(C12236i c12236i) {
        return m73281i(c12236i, 0);
    }

    /* renamed from: i */
    public final boolean m73281i(C12236i c12236i, int i11) {
        if (c12236i == null) {
            return false;
        }
        if (i11 > 1) {
            f68615b.m72222j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry entry : c12236i.m44110j0().entrySet()) {
            if (!m73284l((String) entry.getKey())) {
                f68615b.m72222j("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            if (!m73285m((Long) entry.getValue())) {
                f68615b.m72222j("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator it = c12236i.m44116r0().iterator();
        while (it.hasNext()) {
            if (!m73281i((C12236i) it.next(), i11 + 1)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: j */
    public final boolean m73282j(C12236i c12236i) {
        if (c12236i.m44109i0() > 0) {
            return true;
        }
        Iterator it = c12236i.m44116r0().iterator();
        while (it.hasNext()) {
            if (((C12236i) it.next()).m44109i0() > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final boolean m73283k(C12236i c12236i) {
        return c12236i.m44114p0().startsWith("_st_");
    }

    /* renamed from: l */
    public final boolean m73284l(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f68615b.m72222j("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f68615b.m72222j("counterId exceeded max length 100");
        return false;
    }

    /* renamed from: m */
    public final boolean m73285m(Long l11) {
        return l11 != null;
    }

    /* renamed from: n */
    public final boolean m73286n(C12236i c12236i) {
        Long l11 = (Long) c12236i.m44110j0().get(Constants$CounterNames.FRAMES_TOTAL.toString());
        return l11 != null && l11.compareTo((Long) 0L) > 0;
    }

    /* renamed from: o */
    public final boolean m73287o(C12236i c12236i, int i11) {
        if (c12236i == null) {
            f68615b.m72222j("TraceMetric is null");
            return false;
        }
        if (i11 > 1) {
            f68615b.m72222j("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!m73289q(c12236i.m44114p0())) {
            f68615b.m72222j("invalid TraceId:" + c12236i.m44114p0());
            return false;
        }
        if (!m73288p(c12236i)) {
            f68615b.m72222j("invalid TraceDuration:" + c12236i.m44112m0());
            return false;
        }
        if (!c12236i.m44117s0()) {
            f68615b.m72222j("clientStartTimeUs is null.");
            return false;
        }
        if (!m73283k(c12236i) || m73286n(c12236i)) {
            Iterator it = c12236i.m44116r0().iterator();
            while (it.hasNext()) {
                if (!m73287o((C12236i) it.next(), i11 + 1)) {
                    return false;
                }
            }
            return m73279g(c12236i.m44111k0());
        }
        f68615b.m72222j("non-positive totalFrames in screen trace " + c12236i.m44114p0());
        return false;
    }

    /* renamed from: p */
    public final boolean m73288p(C12236i c12236i) {
        return c12236i != null && c12236i.m44112m0() > 0;
    }

    /* renamed from: q */
    public final boolean m73289q(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }
}
