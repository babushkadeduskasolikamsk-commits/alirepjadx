package p595s;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import com.taobao.zcache.config.IZConfigRequest;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.InterfaceC13869b;
import p202f.C14319a;
import p235g0.AbstractC14671l;
import p538r.C20564a;
import p538r.C20565b;
import p538r.C20570g;
import p662v.C22314f;

/* renamed from: s.e */
/* loaded from: classes3.dex */
public class C21328e implements IZConfigRequest, InterfaceC13869b {
    public IZConfigRequest.ZConfigCallback configCallback;

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        String str;
        int i12 = 0;
        if (!"3".equals(C14319a.f42266x) || i11 != 6002) {
            return new C13870c(false);
        }
        String str2 = (C20570g.getWvPackageAppConfig() == null || !(C20570g.getWvPackageAppConfig() instanceof C20565b)) ? "{}" : ((C20565b) C20570g.getWvPackageAppConfig()).packageCfg;
        AbstractC14671l.m51727i("ZCache", "package:" + str2);
        String str3 = C0301a.m956b().f763a;
        String str4 = C20564a.getInstance().customConfig;
        String str5 = C22314f.getInstance().prefix;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("prefixes", new JSONObject(str5));
            jSONObject.put("common", new JSONObject(str3));
            jSONObject.put("customs", new JSONObject(str4));
            jSONObject.put("package", new JSONObject(str2));
            str = "SUCCESS";
        } catch (Throwable th2) {
            th2.printStackTrace();
            str = "deserialization failed:{" + th2.getMessage() + "}";
            i12 = 1007;
        }
        IZConfigRequest.ZConfigCallback zConfigCallback = this.configCallback;
        if (zConfigCallback != null) {
            zConfigCallback.configBack(jSONObject.toString(), i12, str);
        }
        return new C13870c(true);
    }

    public void requestZConfig(IZConfigRequest.ZConfigCallback zConfigCallback) {
        this.configCallback = zConfigCallback;
        WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromZCache3_0);
    }
}
