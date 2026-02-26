package p244g9;

import com.alibaba.analytics.core.sync.C4242a;
import com.alibaba.analytics.core.sync.C4243b;
import com.alibaba.appmonitor.event.EventType;
import com.p129ut.mini.core.UTLogTransferMain;
import p262h9.C15069d;
import p293i9.AbstractC15331a;
import p293i9.AbstractC15337g;
import p293i9.AbstractC15340j;
import p326j9.AbstractC17461k;
import p413m9.AbstractC19057a;
import p808z8.C23362m;

/* renamed from: g9.i */
/* loaded from: classes4.dex */
public class C14791i implements InterfaceC14790h {

    /* renamed from: a */
    public static C14791i f43738a = new C14791i();

    /* renamed from: a */
    public static C14791i m51967a() {
        return f43738a;
    }

    /* renamed from: b */
    public void m51968b() {
        try {
            C4243b.m17873h().f14397o.m51966a(this);
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
        try {
            C4242a.m17866g().f14378d.m51966a(this);
        } catch (Throwable th3) {
            AbstractC17461k.m57051h(null, th3, new Object[0]);
        }
        try {
            AbstractC15340j.f45400d.m51966a(this);
        } catch (Throwable th4) {
            AbstractC17461k.m57051h(null, th4, new Object[0]);
        }
        try {
            AbstractC15331a.f45350a.m51966a(this);
        } catch (Throwable th5) {
            AbstractC17461k.m57051h(null, th5, new Object[0]);
        }
        try {
            C15069d.f44597i.m51966a(this);
        } catch (Throwable th6) {
            AbstractC17461k.m57051h(null, th6, new Object[0]);
        }
        try {
            UTLogTransferMain.getInstance().mMonitor.m51966a(this);
        } catch (Throwable th7) {
            AbstractC17461k.m57051h(null, th7, new Object[0]);
        }
        try {
            C23362m.f69554i.m51966a(this);
        } catch (Throwable th8) {
            AbstractC17461k.m57051h(null, th8, new Object[0]);
        }
        try {
            AbstractC15337g.f45379a.m51966a(this);
        } catch (Throwable th9) {
            AbstractC17461k.m57051h(null, th9, new Object[0]);
        }
        try {
            C14783a.f43699b.m51966a(this);
        } catch (Throwable th10) {
            AbstractC17461k.m57051h(null, th10, new Object[0]);
        }
    }

    @Override // p244g9.InterfaceC14790h
    public void onEvent(C14788f c14788f) {
        EventType eventType = c14788f.f43731b;
        if (eventType == EventType.COUNTER) {
            AbstractC19057a.b.m61125c("AppMonitor", c14788f.f43730a, c14788f.f43732c, c14788f.f43733d.doubleValue());
        } else if (eventType == EventType.STAT) {
            AbstractC19057a.d.m61136e("AppMonitor", c14788f.f43730a, c14788f.f43734e, c14788f.f43735f);
        }
    }
}
