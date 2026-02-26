package android.taobao.windvane.jsbridge;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.alibaba.fastjson.JSON;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import p235g0.AbstractC14671l;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.InterfaceC17370c;
import p502q.C20327n;

/* loaded from: classes.dex */
public class WVJsBridge implements Handler.Callback {
    public static final int CALL_ALIAS = 7;
    public static final int CALL_DESTROY = 8;
    public static final int CALL_EXECUTE = 0;
    public static final int CALL_METHOD = 1;
    public static final int CLOSED = 4;
    public static final int ERROR_EXECUTE = 6;
    public static final int NO_CLASS = 5;
    public static final int NO_METHOD = 2;
    public static final int NO_PERMISSION = 3;
    private static final String TAG = "WVJsBridge";
    public static boolean enableGetParamByJs = true;
    private static Handler mHandler;
    private static WVJsBridge mJsBridge;
    private boolean mSkipPreprocess;
    private boolean enabled = true;
    private boolean isInit = false;
    public ArrayList<WVCallMethodContext> mTailBridges = null;

    /* renamed from: android.taobao.windvane.jsbridge.WVJsBridge$a */
    /* loaded from: classes3.dex */
    public class C0358a implements ValueCallback {

        /* renamed from: a */
        public final /* synthetic */ WVCallMethodContext f968a;

        /* renamed from: b */
        public final /* synthetic */ String f969b;

        /* renamed from: android.taobao.windvane.jsbridge.WVJsBridge$a$a */
        public class a extends AsyncTask {
            public a() {
            }

            @Override // android.os.AsyncTask
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) throws NoSuchMethodException, SecurityException {
                C0358a c0358a = C0358a.this;
                WVJsBridge.this.callMethod(c0358a.f968a, c0358a.f969b);
                return null;
            }
        }

