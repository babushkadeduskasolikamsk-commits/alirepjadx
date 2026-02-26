package android.taobao.windvane.extra.p020uc;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.webkit.ValueCallback;
import androidx.annotation.Keep;
import com.p118ta.utdid2.device.UTDevice;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.ACCSManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p235g0.AbstractC14671l;

@Keep
/* loaded from: classes3.dex */
public class WVWebPushService implements InterfaceC13869b {
    private static final String TAG = "WVWebPushService";

    /* renamed from: a */
    public static final /* synthetic */ int f843a = 0;
    private static WVWebPushService mInstance = null;
    private static final String serviceClassName = "android.taobao.windvane.extra.jsbridge.WVACCSService";
    private static final String swServiceId = "sw-push";
    private Context mContext;
    private List<String> mResultDataList = null;
    private Handler mMessageHandler = null;

    /* renamed from: android.taobao.windvane.extra.uc.WVWebPushService$a */
    public class RunnableC0338a implements Runnable {
        public RunnableC0338a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WVWebPushService.this.doSendServiceWorkderPushMessage();
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.WVWebPushService$b */
    public class C0339b implements ValueCallback {
        public C0339b() {
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(Object obj) {
            if (obj != null) {
                Bundle bundle = (Bundle) obj;
                AbstractC14671l.m51727i(WVWebPushService.TAG, "sendServiceWorkerPushMessage onReceiveValue appid=" + bundle.getString("appId") + ", messageId=" + bundle.getString("messageId") + ", result=" + bundle.getString(IWaStat.KEY_VERIFY_RESULT));
            }
        }
    }

    public WVWebPushService(Context context) {
        this.mContext = context;
        try {
            ACCSManager.registerSerivce(context.getApplicationContext(), swServiceId, serviceClassName);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51727i(TAG, "ACCSManager.registerSerivce");
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d(TAG, e11.getStackTrace().toString());
        }
    }

    @Keep
    public static WVWebPushService getInstance(Context context) {
        if (mInstance == null) {
            WVWebPushService wVWebPushService = new WVWebPushService(context);
            mInstance = wVWebPushService;
            wVWebPushService.init();
        }
        return mInstance;
    }

    private void init() {
        C13871d.m49175c().m49176a(this);
        this.mResultDataList = new ArrayList();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51727i(TAG, "WVEventService.getInstance().addEventListener");
        }
    }

    private void sendServiceWorkderPushMessage() {
        if (this.mResultDataList.size() <= 0) {
            return;
        }
        if (this.mMessageHandler == null) {
            this.mMessageHandler = new Handler();
        }
        this.mMessageHandler.postDelayed(new RunnableC0338a(), 2000L);
    }

    public void doSendServiceWorkderPushMessage() {
        String strRemove;
        try {
            if (this.mResultDataList.size() > 0 && (strRemove = this.mResultDataList.remove(0)) != null && strRemove.length() > 0) {
                WVUCWebView wVUCWebView = new WVUCWebView(this.mContext);
                if (wVUCWebView.getCurrentViewCoreType() == 3) {
                    JSONObject jSONObject = new JSONObject(strRemove);
                    String strOptString = jSONObject.optString("workerId");
                    String strOptString2 = jSONObject.optString("data");
                    Bundle bundle = new Bundle();
                    bundle.putString("appId", strOptString);
                    bundle.putString("message", strOptString2);
                    bundle.putString("messageId", System.currentTimeMillis() + "");
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51727i(TAG, "WVWebPushService, send message to uc core: " + bundle + ", uc core type: " + wVUCWebView.getCurrentViewCoreType());
                    }
                    UCCore.notifyCoreEvent(2, bundle, new C0339b());
                }
                wVUCWebView.destroy();
            }
        } catch (Throwable th2) {
            AbstractC14671l.m51722d(TAG, "WVWebPushService,  onEvent: " + th2.getMessage());
        }
    }

    public String getUtdidBySdk() {
        try {
            Method declaredMethod = UTDevice.class.getDeclaredMethod("getUtdid", Context.class);
            declaredMethod.setAccessible(true);
            String str = (String) declaredMethod.invoke(null, this.mContext);
            AbstractC14671l.m51727i(TAG, "getUtdidBySdk utdid: " + str);
            return str;
        } catch (Throwable th2) {
            AbstractC14671l.m51722d(TAG, "getUtdidBySdk cd exception : " + th2);
            return null;
        }
    }

    @Override // p142d0.InterfaceC13869b
    public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
        switch (i11) {
            case 5001:
                String str = (String) objArr[0];
                String str2 = new String((byte[]) objArr[1]);
                try {
                    AbstractC14671l.m51727i(TAG, "WVWebPushService, " + str + ": " + str2);
                    if (swServiceId.equalsIgnoreCase(str)) {
                        this.mResultDataList.add(str2);
                        sendServiceWorkderPushMessage();
                        break;
                    }
                } catch (Throwable th2) {
                    AbstractC14671l.m51722d(TAG, "WVWebPushService,  onEvent: " + th2.getMessage());
                    return null;
                }
                break;
            case 5002:
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51727i(TAG, "ACCS connect");
                    break;
                }
                break;
            case 5003:
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51727i(TAG, "ACCS disconnect");
                    break;
                }
                break;
        }
        return null;
    }
}
