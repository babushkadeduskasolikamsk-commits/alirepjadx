package com.taobao.accs.net;

import anet.channel.entity.ConnType;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.InterfaceC3046b;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p485p5.C20061e;
import p485p5.C20063g;

/* loaded from: classes5.dex */
public class HttpDnsProvider {
    private static final String TAG = "HttpDnsProvider";
    private int mCurrStrategyPos = 0;
    private List<InterfaceC3046b> mStrategys = new ArrayList();

    public HttpDnsProvider(String str) {
        C20063g.m64379f().m64381b(new C20063g.b() { // from class: com.taobao.accs.net.HttpDnsProvider.1
            @Override // p485p5.C20063g.b
            public void onEvent(C20061e c20061e) {
                ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.net.HttpDnsProvider.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC3052h.m14339a().mo14330k();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }
        });
        getAvailableStrategy(str);
    }

    public void forceUpdateStrategy(String str) {
        AbstractC3052h.m14339a().mo14324e(str);
    }

    public List<InterfaceC3046b> getAvailableStrategy(String str) {
        List<InterfaceC3046b> listMo14325f;
        if ((this.mCurrStrategyPos == 0 || this.mStrategys.isEmpty()) && (listMo14325f = AbstractC3052h.m14339a().mo14325f(str)) != null && !listMo14325f.isEmpty()) {
            this.mStrategys.clear();
            for (InterfaceC3046b interfaceC3046b : listMo14325f) {
                ConnType connTypeM14197l = ConnType.m14197l(interfaceC3046b.getProtocol());
                if (connTypeM14197l.m14202f() == ConnType.TypeLevel.SPDY && connTypeM14197l.m14207k()) {
                    this.mStrategys.add(interfaceC3046b);
                }
            }
        }
        return this.mStrategys;
    }

    public InterfaceC3046b getStrategy() {
        return getStrategy(this.mStrategys);
    }

    public int getStrategyPos() {
        return this.mCurrStrategyPos;
    }

    public void updateStrategyPos() {
        this.mCurrStrategyPos++;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "updateStrategyPos StrategyPos:" + this.mCurrStrategyPos, new Object[0]);
        }
    }

    public InterfaceC3046b getStrategy(List<InterfaceC3046b> list) {
        if (list == null || list.isEmpty()) {
            ALog.m46593d(TAG, "strategys null or 0", new Object[0]);
            return null;
        }
        int i11 = this.mCurrStrategyPos;
        if (i11 < 0 || i11 >= list.size()) {
            this.mCurrStrategyPos = 0;
        }
        return list.get(this.mCurrStrategyPos);
    }
}
