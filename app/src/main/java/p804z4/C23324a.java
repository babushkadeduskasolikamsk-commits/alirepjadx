package p804z4;

import android.text.TextUtils;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.scene.SceneIdentifier;
import p240g5.C14751c;
import p240g5.InterfaceC14750b;

/* renamed from: z4.a */
/* loaded from: classes3.dex */
public class C23324a implements InterfaceC14750b {

    /* renamed from: a */
    public boolean f69427a;

    public C23324a() throws ClassNotFoundException {
        try {
            Class.forName("com.taobao.analysis.fulltrace.FullTraceAnalysis");
            this.f69427a = true;
        } catch (Exception unused) {
            this.f69427a = false;
            ALog.m14359e("awcn.DefaultFullTraceAnalysis", "not supoort FullTraceAnalysis", null, new Object[0]);
        }
    }

    @Override // p240g5.InterfaceC14750b
    /* renamed from: a */
    public C14751c mo51906a() {
        if (!this.f69427a) {
            return null;
        }
        C14751c c14751c = new C14751c();
        c14751c.f43635b = SceneIdentifier.isUrlLaunch();
        c14751c.f43636c = SceneIdentifier.getAppLaunchTime();
        c14751c.f43637d = SceneIdentifier.getLastLaunchTime();
        c14751c.f43638e = SceneIdentifier.getDeviceLevel();
        c14751c.f43634a = SceneIdentifier.getStartType();
        c14751c.f43639f = SceneIdentifier.getBucketInfo();
        c14751c.f43640g = ABTestCenter.getUTABTestBucketId("networksdk");
        return c14751c;
    }

    @Override // p240g5.InterfaceC14750b
    /* renamed from: b */
    public void mo51907b(String str, RequestStatistic requestStatistic) {
        if (!this.f69427a || requestStatistic == null || TextUtils.isEmpty(str)) {
            return;
        }
        RequestInfo requestInfo = new RequestInfo();
        requestInfo.host = requestStatistic.host;
        requestInfo.bizId = requestStatistic.bizId;
        requestInfo.url = requestStatistic.url;
        requestInfo.retryTimes = requestStatistic.retryTimes;
        requestInfo.netType = requestStatistic.netType;
        requestInfo.protocolType = requestStatistic.protocolType;
        requestInfo.ret = requestStatistic.ret;
        requestInfo.isCbMain = false;
        requestInfo.isReqMain = requestStatistic.isReqMain;
        requestInfo.isReqSync = requestStatistic.isReqSync;
        requestInfo.netReqStart = requestStatistic.netReqStart;
        requestInfo.netReqServiceBindEnd = requestStatistic.reqServiceTransmissionEnd;
        requestInfo.netReqProcessStart = requestStatistic.reqStart;
        requestInfo.netReqSendStart = requestStatistic.sendStart;
        requestInfo.netRspRecvEnd = requestStatistic.rspEnd;
        requestInfo.netRspCbDispatch = requestStatistic.rspCbDispatch;
        requestInfo.netRspCbStart = requestStatistic.rspCbStart;
        requestInfo.netRspCbEnd = requestStatistic.rspCbEnd;
        requestInfo.reqDeflateSize = requestStatistic.reqHeadDeflateSize + requestStatistic.reqBodyDeflateSize;
        requestInfo.reqInflateSize = requestStatistic.reqHeadInflateSize + requestStatistic.reqBodyInflateSize;
        requestInfo.rspDeflateSize = requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize;
        requestInfo.rspInflateSize = requestStatistic.rspHeadInflateSize + requestStatistic.rspBodyInflateSize;
        requestInfo.serverRT = requestStatistic.serverRT;
        requestInfo.sendDataTime = requestStatistic.sendDataTime;
        requestInfo.firstDataTime = requestStatistic.firstDataTime;
        requestInfo.recvDataTime = requestStatistic.recDataTime;
        FullTraceAnalysis.getInstance().commitRequest(str, "network", requestInfo);
    }

    @Override // p240g5.InterfaceC14750b
    /* renamed from: c */
    public String mo51908c() {
        if (this.f69427a) {
            return FullTraceAnalysis.getInstance().createRequest("network");
        }
        return null;
    }
}
