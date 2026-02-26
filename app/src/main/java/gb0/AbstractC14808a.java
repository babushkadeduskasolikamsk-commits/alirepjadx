package gb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import fb0.InterfaceC14463a;
import java.util.LinkedList;
import java.util.List;
import mtopsdk.common.util.TBSdkLog;
import ya0.AbstractC23171c;

/* renamed from: gb0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14808a implements InterfaceC14463a {

    /* renamed from: a */
    public final List f43794a = new LinkedList();

    /* renamed from: b */
    public final List f43795b = new LinkedList();

    @Override // fb0.InterfaceC14463a
    /* renamed from: a */
    public void mo50923a(String str, C0172a c0172a) {
        boolean zM73456c = AbstractC23171c.m73456c(str);
        for (InterfaceC3343b interfaceC3343b : this.f43794a) {
            if (!zM73456c) {
                if (str.equals(interfaceC3343b.getName())) {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m61551i("mtopsdk.AbstractFilterManager", c0172a.f436h, "[start]jump to beforeFilter:" + str);
                    }
                    zM73456c = true;
                } else {
                    continue;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strMo15107b = interfaceC3343b.mo15107b(c0172a);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61545c("mtopsdk.AbstractFilterManager", c0172a.f436h, "[start]execute BeforeFilter: " + interfaceC3343b.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (strMo15107b == null || "STOP".equals(strMo15107b)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.AbstractFilterManager", c0172a.f436h, "[start]execute BeforeFilter: " + interfaceC3343b.getName() + ",result=" + strMo15107b);
                    return;
                }
                return;
            }
        }
    }

    @Override // fb0.InterfaceC14463a
    /* renamed from: b */
    public void mo50924b(String str, C0172a c0172a) {
        boolean zM73456c = AbstractC23171c.m73456c(str);
        for (InterfaceC3342a interfaceC3342a : this.f43795b) {
            if (!zM73456c) {
                if (str.equals(interfaceC3342a.getName())) {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m61551i("mtopsdk.AbstractFilterManager", c0172a.f436h, "[callback]jump to afterFilter:" + str);
                    }
                    zM73456c = true;
                } else {
                    continue;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strMo15106a = interfaceC3342a.mo15106a(c0172a);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61545c("mtopsdk.AbstractFilterManager", c0172a.f436h, "[callback]execute AfterFilter: " + interfaceC3342a.getName() + ",time(ms)= " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
            if (strMo15106a == null || "STOP".equals(strMo15106a)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61551i("mtopsdk.AbstractFilterManager", c0172a.f436h, "[callback]execute AfterFilter: " + interfaceC3342a.getName() + ",result=" + strMo15106a);
                    return;
                }
                return;
            }
        }
    }

    /* renamed from: c */
    public void m52012c(InterfaceC3342a interfaceC3342a) {
        this.f43795b.add(interfaceC3342a);
    }

    /* renamed from: d */
    public void m52013d(InterfaceC3343b interfaceC3343b) {
        this.f43794a.add(interfaceC3343b);
    }
}
