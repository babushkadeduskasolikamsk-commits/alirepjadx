package android.taobao.windvane.extra.p020uc;

import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Map;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14673n;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: android.taobao.windvane.extra.uc.g */
/* loaded from: classes3.dex */
public class C0346g implements Handler.Callback {

    /* renamed from: c */
    public static C0346g f904c = new C0346g();

    /* renamed from: a */
    public ConcurrentHashMap f905a = new ConcurrentHashMap();

    /* renamed from: b */
    public Handler f906b = new HandlerThreadC0348i("Windvane", this).m1058a();

    /* renamed from: h */
    public static synchronized C0346g m1045h() {
        return f904c;
    }

    /* renamed from: a */
    public final void m1046a(Hashtable hashtable, String str, String str2, WeakReference weakReference) {
        WVUCWebView wVUCWebView = (WVUCWebView) weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "url", TextUtils.isEmpty(str) ? "" : str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        wVUCWebView.insertH5MonitorData(str, Constants.REFERRER, str2);
        wVUCWebView.insertH5MonitorData(str, "start", String.valueOf(Long.parseLong((String) hashtable.get("start")) - wVUCWebView.mPageStart));
    }

    /* renamed from: b */
    public final void m1047b(Hashtable hashtable, String str, WeakReference weakReference) {
        WVUCWebView wVUCWebView = (WVUCWebView) weakReference.get();
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.insertH5MonitorData(str, "statusCode", (String) hashtable.get("statusCode"));
        wVUCWebView.insertH5MonitorData(str, "end", String.valueOf(Long.parseLong((String) hashtable.get("end")) - wVUCWebView.mPageStart));
    }

    /* renamed from: c */
    public final void m1048c(Object obj) {
        if (obj instanceof Hashtable) {
            Hashtable hashtable = (Hashtable) obj;
            String strM51753i = AbstractC14673n.m51753i(AbstractC14673n.m51755k((String) hashtable.get("url")));
            Enumeration enumerationKeys = this.f905a.keys();
            while (enumerationKeys.hasMoreElements()) {
                WeakReference weakReference = (WeakReference) enumerationKeys.nextElement();
                String str = (String) this.f905a.get(weakReference);
                if (str != null && str.contains(strM51753i)) {
                    m1047b(hashtable, strM51753i, weakReference);
                    return;
                }
            }
            Enumeration enumerationKeys2 = this.f905a.keys();
            while (enumerationKeys2.hasMoreElements()) {
                WeakReference weakReference2 = (WeakReference) enumerationKeys2.nextElement();
                WVUCWebView wVUCWebView = (WVUCWebView) weakReference2.get();
                if (wVUCWebView != null && wVUCWebView.containsH5MonitorData(strM51753i)) {
                    m1047b(hashtable, strM51753i, weakReference2);
                    return;
                }
            }
        }
    }

    /* renamed from: d */
    public final void m1049d(Object obj) {
        ConcurrentHashMap concurrentHashMap;
        if (!(obj instanceof WVUCWebView) || (concurrentHashMap = this.f905a) == null) {
            return;
        }
        Enumeration enumerationKeys = concurrentHashMap.keys();
        while (enumerationKeys.hasMoreElements()) {
            WeakReference weakReference = (WeakReference) enumerationKeys.nextElement();
            WVUCWebView wVUCWebView = (WVUCWebView) weakReference.get();
            if (wVUCWebView != null && obj.equals(wVUCWebView)) {
                this.f905a.remove(weakReference);
                return;
            }
        }
    }

