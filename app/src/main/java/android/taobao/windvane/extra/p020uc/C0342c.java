package android.taobao.windvane.extra.p020uc;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.EventHandler;
import com.p125uc.webview.export.internal.interfaces.IRequest;
import com.taobao.tao.util.ImageStrategyDecider;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p010a6.C0124e;
import p235g0.AbstractC14660a;
import p235g0.AbstractC14671l;
import p502q.C20327n;
import p616t5.InterfaceC21766l;
import p616t5.InterfaceC21767m;

/* renamed from: android.taobao.windvane.extra.uc.c */
/* loaded from: classes3.dex */
public class C0342c implements IRequest {

    /* renamed from: s */
    public static int f875s = 1;

    /* renamed from: t */
    public static int f876t = 10000;

    /* renamed from: u */
    public static int f877u = 10000;

    /* renamed from: c */
    public EventHandler f880c;

    /* renamed from: d */
    public String f881d;

    /* renamed from: e */
    public String f882e;

    /* renamed from: f */
    public Map f883f;

    /* renamed from: g */
    public Map f884g;

    /* renamed from: h */
    public Map f885h;

    /* renamed from: i */
    public Map f886i;

    /* renamed from: j */
    public long f887j;

    /* renamed from: k */
    public boolean f888k;

    /* renamed from: l */
    public boolean f889l;

    /* renamed from: m */
    public int f890m;

    /* renamed from: n */
    public int f891n;

    /* renamed from: o */
    public String f892o;

    /* renamed from: r */
    public Future f895r;

    /* renamed from: a */
    public String f878a = "alinetwork";

    /* renamed from: p */
    public final Object f893p = new Object();

    /* renamed from: q */
    public String f894q = Constants.NORMAL;

    /* renamed from: b */
    public InterfaceC21766l f879b = m1030b();

    public C0342c(EventHandler eventHandler, String str, String str2, boolean z11, Map map, Map map2, Map map3, Map map4, long j11, int i11, int i12, boolean z12, String str3) {
        this.f889l = z12;
        this.f880c = eventHandler;
        this.f881d = str;
        this.f882e = str2;
        this.f888k = z11;
        this.f885h = map;
        this.f886i = map2;
        this.f883f = map3;
        this.f884g = map4;
        this.f887j = j11;
        this.f890m = i11;
        this.f891n = i12;
        this.f892o = str3;
    }

    /* renamed from: a */
    public void m1029a() {
        WVUCWebView.isStop = false;
        if (this.f880c.isSynchronous()) {
            synchronized (this.f893p) {
                try {
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter complete will notify");
                    }
                    this.f893p.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public final InterfaceC21766l m1030b() {
        return m1031c(this.f881d, this.f882e, this.f888k, this.f885h, this.f886i, this.f883f, this.f884g, this.f887j, this.f890m, this.f891n, this.f889l);
    }

    /* renamed from: c */
    public final InterfaceC21766l m1031c(String str, String str2, boolean z11, Map map, Map map2, Map map3, Map map4, long j11, int i11, int i12, boolean z12) {
        if (z12) {
            try {
                if (AbstractC14660a.m51669f(str)) {
                    String strJustConvergeAndWebP = ImageStrategyDecider.justConvergeAndWebP(str);
                    if (!TextUtils.isEmpty(strJustConvergeAndWebP) && !strJustConvergeAndWebP.equals(str)) {
                        AbstractC14671l.m51727i(this.f878a, str + " decideUrl to : " + strJustConvergeAndWebP);
                        str = strJustConvergeAndWebP;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        try {
            C0124e c0124e = new C0124e(str);
            c0124e.mo429i(false);
            c0124e.mo434n(this.f892o);
            c0124e.mo443w(f875s);
            c0124e.mo423c(f876t);
            c0124e.mo438r(f877u);
            c0124e.mo427g(WVUCWebView.isNeedCookie(str));
            c0124e.setMethod(str2);
            if (map != null) {
                c0124e.addHeader("f-refer", "wv_h5");
                C0346g.m1045h().m1054j(map, str);
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    if (AbstractC14671l.m51726h()) {
                        AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter from uc header key=" + str3 + ",value=" + str4);
                    }
                    c0124e.addHeader(str3, str4);
                }
            }
            if (C20327n.getPerformanceMonitor() != null) {
                C20327n.getPerformanceMonitor().didResourceStartLoadAtTime(this.f881d, System.currentTimeMillis());
            }
            return c0124e;
        } catch (Exception e11) {
            AbstractC14671l.m51722d(this.f878a, " AliRequestAdapter formatAliRequest Exception" + e11.getMessage());
            return null;
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public void cancel() {
        Future future;
        if (WVUCWebView.isStop) {
            this.f894q = UCCore.EVENT_STOP;
        }
        AbstractC14671l.m51722d(this.f878a, "cancel id= " + this.f880c.hashCode() + ", phase:[" + this.f894q + "]");
        try {
            if (AbstractC14671l.m51726h() && (future = this.f895r) != null && future.get() != null) {
                AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter cancel desc url=" + ((InterfaceC21767m) this.f895r.get()).mo14394j());
            }
            m1029a();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter cancel =" + e11.getMessage());
        } catch (ExecutionException e12) {
            e12.printStackTrace();
            AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter cancel =" + e12.getMessage());
        }
        Future future2 = this.f895r;
        if (future2 != null) {
            future2.cancel(true);
        }
    }

    /* renamed from: d */
    public InterfaceC21766l m1032d() {
        return this.f879b;
    }

    /* renamed from: e */
    public void m1033e(Future future) {
        this.f895r = future;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public EventHandler getEventHandler() {
        return this.f880c;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public Map getHeaders() {
        return this.f885h;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public boolean getIsUCProxy() {
        return this.f888k;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public int getLoadtype() {
        return this.f891n;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public String getMethod() {
        return this.f882e;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public int getRequestType() {
        return this.f890m;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public Map getUCHeaders() {
        return this.f886i;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public Map getUploadDataMap() {
        return this.f884g;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public Map getUploadFileMap() {
        return this.f883f;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public long getUploadFileTotalLen() {
        return this.f887j;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public String getUrl() {
        return this.f881d;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public void handleSslErrorResponse(boolean z11) {
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public void setEventHandler(EventHandler eventHandler) {
        this.f880c = eventHandler;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IRequest
    public void waitUntilComplete(int i11) {
        if (this.f880c.isSynchronous()) {
            synchronized (this.f893p) {
                try {
                    try {
                        if (AbstractC14671l.m51726h()) {
                            AbstractC14671l.m51719a(this.f878a, "AliRequestAdapter waitUntilComplete timeout=" + i11 + ",url=" + this.f881d);
                        }
                        this.f893p.wait(i11);
                    } catch (InterruptedException unused) {
                    }
                } finally {
                }
            }
        }
    }
}
