package mtopsdk.mtop.global.init;

import android.os.Process;
import bc0.C3349c;
import bc0.InterfaceC3348b;
import dc0.AbstractC14009a;
import gb0.C14809b;
import ib0.C15351b;
import lb0.C18908a;
import mtopsdk.common.log.LogAdapter;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.instanceconfigs.C19216a;
import mtopsdk.mtop.domain.EntranceEnum;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.intf.Mtop;
import nb0.C19418a;
import nb0.C19421d;
import ob0.InterfaceC19624a;
import pb0.C20129c;
import vb0.C22482e;
import xa0.C22954a;
import ya0.AbstractC23171c;
import za0.C23378a;
import zb0.C23383a;

/* loaded from: classes3.dex */
public class InnerMtopInitTask implements InterfaceC19624a {
    private static final String TAG = "mtopsdk.InnerMtopInitTask";

    @Override // ob0.InterfaceC19624a
    public void executeCoreTask(C19418a c19418a) {
        LogAdapter c22954a = C19418a.f56963M;
        if (c22954a == null) {
            c22954a = new C22954a();
        }
        TBSdkLog.m61555m(c22954a);
        String str = c19418a.f56976a;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, str + " [executeInitCoreTask]MtopSDK initcore start. ");
        }
        try {
            Mtop mtop = c19418a.f56977b;
            MtopFeatureManager.m61596c(mtop, 1, true);
            MtopFeatureManager.m61596c(mtop, 2, true);
            MtopFeatureManager.m61596c(mtop, 4, true);
            MtopFeatureManager.m61596c(mtop, 5, true);
            if (c19418a.f56998w == null) {
                c19418a.f56998w = new C22482e();
            }
            c19418a.f57000y = new C20129c();
            AbstractC14009a.m49579e(c19418a.f56980e);
            AbstractC14009a.m49584j(str, "ttid", c19418a.f56987l);
            c19418a.f57000y.mo64521a(c19418a.f56987l);
            C19214d.m61582a().m61583b(c19418a.f56980e);
            InterfaceC3348b c3349c = c19418a.f56986k;
            if (c3349c == null) {
                c3349c = new C3349c();
            }
            c3349c.mo15113g(c19418a);
            c19418a.f56979d = EntranceEnum.GW_INNER;
            c19418a.f56986k = c3349c;
            if (AbstractC23171c.m73457d(c19418a.f56984i)) {
                c19418a.f56984i = c3349c.mo15123h(new InterfaceC3348b.a(c19418a.f56985j, c19418a.f56983h));
            }
            c19418a.f56991p = Process.myPid();
            c19418a.f56974K = new C14809b();
            if (c19418a.f56999x == null) {
                c19418a.f56999x = new C15351b(c19418a.f56980e);
            }
            if (c19418a.f56973J == null) {
                c19418a.f56973J = new C23383a(c19418a.f56980e);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61549g(TAG, str + " [executeInitCoreTask]MtopSDK initCore error", th2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, str + " [executeInitCoreTask]MtopSDK initCore end");
        }
    }

    @Override // ob0.InterfaceC19624a
    public void executeExtraTask(C19418a c19418a) {
        String str = c19418a.f56976a;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, str + " [executeInitExtraTask]MtopSDK initExtra start");
        }
        try {
            if (c19418a.f56965B) {
                C18908a.m60779b().m60780a(c19418a.f56980e, c19418a.f56984i);
            }
            C19421d.m62241o().m62268t(c19418a.f56980e);
            C23378a.m74001e().m74007i(c19418a);
            if (C19421d.m62241o().m62252c() && C19421d.m62241o().m62253d() && AbstractC23171c.m73459f(c19418a.f56977b.m61606g(), "INNER")) {
                C19216a.m61586c().m61591g(c19418a.f56980e, c19418a.f56984i);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61549g(TAG, str + " [executeInitExtraTask] execute MtopSDK initExtraTask error.", th2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, str + " [executeInitExtraTask]MtopSDK initExtra end");
        }
    }
}