    /* renamed from: e */
    public final void m1050e(Object obj) {
        if (obj instanceof Hashtable) {
            Hashtable hashtable = (Hashtable) obj;
            String strM51753i = AbstractC14673n.m51753i(AbstractC14673n.m51755k((String) hashtable.get("url")));
            String strM51755k = AbstractC14673n.m51755k((String) hashtable.get(Constants.REFERRER));
            if (TextUtils.isEmpty(strM51755k)) {
                if (this.f905a.containsValue(strM51753i)) {
                    Enumeration enumerationKeys = this.f905a.keys();
                    while (enumerationKeys.hasMoreElements()) {
                        WeakReference weakReference = (WeakReference) enumerationKeys.nextElement();
                        if (weakReference.get() != null && ((String) this.f905a.get(weakReference)).equals(strM51753i)) {
                            m1046a(hashtable, strM51753i, strM51755k, weakReference);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (this.f905a.containsValue(strM51755k)) {
                Enumeration enumerationKeys2 = this.f905a.keys();
                while (enumerationKeys2.hasMoreElements()) {
                    WeakReference weakReference2 = (WeakReference) enumerationKeys2.nextElement();
                    if (weakReference2.get() != null && ((String) this.f905a.get(weakReference2)).equals(strM51755k)) {
                        m1046a(hashtable, strM51753i, strM51755k, weakReference2);
                        return;
                    }
                }
                return;
            }
            Enumeration enumerationKeys3 = this.f905a.keys();
            while (enumerationKeys3.hasMoreElements()) {
                WeakReference weakReference3 = (WeakReference) enumerationKeys3.nextElement();
                if (weakReference3.get() != null && ((WVUCWebView) weakReference3.get()).containsH5MonitorData(strM51755k)) {
                    m1046a(hashtable, strM51753i, strM51755k, weakReference3);
                    return;
                }
            }
        }
    }

    /* renamed from: f */
    public final void m1051f(Object obj) {
        if (obj instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) obj;
            if ((arrayList.get(0) instanceof WVUCWebView) && (arrayList.get(1) instanceof String)) {
                WVUCWebView wVUCWebView = (WVUCWebView) arrayList.get(0);
                String strM51753i = AbstractC14673n.m51753i(AbstractC14673n.m51755k((String) arrayList.get(1)));
                Enumeration enumerationKeys = this.f905a.keys();
                while (enumerationKeys.hasMoreElements()) {
                    WeakReference weakReference = (WeakReference) enumerationKeys.nextElement();
                    WVUCWebView wVUCWebView2 = (WVUCWebView) weakReference.get();
                    if (wVUCWebView2 != null && wVUCWebView.equals(wVUCWebView2)) {
                        wVUCWebView2.clearH5MonitorData();
                        this.f905a.put(weakReference, strM51753i);
                        return;
                    }
                }
                this.f905a.put(new WeakReference(wVUCWebView), strM51753i);
            }
        }
    }

    /* renamed from: g */
    public String m1052g(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Enumeration enumerationKeys = this.f905a.keys();
        while (enumerationKeys.hasMoreElements()) {
            WeakReference weakReference = (WeakReference) enumerationKeys.nextElement();
            WVUCWebView wVUCWebView = (WVUCWebView) weakReference.get();
            if (wVUCWebView != null && str.equals(AbstractC14673n.m51754j((String) this.f905a.get(weakReference)))) {
                AbstractC14671l.m51727i("UCNetworkDelegate", "Get bizCode : " + wVUCWebView.bizCode);
                return wVUCWebView.bizCode;
            }
        }
        return "";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 273:
                m1050e(message.obj);
                return false;
            case 274:
                m1048c(message.obj);
                return false;
            case 275:
                m1049d(message.obj);
                break;
            case 276:
                break;
            default:
                return false;
        }
        m1051f(message.obj);
        return false;
    }

    /* renamed from: i */
    public void m1053i(int i11, String str) {
        if (this.f905a == null || str == null) {
            return;
        }
        Message messageObtainMessage = this.f906b.obtainMessage();
        messageObtainMessage.what = 274;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        String strValueOf = String.valueOf(i11);
        hashtable.put("statusCode", strValueOf);
        hashtable.put("end", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        AbstractC14671l.m51719a("UCNetworkDelegate", "onFinish : " + str + " statusCode: " + strValueOf);
        this.f906b.sendMessage(messageObtainMessage);
    }

    /* renamed from: j */
    public void m1054j(Map map, String str) {
        if (this.f905a == null || map == null || str == null) {
            return;
        }
        Message messageObtainMessage = this.f906b.obtainMessage();
        messageObtainMessage.what = 273;
        Hashtable hashtable = new Hashtable();
        hashtable.put("url", str);
        String str2 = (String) map.get("Referer");
        hashtable.put(Constants.REFERRER, TextUtils.isEmpty(str2) ? "" : str2);
        hashtable.put("start", String.valueOf(System.currentTimeMillis()));
        messageObtainMessage.obj = hashtable;
        AbstractC14671l.m51719a("UCNetworkDelegate", "onSendRequest : " + str + " Referer: " + str2);
        this.f906b.sendMessage(messageObtainMessage);
    }

    /* renamed from: k */
    public void m1055k(WVUCWebView wVUCWebView, String str) {
        Message messageObtainMessage = this.f906b.obtainMessage();
        messageObtainMessage.what = 276;
        ArrayList arrayList = new ArrayList();
        arrayList.add(wVUCWebView);
        arrayList.add(str);
        messageObtainMessage.obj = arrayList;
        this.f906b.sendMessage(messageObtainMessage);
    }

    /* renamed from: l */
    public void m1056l(WVUCWebView wVUCWebView) {
        Message messageObtainMessage = this.f906b.obtainMessage();
        messageObtainMessage.what = 275;
        messageObtainMessage.obj = wVUCWebView;
        this.f906b.sendMessage(messageObtainMessage);
    }
}
