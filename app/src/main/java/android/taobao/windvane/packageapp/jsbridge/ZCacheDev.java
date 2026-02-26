package android.taobao.windvane.packageapp.jsbridge;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.taobao.zcache.ZCacheManager;
import com.taobao.zcachecorewrapper.IZCacheCore;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class ZCacheDev extends WVApiPlugin {

    /* renamed from: android.taobao.windvane.packageapp.jsbridge.ZCacheDev$a */
    /* loaded from: classes3.dex */
    public class C0397a implements IZCacheCore.DevCallback {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1054a;

        public C0397a(WVCallBackContext wVCallBackContext) {
            this.f1054a = wVCallBackContext;
        }

        public void onDevBack(boolean z11, String str) throws JSONException {
            WVResult wVResult = new WVResult();
            try {
                wVResult.setData(new JSONObject(str));
            } catch (JSONException unused) {
                wVResult.addData("msg", str);
            }
            if (z11) {
                this.f1054a.success(wVResult);
            } else {
                this.f1054a.error(wVResult);
            }
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        ZCacheManager.instance().invokeZCacheDev(str, str2, new C0397a(wVCallBackContext));
        return true;
    }
}
