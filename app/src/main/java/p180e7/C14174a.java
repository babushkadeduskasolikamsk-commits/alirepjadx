package p180e7;

import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.aliexpress.service.task.task.BusinessResult;
import com.taobao.mtop.wvplugin.ANetBridge;
import p473ou.AbstractC19973c;
import p473ou.AbstractC19974d;
import p473ou.InterfaceC19972b;
import p473ou.InterfaceC19975e;
import p498pu.C20288a;

/* renamed from: e7.a */
/* loaded from: classes.dex */
public class C14174a implements InterfaceC19975e {
    @Override // p473ou.InterfaceC19975e
    /* renamed from: a */
    public void mo15326a(AbstractC19974d abstractC19974d) {
        AbstractC19973c abstractC19973c = (AbstractC19973c) abstractC19974d;
        if (abstractC19973c.m64219w()) {
            return;
        }
        m50132e(abstractC19973c);
    }

    /* renamed from: b */
    public void m50129b(int i11, C20288a c20288a, GdmOceanNetScene gdmOceanNetScene, InterfaceC19972b interfaceC19972b) {
        m50130c(i11, c20288a, gdmOceanNetScene, interfaceC19972b, true);
    }

    /* renamed from: c */
    public void m50130c(int i11, C20288a c20288a, GdmOceanNetScene gdmOceanNetScene, InterfaceC19972b interfaceC19972b, boolean z11) {
        C14178e c14178e = new C14178e(i11);
        c14178e.m50153l(c20288a).m50152k(gdmOceanNetScene).m50151j(z11).m50148g(interfaceC19972b);
        c14178e.mo50147f().m64227g(this);
    }

    /* renamed from: d */
    public void m50131d(AbstractC19973c abstractC19973c) {
        abstractC19973c.m64227g(this);
    }

    /* renamed from: e */
    public void m50132e(AbstractC19973c abstractC19973c) {
        BusinessResult businessResultM64218v = abstractC19973c.m64218v();
        if (abstractC19973c.m64230j() == 4) {
            return;
        }
        businessResultM64218v.putAll(abstractC19973c.m64217u());
        C14175b c14175b = (C14175b) abstractC19973c.m64228h();
        if (c14175b.m50135c() != null || (c14175b.m50135c() == null && c14175b.m50133a() == null)) {
            businessResultM64218v.mResultCode = 0;
            businessResultM64218v.put(ANetBridge.KEY_HEADER, c14175b.m50136d());
            businessResultM64218v.put("StatisticData", c14175b.m50134b());
            businessResultM64218v.setData(c14175b.m50135c());
        } else {
            businessResultM64218v.mResultCode = 1;
            businessResultM64218v.put(ANetBridge.KEY_HEADER, c14175b.m50136d());
            businessResultM64218v.put("StatisticData", c14175b.m50134b());
            businessResultM64218v.setData(c14175b.m50133a());
            businessResultM64218v.setException(c14175b.m50133a());
        }
        if (abstractC19973c.m64230j() != 4) {
            abstractC19973c.m64220x();
        }
    }
}
