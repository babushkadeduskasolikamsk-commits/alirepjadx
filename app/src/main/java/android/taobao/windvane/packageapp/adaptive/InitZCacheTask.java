package android.taobao.windvane.packageapp.adaptive;

import android.app.Application;
import com.taobao.zcache.ZCacheManager;
import java.io.Serializable;
import java.util.HashMap;
import p235g0.AbstractC14671l;
import p595s.C21327d;

/* loaded from: classes3.dex */
public class InitZCacheTask implements Serializable {
    public void init(Application application, HashMap<String, Object> map) {
        if ("3".equals(C21327d.getInstance().getzType())) {
            ZCacheManager.instance().startUpdateQueue();
            AbstractC14671l.m51727i("ZCache", "zcache 3.0 startQueue");
        }
    }
}
