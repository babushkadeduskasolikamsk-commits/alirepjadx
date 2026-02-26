package pb0;

import anet.channel.AbstractC3018e;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: pb0.c */
/* loaded from: classes3.dex */
public class C20129c implements InterfaceC20128b {
    @Override // pb0.InterfaceC20128b
    /* renamed from: a */
    public void mo64521a(String str) {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.NetworkPropertyServiceImpl", "[setTtid] set NetworkProperty ttid =" + str);
        }
        AbstractC3018e.m14193q(str);
    }

    @Override // pb0.InterfaceC20128b
    public void setUserId(String str) {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.NetworkPropertyServiceImpl", "[setUserId] set NetworkProperty UserId =" + str);
        }
        AbstractC3018e.m14194r(str);
    }
}
