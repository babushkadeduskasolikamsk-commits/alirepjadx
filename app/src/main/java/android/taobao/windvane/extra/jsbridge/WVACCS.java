package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p235g0.AbstractC14671l;
import p317j0.InterfaceC17370c;

/* loaded from: classes.dex */
public class WVACCS extends WVApiPlugin {
    private static final String serviceClassName = "android.taobao.windvane.extra.jsbridge.WVACCSService";
    private static final String serviceIdDefault = "windvane";
    private ArrayList<String> serviceIdList = new ArrayList<>();

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVACCS$a */
    /* loaded from: classes3.dex */
    public static class C0308a implements InterfaceC13869b {

        /* renamed from: a */
        public WeakReference f797a;

        public C0308a(InterfaceC17370c interfaceC17370c) {
            this.f797a = new WeakReference(interfaceC17370c);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            InterfaceC17370c interfaceC17370c = (InterfaceC17370c) this.f797a.get();
            if (interfaceC17370c == null) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51722d("ACCS", "webview is recycled");
                }
                return null;
            }
            switch (i11) {
                case 5001:
                    String str = (String) objArr[0];
                    String str2 = new String((byte[]) objArr[1]);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("serviceId", str);
                        jSONObject.put("resultData", str2);
                        String string = jSONObject.toString();
                        interfaceC17370c.fireEvent("WV.Event.ACCS.OnData", string);
                        if (AbstractC14671l.m51726h()) {
                            AbstractC14671l.m51727i("ACCS", string);
                        }
                    } catch (Throwable unused) {
                    }
                    return null;
                case 5002:
                    interfaceC17370c.fireEvent("WV.Event.ACCS.OnConnected", "{}");
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51722d("ACCS", "ACCS connect");
                    }
                    return null;
                case 5003:
                    interfaceC17370c.fireEvent("WV.Event.ACCS.OnDisConnected", "{}");
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51722d("ACCS", "ACCS disconnect");
                    }
                    return null;
                default:
                    return null;
            }
        }
    }

    private void bindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString("serviceId", "");
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            return;
        }
        if (this.serviceIdList == null) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                this.serviceIdList = arrayList;
                arrayList.add(serviceIdDefault);
                ACCSManager.registerSerivce(this.mContext.getApplicationContext(), serviceIdDefault, serviceClassName);
            } catch (Exception unused2) {
            }
        }
        if (this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext == null) {
                wVCallBackContext.error();
                return;
            }
            this.serviceIdList.add(strOptString);
            ACCSManager.registerSerivce(this.mContext.getApplicationContext(), strOptString, serviceClassName);
            wVCallBackContext.success();
        }
    }

    private void connectionState(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        WVResult wVResult = new WVResult();
        try {
            if (ACCSManager.getChannelState(this.mContext) == null) {
                wVResult.addData("status", "false");
                wVCallBackContext.error();
            }
        } catch (Exception unused) {
            wVResult.addData("status", "false");
            wVCallBackContext.error();
        }
        wVResult.addData("status", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        wVCallBackContext.success(wVResult);
    }

    private void init(Context context) {
        C13871d.m49175c().m49176a(new C0308a(this.mWebView));
    }

    private void setData(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        ACCSManager.AccsRequest accsRequest;
        String strOptString2;
        JSONObject jSONObject;
        URL url;
        String str2 = null;
        try {
            jSONObject = new JSONObject(str);
            strOptString2 = jSONObject.optString("serviceId", "");
            try {
            } catch (JSONException unused) {
                strOptString = null;
                accsRequest = null;
            }
        } catch (JSONException unused2) {
            strOptString = null;
            accsRequest = null;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "serviceId " + strOptString2 + " is not bind!");
            wVCallBackContext.error(wVResult);
            return;
        }
        String strOptString3 = jSONObject.optString("userId", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("options");
        strOptString = jSONObject.optString("data", "");
        try {
        } catch (JSONException unused3) {
            accsRequest = null;
        }
        if (jSONObjectOptJSONObject == null) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            return;
        }
        String strOptString4 = jSONObjectOptJSONObject.optString(Constants.KEY_DATA_ID, "");
        String strOptString5 = jSONObjectOptJSONObject.optString(Constants.KEY_HOST, "");
        String strOptString6 = jSONObjectOptJSONObject.optString("tag", "");
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("isUnit", false);
        int iOptInt = jSONObjectOptJSONObject.optInt(MtopJSBridge.MtopJSParam.TIMEOUT, 0);
        String strOptString7 = jSONObjectOptJSONObject.optString("target", "");
        String strOptString8 = jSONObjectOptJSONObject.optString(Constants.KEY_BUSINESSID, "");
        try {
            url = new URL(strOptString5);
        } catch (Exception unused4) {
            url = null;
        }
        accsRequest = new ACCSManager.AccsRequest(strOptString3, strOptString2, strOptString.getBytes(), strOptString4, strOptString7, url, strOptString8);
        try {
            accsRequest.setTag(strOptString6);
            accsRequest.setIsUnitBusiness(zOptBoolean);
            accsRequest.setTimeOut(iOptInt);
        } catch (JSONException unused5) {
            str2 = strOptString2;
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            strOptString2 = str2;
            if (TextUtils.isEmpty(strOptString2)) {
            }
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
        }
        if (!TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString) || accsRequest == null) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
        } else {
            ACCSManager.sendData(this.mContext, accsRequest);
            wVCallBackContext.success();
        }
    }

    private void unBindService(WVCallBackContext wVCallBackContext, String str) {
        String strOptString;
        try {
            strOptString = new JSONObject(str).optString("serviceId", "");
        } catch (JSONException unused) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            strOptString = null;
        }
        if (TextUtils.isEmpty(strOptString)) {
            wVCallBackContext.error(new WVResult("HY_PARAM_ERR"));
            return;
        }
        if (this.serviceIdList == null) {
            this.serviceIdList = new ArrayList<>();
        }
        if (!this.serviceIdList.contains(strOptString)) {
            wVCallBackContext.success();
        } else {
            if (this.mContext == null) {
                wVCallBackContext.error();
                return;
            }
            this.serviceIdList.remove(strOptString);
            ACCSManager.unregisterService(this.mContext.getApplicationContext(), strOptString);
            wVCallBackContext.success();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("bindService".equals(str)) {
            bindService(wVCallBackContext, str2);
            return true;
        }
        if ("unBindService".equals(str)) {
            unBindService(wVCallBackContext, str2);
            return true;
        }
        if ("setData".equals(str)) {
            setData(wVCallBackContext, str2);
            return true;
        }
        if (!"connectionState".equals(str)) {
            return false;
        }
        connectionState(wVCallBackContext, str2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, InterfaceC17370c interfaceC17370c) {
        super.initialize(context, interfaceC17370c);
        init(context);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        if (this.mContext != null && this.serviceIdList != null) {
            for (int i11 = 0; i11 < this.serviceIdList.size(); i11++) {
                ACCSManager.unregisterService(this.mContext.getApplicationContext(), this.serviceIdList.get(i11));
            }
            this.serviceIdList.clear();
            this.serviceIdList = null;
        }
        super.onDestroy();
    }
}
