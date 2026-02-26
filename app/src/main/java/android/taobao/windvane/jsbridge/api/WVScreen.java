package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.cache.C0288a;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p235g0.AbstractC14663d;

/* loaded from: classes.dex */
public class WVScreen extends WVApiPlugin {
    private static final String TAG = "WVScreen";

    /* renamed from: android.taobao.windvane.jsbridge.api.WVScreen$a */
    /* loaded from: classes3.dex */
    public class RunnableC0391a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1045a;

        public RunnableC0391a(WVCallBackContext wVCallBackContext) {
            this.f1045a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "no permission");
            this.f1045a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVScreen$b */
    /* loaded from: classes3.dex */
    public class RunnableC0392b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1047a;

        /* renamed from: b */
        public final /* synthetic */ String f1048b;

        public RunnableC0392b(WVCallBackContext wVCallBackContext, String str) {
            this.f1047a = wVCallBackContext;
            this.f1048b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVScreen.this.capture(this.f1047a, this.f1048b);
        }
    }

    public void capture(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        String strOptString;
        String strOptString2;
        boolean zOptBoolean;
        long j11;
        long j12;
        WVResult wVResult = new WVResult();
        int i11 = 50;
        if (TextUtils.isEmpty(str)) {
            strOptString = "";
            strOptString2 = "app";
            j11 = 10240;
            j12 = 10240;
            zOptBoolean = true;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str);
                strOptString = jSONObject.optString("inAlbum", "false");
                strOptString2 = jSONObject.optString("type", "view");
                long jOptLong = jSONObject.optLong("maxShortSide", 10240L);
                long jOptLong2 = jSONObject.optLong("maxLongSide", 10240L);
                int iOptInt = jSONObject.optInt("quality", 50);
                if (iOptInt <= 100 && iOptInt >= 0) {
                    i11 = iOptInt;
                }
                zOptBoolean = jSONObject.optBoolean("compress", true);
                j11 = jOptLong2;
                j12 = jOptLong;
            } catch (Exception e11) {
                wVResult.addData("msg", "param error: [" + e11.getMessage() + "]");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        boolean z11 = !"false".equals(strOptString);
        try {
            String virtualPath = WVUtils.getVirtualPath(Long.valueOf(strOptString2.equals("app") ? ScreenCaptureUtil.captureByActivty((Activity) this.mContext, z11, i11, j11, j12, zOptBoolean) : ScreenCaptureUtil.capture(this.mWebView.getView(), z11, i11, j11, j12, zOptBoolean)));
            wVResult.addData("url", virtualPath);
            wVResult.addData("localPath", C0288a.m914c().m916b(true) + File.separator + AbstractC14663d.m51687c(virtualPath));
            wVCallBackContext.success(wVResult);
        } catch (Exception unused) {
            wVCallBackContext.error();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("capture".equals(str)) {
            Context context = this.mContext;
            if (context == null) {
                return true;
            }
            AbstractC3127a.m14571b(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).m14582h(new RunnableC0392b(wVCallBackContext, str2)).m14581g(new RunnableC0391a(wVCallBackContext)).m14578d();
            return true;
        }
        if ("getOrientation".equals(str)) {
            getOrientation(wVCallBackContext, str2);
            return true;
        }
        if (!"setOrientation".equals(str)) {
            return false;
        }
        setOrientation(wVCallBackContext, str2);
        return true;
    }

    public void getOrientation(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        Context context = this.mContext;
        if (!(context instanceof Activity)) {
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
        } else {
            int requestedOrientation = ((Activity) context).getRequestedOrientation();
            wVResult.addData("orientation", requestedOrientation == 0 ? "landscape" : requestedOrientation == 1 ? "portrait" : "unknown");
            wVCallBackContext.success(wVResult);
        }
    }

    public void setOrientation(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        new WVResult();
        String strOptString = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("orientation", "");
            } catch (Exception unused) {
                wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            }
        }
        Context context = this.mContext;
        if (!(context instanceof Activity)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("error", "Context must be Activty!");
            wVCallBackContext.error(wVResult);
            return;
        }
        Activity activity = (Activity) context;
        if (strOptString.equals("landscape") || strOptString.equals("landscapeRight")) {
            activity.setRequestedOrientation(0);
        } else if (strOptString.equals("landscapeLeft")) {
            activity.setRequestedOrientation(8);
        } else if (strOptString.equals("portrait") || strOptString.equals(AccsClientConfig.DEFAULT_CONFIGTAG)) {
            activity.setRequestedOrientation(1);
        } else if (strOptString.equals("portraitUpsideDown")) {
            activity.setRequestedOrientation(9);
        } else {
            if (!strOptString.equals("auto")) {
                wVCallBackContext.error();
                return;
            }
            activity.setRequestedOrientation(4);
        }
        wVCallBackContext.success();
    }
}
