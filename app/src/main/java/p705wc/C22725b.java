package p705wc;

import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import com.alibaba.p065ut.abtest.internal.util.ClassUtils;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;

/* renamed from: wc.b */
/* loaded from: classes4.dex */
public class C22725b implements InterfaceC22724a {
    @Override // p705wc.InterfaceC22724a
    /* renamed from: a */
    public boolean mo72337a(C22727d c22727d) {
        AbstractC20728d.m66348f("PushServiceImpl", "initialize.");
        try {
            synchronized (C22725b.class) {
                m72342f();
            }
            return false;
        } catch (Exception e11) {
            AbstractC20728d.m66351i("PushServiceImpl", e11.getMessage(), e11);
            AbstractC20725a.m66328c("ServiceAlarm", "PushServiceImpl.initialize", e11.getMessage(), Log.getStackTraceString(e11));
            return false;
        }
    }

    @Override // p705wc.InterfaceC22724a
    /* renamed from: b */
    public void mo72338b() {
        AbstractC20728d.m66348f("PushServiceImpl", "cancelSyncCrowd");
    }

    @Override // p705wc.InterfaceC22724a
    /* renamed from: c */
    public void mo72339c(boolean z11) {
        AbstractC20728d.m66349g("PushServiceImpl", "检查Orange实验数据更新。forceUpdate=" + z11 + ",client=" + ((Object) null));
    }

    @Override // p705wc.InterfaceC22724a
    /* renamed from: d */
    public void mo72340d(boolean z11) {
        AbstractC20728d.m66349g("PushServiceImpl", "检查Orange白名单数据更新. forceUpdate=" + z11);
    }

    @Override // p705wc.InterfaceC22724a
    /* renamed from: e */
    public boolean mo72341e() {
        AbstractC20728d.m66348f("PushServiceImpl", "unbindService.");
        synchronized (C22725b.class) {
        }
        return true;
    }

    /* renamed from: f */
    public final InterfaceC22726c m72342f() {
        Class clsM18938b = ClassUtils.m18938b("com.alibaba.ut.abtest.push.UTABPushClientImpl", null);
        if (clsM18938b == null) {
            return null;
        }
        try {
            AbstractC0272a.m854a(clsM18938b.newInstance());
            return null;
        } catch (Exception e11) {
            AbstractC20728d.m66351i("PushServiceImpl", e11.getMessage(), e11);
            return null;
        }
    }
}