        public C0358a(WVCallMethodContext wVCallMethodContext, String str) {
            this.f968a = wVCallMethodContext;
            this.f969b = str;
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) {
            if (str.startsWith("\"")) {
                str = JSON.parse(str).toString();
            }
            if (!TextUtils.isEmpty(str)) {
                this.f968a.params = str;
            }
            new a().execute(new Void[0]);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.WVJsBridge$b */
    /* loaded from: classes3.dex */
    public class AsyncTaskC0359b extends AsyncTask {

        /* renamed from: a */
        public final /* synthetic */ WVCallMethodContext f972a;

        /* renamed from: b */
        public final /* synthetic */ String f973b;

        public AsyncTaskC0359b(WVCallMethodContext wVCallMethodContext, String str) {
            this.f972a = wVCallMethodContext;
            this.f973b = str;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) throws NoSuchMethodException, SecurityException {
            WVJsBridge.this.callMethod(this.f972a, this.f973b);
            return null;
        }
    }

    private WVJsBridge() {
        mHandler = new Handler(Looper.getMainLooper(), this);
    }

    public static void aftercallMethod(WVCallMethodContext wVCallMethodContext, String str) throws NoSuchMethodException, SecurityException {
        Map<String, String> originalPlugin = WVPluginManager.getOriginalPlugin(wVCallMethodContext.objectName, wVCallMethodContext.methodName);
        if (originalPlugin != null) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51727i(TAG, "call method through alias name. newObject: " + originalPlugin.get("name") + " newMethod: " + originalPlugin.get("method"));
            }
            wVCallMethodContext.objectName = originalPlugin.get("name");
            wVCallMethodContext.methodName = originalPlugin.get("method");
            startCall(7, wVCallMethodContext);
        }
        Object jsObject = wVCallMethodContext.webview.getJsObject(wVCallMethodContext.objectName);
        if (jsObject == null) {
            AbstractC14671l.m51739u(TAG, "callMethod: Plugin " + wVCallMethodContext.objectName + " didn't found, you should call WVPluginManager.registerPlugin first.");
            startCall(5, wVCallMethodContext);
            return;
        }
        if (jsObject instanceof WVApiPlugin) {
            wVCallMethodContext.classinstance = jsObject;
            startCall(0, wVCallMethodContext);
            return;
        }
        if (jsObject instanceof String) {
            AbstractC14671l.m51722d(TAG, "cannot call method for context is null");
            startCall(8, wVCallMethodContext);
            return;
        }
        try {
            if (wVCallMethodContext.methodName != null) {
                Method method = jsObject.getClass().getMethod(wVCallMethodContext.methodName, Object.class, String.class);
                if (method.isAnnotationPresent(WindVaneInterface.class)) {
                    wVCallMethodContext.classinstance = jsObject;
                    wVCallMethodContext.method = method;
                    startCall(1, wVCallMethodContext);
                } else {
                    AbstractC14671l.m51739u(TAG, "callMethod: Method " + wVCallMethodContext.methodName + " didn't has @WindVaneInterface annotation, obj=" + wVCallMethodContext.objectName);
                }
            }
        } catch (NoSuchMethodException unused) {
            AbstractC14671l.m51722d(TAG, "callMethod: Method " + wVCallMethodContext.methodName + " didn't found. It must has two parameter, Object.class and String.class, obj=" + wVCallMethodContext.objectName);
        }
    }

    public static synchronized WVJsBridge getInstance() {
        try {
            if (mJsBridge == null) {
                mJsBridge = new WVJsBridge();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return mJsBridge;
    }

    private WVCallMethodContext getRequest(String str) {
        if (str != null && str.startsWith("hybrid://")) {
            try {
                WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
                int iIndexOf = str.indexOf(58, 9);
                wVCallMethodContext.objectName = str.substring(9, iIndexOf);
                int iIndexOf2 = str.indexOf(47, iIndexOf);
                wVCallMethodContext.token = str.substring(iIndexOf + 1, iIndexOf2);
                int iIndexOf3 = str.indexOf(63, iIndexOf2);
                if (iIndexOf3 > 0) {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1, iIndexOf3);
                    wVCallMethodContext.params = str.substring(iIndexOf3 + 1);
                } else {
                    wVCallMethodContext.methodName = str.substring(iIndexOf2 + 1);
                }
                if (wVCallMethodContext.objectName.length() > 0 && wVCallMethodContext.token.length() > 0) {
                    if (wVCallMethodContext.methodName.length() > 0) {
                        return wVCallMethodContext;
                    }
                }
            } catch (StringIndexOutOfBoundsException unused) {
            }
        }
        return null;
    }

    public static void startCall(int i11, WVCallMethodContext wVCallMethodContext) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i11;
        messageObtain.obj = wVCallMethodContext;
        mHandler.sendMessage(messageObtain);
    }

    public void callMethod(InterfaceC17370c interfaceC17370c, String str) {
        callMethod(interfaceC17370c, str, null, null);
    }

    public void destroy() {
        this.isInit = false;
    }

    public void exCallMethod(WVPluginEntryManager wVPluginEntryManager, WVCallMethodContext wVCallMethodContext, IJsApiFailedCallBack iJsApiFailedCallBack, IJsApiSucceedCallBack iJsApiSucceedCallBack) {
        if (wVCallMethodContext != null) {
            wVCallMethodContext.failedCallBack = iJsApiFailedCallBack;
            wVCallMethodContext.succeedCallBack = iJsApiSucceedCallBack;
            if (TextUtils.isEmpty(wVCallMethodContext.params)) {
                wVCallMethodContext.params = "{}";
            }
            AbstractC14671l.m51727i(TAG, "before call object=[" + wVCallMethodContext.objectName + "].");
            String str = wVCallMethodContext.objectName;
            if (str != null) {
                Object entry = wVPluginEntryManager.getEntry(str);
                wVCallMethodContext.classinstance = entry;
                if (entry instanceof WVApiPlugin) {
                    startCall(0, wVCallMethodContext);
                } else {
                    startCall(2, wVCallMethodContext);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws JSONException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        String str;
        WVCallMethodContext wVCallMethodContext = (WVCallMethodContext) message.obj;
        if (wVCallMethodContext == null) {
            AbstractC14671l.m51722d(TAG, "CallMethodContext is null, and do nothing.");
            return false;
        }
        WVCallBackContext wVCallBackContext = new WVCallBackContext(wVCallMethodContext.webview, wVCallMethodContext.token, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.succeedCallBack, wVCallMethodContext.failedCallBack);
        Object obj = wVCallMethodContext.classinstance;
        if (obj != null) {
            wVCallBackContext.setInstancename(obj.getClass().getName());
        }
        str = "{}";
        switch (message.what) {
            case 0:
                Object obj2 = wVCallMethodContext.classinstance;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("call method=[");
                sb2.append(wVCallMethodContext.objectName);
                sb2.append(".");
                sb2.append(wVCallMethodContext.methodName);
                sb2.append("], object=[");
                sb2.append(obj2 == null ? null : obj2.getClass().getSimpleName());
                sb2.append("].");
                AbstractC14671l.m51727i(TAG, sb2.toString());
                if (!((WVApiPlugin) obj2).executeSafe(wVCallMethodContext.methodName, TextUtils.isEmpty(wVCallMethodContext.params) ? "{}" : wVCallMethodContext.params, wVCallBackContext)) {
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51739u(TAG, "WVApiPlugin execute failed.object:" + wVCallMethodContext.objectName + ", method: " + wVCallMethodContext.methodName);
                    }
                    startCall(6, wVCallMethodContext);
                    break;
                } else {
                    try {
                        ConcurrentHashMap concurrentHashMap = InterfaceC17370c.f50315i0;
                        String str2 = wVCallMethodContext.objectName + "." + wVCallMethodContext.methodName;
                        concurrentHashMap.put(str2, concurrentHashMap.containsKey(str2) ? Integer.valueOf(((Integer) concurrentHashMap.get(str2)).intValue() + 1) : 1);
                        break;
                    } catch (Exception unused) {
                        break;
                    }
                }
            case 1:
                Object obj3 = wVCallMethodContext.classinstance;
                try {
                    Method method = wVCallMethodContext.method;
                    if (!TextUtils.isEmpty(wVCallMethodContext.params)) {
                        str = wVCallMethodContext.params;
                    }
                    method.invoke(obj3, wVCallBackContext, str);
                    break;
                } catch (Exception e11) {
                    AbstractC14671l.m51722d(TAG, "call method " + wVCallMethodContext.method + " exception. " + e11.getMessage());
                    break;
                }
            case 2:
                WVResult wVResult = new WVResult();
                wVResult.setResult(WVResult.NO_METHOD);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("No Method Error: method=[");
                sb3.append(wVCallMethodContext.objectName);
                sb3.append(".");
                sb3.append(wVCallMethodContext.methodName);
                sb3.append("]");
                sb3.append(",url=[");
                sb3.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb3.append("]");
                wVResult.addData("msg", sb3.toString());
                wVCallBackContext.error(wVResult);
                break;
            case 3:
                WVResult wVResult2 = new WVResult();
                wVResult2.setResult(WVResult.NO_PERMISSION);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("method=[");
                sb4.append(wVCallMethodContext.objectName);
                sb4.append(".");
                sb4.append(wVCallMethodContext.methodName);
                sb4.append("]");
                sb4.append(",url=[");
                sb4.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb4.append("]");
                wVResult2.addData("msg", sb4.toString());
                wVCallBackContext.error(wVResult2);
                break;
            case 4:
                WVResult wVResult3 = new WVResult();
                wVResult3.setResult(WVResult.CLOSED);
                StringBuilder sb5 = new StringBuilder();
                sb5.append("method=[");
                sb5.append(wVCallMethodContext.objectName);
                sb5.append(".");
                sb5.append(wVCallMethodContext.methodName);
                sb5.append("]");
                sb5.append(",url=[");
                sb5.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb5.append("]");
                wVResult3.addData("msg", sb5.toString());
                wVCallBackContext.error(wVResult3);
                break;
            case 5:
                WVResult wVResult4 = new WVResult();
                wVResult4.setResult(WVResult.NO_METHOD);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("No Class Error: method=[");
                sb6.append(wVCallMethodContext.objectName);
                sb6.append(".");
                sb6.append(wVCallMethodContext.methodName);
                sb6.append("]");
                sb6.append(",url=[");
                sb6.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb6.append("]");
                wVResult4.addData("msg", sb6.toString());
                wVCallBackContext.error(wVResult4);
                break;
            case 6:
                WVResult wVResult5 = new WVResult();
                wVResult5.setResult(WVResult.NO_METHOD);
                StringBuilder sb7 = new StringBuilder();
                sb7.append("Execute error:method=[");
                sb7.append(wVCallMethodContext.objectName);
                sb7.append(".");
                sb7.append(wVCallMethodContext.methodName);
                sb7.append("]");
                sb7.append(",url=[");
                sb7.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                sb7.append("]");
                wVResult5.addData("msg", sb7.toString());
                wVCallBackContext.error(wVResult5);
                break;
            case 7:
                WVResult wVResult6 = new WVResult();
                wVResult6.setResult("CALL_ALIAS");
                wVResult6.addData("msg", wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                wVResult6.setSuccess();
                wVCallBackContext.commitJsBridgeReturn(wVResult6);
                break;
            case 8:
                WVResult wVResult7 = new WVResult();
                wVResult7.setResult("HY_FAILED");
                StringBuilder sb8 = new StringBuilder();
                sb8.append("Null Context Error:");
                sb8.append(wVCallBackContext.getWebview() != null ? wVCallBackContext.getWebview().getUrl() : "");
                wVResult7.addData("msg", sb8.toString());
                wVCallBackContext.error(wVResult7);
                break;
        }
        return false;
        return true;
        return true;
    }

    public synchronized void init() {
        this.isInit = true;
    }

    public void setEnabled(boolean z11) {
        this.enabled = z11;
    }

    public void skipPreprocess() {
        this.mSkipPreprocess = true;
    }

    public synchronized void tryToRunTailBridges() {
        try {
            ArrayList<WVCallMethodContext> arrayList = this.mTailBridges;
            if (arrayList != null) {
                Iterator<WVCallMethodContext> it = arrayList.iterator();
                while (it.hasNext()) {
                    WVCallMethodContext next = it.next();
                    aftercallMethod(next, "");
                    AbstractC14671l.m51727i(TAG, "excute TailJSBridge : " + next.objectName + " : " + next.methodName);
                }
                this.mTailBridges.clear();
                this.mTailBridges = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void callMethod(InterfaceC17370c interfaceC17370c, String str, IJsApiSucceedCallBack iJsApiSucceedCallBack, IJsApiFailedCallBack iJsApiFailedCallBack) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(TAG, "callMethod: url=" + str);
        }
        if (!this.isInit) {
            AbstractC14671l.m51739u(TAG, "jsbridge is not init.");
            return;
        }
        WVCallMethodContext request = getRequest(str);
        if (request == null) {
            AbstractC14671l.m51739u(TAG, "url format error and call canceled. url=" + str);
            return;
        }
        request.webview = interfaceC17370c;
        if (iJsApiSucceedCallBack != null) {
            request.succeedCallBack = iJsApiSucceedCallBack;
        }
        if (iJsApiFailedCallBack != null) {
            request.failedCallBack = iJsApiFailedCallBack;
        }
        String url = interfaceC17370c.getUrl();
        if (enableGetParamByJs) {
            try {
                JSON.parse(request.params);
            } catch (Throwable th2) {
                if (C20327n.getJsBridgeMonitor() != null) {
                    C20327n.getJsBridgeMonitor().commitParamParseError(url, th2.getMessage(), request.params, request.objectName + "." + request.methodName);
                }
                interfaceC17370c.evaluateJavascript(String.format("javascript:window.WindVane&&window.WindVane.getParam(%s);", request.token), new C0358a(request, url));
                return;
            }
        }
        new AsyncTaskC0359b(request, url).execute(new Void[0]);
    }

    public void callMethod(WVCallMethodContext wVCallMethodContext, String str) throws NoSuchMethodException, SecurityException {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(TAG, "callMethod-obj:" + wVCallMethodContext.objectName + " method:" + wVCallMethodContext.methodName + " param:" + wVCallMethodContext.params + " sid:" + wVCallMethodContext.token);
        }
        if (this.enabled && wVCallMethodContext.webview != null) {
            if (!this.mSkipPreprocess) {
                if (WVJsbridgeService.getPagePreprocessors() != null && !WVJsbridgeService.getPagePreprocessors().isEmpty()) {
                    for (WVJSAPIPageAuth wVJSAPIPageAuth : WVJsbridgeService.getPagePreprocessors()) {
                        if (wVJSAPIPageAuth.needAuth(wVCallMethodContext.webview)) {
                            if (wVJSAPIPageAuth.apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                                aftercallMethod(wVCallMethodContext, str);
                                return;
                            } else {
                                startCall(3, wVCallMethodContext);
                                return;
                            }
                        }
                    }
                }
                if (WVJsbridgeService.getJSBridgePreprocessors() != null && !WVJsbridgeService.getJSBridgePreprocessors().isEmpty()) {
                    Iterator<WVJSAPIAuthCheck> it = WVJsbridgeService.getJSBridgePreprocessors().iterator();
                    while (it.hasNext()) {
                        if (!it.next().apiAuthCheck(str, wVCallMethodContext.objectName, wVCallMethodContext.methodName, wVCallMethodContext.params)) {
                            AbstractC14671l.m51739u(TAG, "preprocessor call fail, callMethod cancel.");
                            startCall(3, wVCallMethodContext);
                            return;
                        }
                    }
                }
                if (WVJsbridgeService.getJSBridgeayncPreprocessors() != null && !WVJsbridgeService.getJSBridgeayncPreprocessors().isEmpty()) {
                    Iterator<WVAsyncAuthCheck> it2 = WVJsbridgeService.getJSBridgeayncPreprocessors().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().AsyncapiAuthCheck(str, wVCallMethodContext, new WVAsyncAuthCheckCallBackforJsBridge())) {
                            AbstractC14671l.m51739u(TAG, "enter  WVAsyncAuthCheck preprocessor  ");
                            return;
                        }
                    }
                }
            }
            aftercallMethod(wVCallMethodContext, str);
            return;
        }
        AbstractC14671l.m51739u(TAG, "jsbridge is closed.");
        startCall(4, wVCallMethodContext);
    }
}
