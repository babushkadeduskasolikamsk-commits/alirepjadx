package android.taobao.windvane.extra.jsbridge;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.connect.C0305c;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.connect.HttpConnector;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import android.widget.Toast;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p172e.AbstractC14102c;
import p173e0.C14103a;
import p202f.C14319a;
import p234g.AbstractC14659c;
import p234g.C14657a;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;
import p377l.AbstractC18814a;
import p502q.C20314a;

/* loaded from: classes.dex */
public class WVServer extends WVApiPlugin implements Handler.Callback {
    public static final String API_SERVER = "WVServer";
    private static final int NOTIFY_RESULT = 500;
    private static final int NOT_REG_LOGIN = 510;
    static boolean NeedApiLock = false;
    private static final String TAG = "WVServer";
    static long lastlocktime;
    static long notiTime;
    private Handler mHandler;
    private ExecutorService singleExecutor = Executors.newSingleThreadExecutor();
    private LinkedBlockingQueue<C14103a> lockQueue = new LinkedBlockingQueue<>();
    private final Object lockLock = new Object();
    private Object jsContext = null;
    private String mParams = null;
    private boolean needLock = false;
    private boolean isUserLogin = false;

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVServer$a */
    /* loaded from: classes3.dex */
    public class DialogInterfaceOnClickListenerC0311a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC0311a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
        }
    }

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVServer$b */
    /* loaded from: classes3.dex */
    public class RunnableC0312b implements Runnable {
        public RunnableC0312b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(((WVApiPlugin) WVServer.this).mContext, "哎呦喂，被挤爆啦，请稍后重试", 1).show();
        }
    }

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVServer$c */
    /* loaded from: classes3.dex */
    public class RunnableC0313c implements Runnable {
        public RunnableC0313c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(((WVApiPlugin) WVServer.this).mContext, " 哎呦喂，被挤爆啦，请稍后重试", 1).show();
        }
    }

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVServer$e */
    /* loaded from: classes3.dex */
    public class RunnableC0315e implements Runnable {

        /* renamed from: a */
        public Object f813a;

        /* renamed from: b */
        public String f814b;

        public RunnableC0315e(Object obj, String str) {
            this.f813a = obj;
            this.f814b = str;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            C14103a c14103a;
            boolean z11;
            C0316a params = WVServer.this.parseParams(this.f814b);
            if (params == null) {
                C0314d c0314d = WVServer.this.new C0314d(this.f813a);
                c0314d.m1001b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_PARAM_ERR"));
                WVServer.this.callResult(c0314d);
                return;
            }
            if (WVServer.this.needLock) {
                synchronized (WVServer.this.lockLock) {
                    try {
                        int size = WVServer.this.lockQueue.size();
                        c14103a = (C14103a) WVServer.this.lockQueue.peek();
                        if (AbstractC14671l.m51726h()) {
                            AbstractC14671l.m51719a("WVServer", "queue size: " + size + " lock: " + c14103a);
                        }
                        z11 = WVServer.this.lockQueue.offer(new C14103a()) && size > 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z11 && c14103a != null) {
                    c14103a.m49816b();
                }
            }
            WVServer.this.mParams = this.f814b;
            WVServer.this.jsContext = this.f813a;
            C0305c c0305cWrapRequest = WVServer.this.wrapRequest(params);
            if (c0305cWrapRequest == null) {
                AbstractC14671l.m51739u("WVServer", "HttpRequest is null, and do nothing");
            } else {
                WVServer.this.parseResult(this.f813a, new HttpConnector().m969c(c0305cWrapRequest));
            }
        }
    }

    public WVServer() {
        this.mHandler = null;
        this.mHandler = new Handler(Looper.getMainLooper(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callResult(C0314d c0314d) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 500;
        messageObtain.obj = c0314d;
        this.mHandler.sendMessage(messageObtain);
    }

    private void notifyNext() {
        C14103a c14103aPoll;
        if (this.needLock) {
            synchronized (this.lockLock) {
                c14103aPoll = this.lockQueue.poll();
            }
            if (c14103aPoll != null) {
                c14103aPoll.m49815a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0316a parseParams(String str) {
        try {
            C0316a c0316a = new C0316a();
            JSONObject jSONObject = new JSONObject(str);
            c0316a.f816a = jSONObject.getString(MtopJSBridge.MtopJSParam.API);
            c0316a.f817b = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "*");
            c0316a.f818c = jSONObject.optInt("post", 0) != 0;
            c0316a.f819d = jSONObject.optInt("ecode", 0) != 0;
            c0316a.f820e = jSONObject.optInt("isSec", 1) != 0;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c0316a.m1006a(next, jSONObjectOptJSONObject.getString(next));
                }
            }
            return c0316a;
        } catch (JSONException unused) {
            AbstractC14671l.m51722d("WVServer", "parseParams error, param=" + str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseResult(Object obj, C0306d c0306d) throws JSONException {
        C0314d c0314d = new C0314d(obj);
        c0314d.m1001b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_FAILED"));
        c0314d.m1000a("code", String.valueOf(c0306d.m990d()));
        if (!c0306d.m991e() || c0306d.m988b() == null) {
            AbstractC14671l.m51719a("WVServer", "parseResult: request illegal, response is null");
            int iM990d = c0306d.m990d();
            if (iM990d == 420 || iM990d == 499 || iM990d == 599) {
                lastlocktime = System.currentTimeMillis();
                NeedApiLock = true;
                Handler handler = this.mHandler;
                if (handler != null) {
                    handler.post(new RunnableC0312b());
                }
            } else if (iM990d >= 410 && iM990d <= 419) {
                Map mapM989c = c0306d.m989c();
                String str = (mapM989c == null || !mapM989c.containsKey("location")) ? "http://h5.m.taobao.com/" : (String) mapM989c.get("location");
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                intent.setPackage(this.mContext.getPackageName());
                try {
                    this.mContext.startActivity(intent);
                    Handler handler2 = this.mHandler;
                    if (handler2 != null) {
                        handler2.post(new RunnableC0313c());
                    }
                } catch (Exception unused) {
                }
            }
            callResult(c0314d);
            return;
        }
        try {
            String str2 = new String(c0306d.m988b(), OConstant.UTF_8);
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVServer", "parseResult: content=" + str2);
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                jSONObject.put("code", String.valueOf(c0306d.m990d()));
                JSONArray jSONArray = jSONObject.getJSONArray(ANetBridge.RESULT_KEY);
                int length = jSONArray.length();
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    String string = jSONArray.getString(i11);
                    if (string.startsWith("SUCCESS")) {
                        c0314d.m1005f(true);
                        break;
                    } else {
                        if (string.startsWith("ERR_SID_INVALID")) {
                            AtomicBoolean atomicBoolean = AbstractC14102c.f41678a;
                            break;
                        }
                        i11++;
                    }
                }
                c0314d.m1004e(jSONObject);
                callResult(c0314d);
            } catch (Exception unused2) {
                AbstractC14671l.m51722d("WVServer", "parseResult mtop response parse fail, content: " + str2);
                callResult(c0314d);
            }
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            callResult(c0314d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0305c wrapRequest(C0316a c0316a) {
        C14657a c14657a = new C14657a();
        c14657a.m51659c(MtopJSBridge.MtopJSParam.API, c0316a.f816a);
        c14657a.m51659c(MtopJSBridge.MtopJSParam.f38572V, c0316a.f817b);
        AtomicBoolean atomicBoolean = AbstractC14102c.f41678a;
        AbstractC14671l.m51739u("WVServer", "wrapRequest wvAdapter is not exist.");
        String strM51662a = null;
        if (c0316a.f819d) {
            this.mHandler.sendEmptyMessage(NOT_REG_LOGIN);
            return null;
        }
        c14657a.m51658b(c0316a.m1007b());
        String strM50506f = C14319a.m50506f();
        if (c0316a.f820e) {
            c14657a.m51660d(true);
            strM51662a = AbstractC14659c.m51662a(c14657a, AbstractC18814a.class);
        } else if (c0316a.f818c) {
            strM51662a = AbstractC14659c.m51662a(c14657a, AbstractC18814a.class);
        } else {
            strM50506f = AbstractC14659c.m51663b(c14657a, AbstractC18814a.class);
        }
        C0305c c0305c = new C0305c(strM50506f);
        c0305c.m985k(false);
        if (strM51662a != null) {
            c0305c.m983i("POST");
            try {
                c0305c.m984j(strM51662a.getBytes(OConstant.UTF_8));
                return c0305c;
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        return c0305c;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            C20314a.commitOffMonitor(wVCallBackContext.getWebview().getUrl(), "WVServer:" + str2, OConstant.CODE_POINT_EXP_BIND_SERVICE);
        } catch (Throwable unused) {
        }
        if (AbstractC14664e.m51691b()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - notiTime > 3600000) {
                notiTime = jCurrentTimeMillis;
                if (this.mContext instanceof Activity) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
                    builder.setMessage("因安全原因，lib-mtop.js 需升级至1.5.0以上，WVServer接口已废弃，请使用MtopWVPlugin。 详询 ：益零");
                    builder.setTitle("警告(仅debug版本会弹出)");
                    builder.setCancelable(true);
                    builder.setPositiveButton(R.string.ok, new DialogInterfaceOnClickListenerC0311a());
                    builder.create();
                    builder.show();
                }
            }
        }
        if (!"send".equals(str)) {
            return false;
        }
        if (NeedApiLock && System.currentTimeMillis() - lastlocktime < 5000) {
            Toast.makeText(this.mContext, "哎呦喂，被挤爆啦，请稍后重试", 1).show();
            return true;
        }
        NeedApiLock = false;
        send(wVCallBackContext, str2);
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws JSONException {
        int i11 = message.what;
        if (i11 == 0) {
            if (this.isUserLogin) {
                C0314d c0314d = new C0314d();
                c0314d.m1001b(ANetBridge.RESULT_KEY, new JSONArray().put("ERR_SID_INVALID"));
                Object obj = this.jsContext;
                if (obj instanceof WVCallBackContext) {
                    ((WVCallBackContext) obj).error(c0314d.toString());
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a("WVServer", "login fail, call result, " + c0314d.toString());
                }
                this.isUserLogin = false;
            }
            notifyNext();
            return true;
        }
        if (i11 == 1) {
            notifyNext();
            this.isUserLogin = false;
            this.singleExecutor.execute(new RunnableC0315e(this.jsContext, this.mParams));
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVServer", "login success, execute task, mParams:" + this.mParams);
            }
            return true;
        }
        if (i11 != 500) {
            if (i11 != NOT_REG_LOGIN) {
                return false;
            }
            C0314d c0314d2 = new C0314d();
            c0314d2.m1001b(ANetBridge.RESULT_KEY, new JSONArray().put("HY_FAILED"));
            c0314d2.m1000a("code", ShareConstants.PARAMS_INVALID);
            Object obj2 = this.jsContext;
            if (obj2 instanceof WVCallBackContext) {
                ((WVCallBackContext) obj2).error(c0314d2.toString());
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVServer", "not reg login, call fail, " + c0314d2.toString());
            }
            notifyNext();
            return true;
        }
        Object obj3 = message.obj;
        if (obj3 instanceof C0314d) {
            C0314d c0314d3 = (C0314d) obj3;
            if (c0314d3.m1003d()) {
                if (c0314d3.m1002c() instanceof WVCallBackContext) {
                    ((WVCallBackContext) c0314d3.m1002c()).success(c0314d3.toString());
                }
            } else if (c0314d3.m1002c() instanceof WVCallBackContext) {
                ((WVCallBackContext) c0314d3.m1002c()).error(c0314d3.toString());
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("WVServer", "call result, retString: " + c0314d3.toString());
            }
        }
        notifyNext();
        return true;
    }

    public boolean isLock() {
        return this.needLock;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        this.lockQueue.clear();
        this.jsContext = null;
    }

    @WindVaneInterface
    public void send(Object obj, String str) {
        this.singleExecutor.execute(new RunnableC0315e(obj, str));
    }

    public void setLock(boolean z11) {
        this.needLock = z11;
    }

    /* renamed from: android.taobao.windvane.extra.jsbridge.WVServer$d */
    /* loaded from: classes3.dex */
    public class C0314d {

        /* renamed from: a */
        public Object f809a;

        /* renamed from: b */
        public boolean f810b;

        /* renamed from: c */
        public JSONObject f811c;

        public C0314d() {
            this.f809a = null;
            this.f810b = false;
            this.f811c = new JSONObject();
        }

        /* renamed from: a */
        public void m1000a(String str, String str2) throws JSONException {
            if (str == null || str2 == null) {
                return;
            }
            try {
                this.f811c.put(str, str2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: b */
        public void m1001b(String str, JSONArray jSONArray) throws JSONException {
            if (str == null || jSONArray == null) {
                return;
            }
            try {
                this.f811c.put(str, jSONArray);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: c */
        public Object m1002c() {
            return this.f809a;
        }

        /* renamed from: d */
        public boolean m1003d() {
            return this.f810b;
        }

        /* renamed from: e */
        public void m1004e(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f811c = jSONObject;
            }
        }

        /* renamed from: f */
        public void m1005f(boolean z11) {
            this.f810b = z11;
        }

        public String toString() {
            return this.f811c.toString();
        }

        public C0314d(Object obj) {
            this.f809a = null;
            this.f810b = false;
            this.f811c = new JSONObject();
            this.f809a = obj;
        }
    }
}
