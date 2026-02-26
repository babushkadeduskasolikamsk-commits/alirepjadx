package android.taobao.windvane.extra.p020uc;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.config.C0301a;
import android.text.TextUtils;
import com.p125uc.webview.export.internal.interfaces.EventHandler;
import com.p125uc.webview.export.internal.interfaces.INetwork;
import com.p125uc.webview.export.internal.interfaces.IRequest;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.ParseException;
import p034b6.C3302a;
import p235g0.AbstractC14671l;
import p502q.C20327n;
import p616t5.InterfaceC21756b;
import p616t5.InterfaceC21757c;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21760f;
import p616t5.InterfaceC21761g;
import p616t5.InterfaceC21762h;
import p616t5.InterfaceC21763i;
import p616t5.InterfaceC21766l;
import p616t5.InterfaceC21767m;
import p805z5.C23334a;

/* renamed from: android.taobao.windvane.extra.uc.a */
/* loaded from: classes3.dex */
public class C0340a implements INetwork {

    /* renamed from: a */
    public String f846a;

    /* renamed from: b */
    public Context f847b;

    /* renamed from: c */
    public InterfaceC21757c f848c;

    /* renamed from: d */
    public int f849d;

    /* renamed from: e */
    public int f850e;

    /* renamed from: f */
    public int f851f;

    /* renamed from: g */
    public boolean f852g;

    /* renamed from: h */
    public String f853h;

    /* renamed from: i */
    public boolean f854i;

    /* renamed from: j */
    public boolean f855j;

    /* renamed from: k */
    public HashSet f856k;

    /* renamed from: android.taobao.windvane.extra.uc.a$a */
    public class a implements InterfaceC21756b {

        /* renamed from: f */
        public byte[] f862f;

        /* renamed from: g */
        public List f863g;

        /* renamed from: i */
        public final /* synthetic */ int f865i;

        /* renamed from: j */
        public final /* synthetic */ Map f866j;

        /* renamed from: k */
        public final /* synthetic */ Map f867k;

        /* renamed from: a */
        public boolean f857a = false;

        /* renamed from: b */
        public int f858b = 0;

        /* renamed from: c */
        public int f859c = 0;

        /* renamed from: d */
        public String f860d = null;

        /* renamed from: e */
        public byte[] f861e = null;

        /* renamed from: h */
        public boolean f864h = false;

        public a(int i11, Map map, Map map2) {
            this.f865i = i11;
            this.f866j = map;
            this.f867k = map2;
            this.f862f = new byte[C0340a.this.f851f];
            this.f863g = new ArrayList(i11);
        }

        /* renamed from: a */
        public void m1024a() {
            try {
                this.f859c = 0;
                while (true) {
                    int i11 = this.f859c;
                    if (i11 >= this.f865i) {
                        return;
                    }
                    this.f860d = (String) this.f866j.get(String.valueOf(i11));
                    this.f861e = (byte[]) this.f867k.get(String.valueOf(this.f859c));
                    if (AbstractC14671l.m51726h() && this.f861e != null) {
                        String str = C0340a.this.f846a;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("len =");
                        sb2.append(this.f861e.length);
                        sb2.append(",datavalue=");
                        byte[] bArr = this.f861e;
                        sb2.append(new String(bArr, 0, bArr.length));
                        AbstractC14671l.m51719a(str, sb2.toString());
                    }
                    String str2 = this.f860d;
                    if (str2 == null) {
                        this.f863g.add(this.f859c, new ByteArrayInputStream(this.f861e));
                    } else if (str2.toLowerCase().startsWith("content://")) {
                        this.f863g.add(this.f859c, C0340a.this.f847b.getContentResolver().openInputStream(Uri.parse(this.f860d)));
                    } else {
                        this.f863g.add(this.f859c, new FileInputStream(this.f860d));
                    }
                    this.f859c++;
                }
            } catch (Exception unused) {
            }
        }

        @Override // p616t5.InterfaceC21756b
        /* renamed from: h */
        public boolean mo1025h() throws IOException {
            boolean z11 = this.f857a;
            if (!z11) {
                return z11;
            }
            this.f857a = false;
            this.f864h = false;
            try {
                Iterator it = this.f863g.iterator();
                while (it.hasNext()) {
                    ((InputStream) it.next()).close();
                }
                this.f863g.clear();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            return true;
        }

        @Override // p616t5.InterfaceC21756b
        public int read(byte[] bArr) throws IOException {
            if (!this.f864h) {
                m1024a();
                List list = this.f863g;
                if (list == null || list.size() == 0) {
                    this.f857a = true;
                    return 0;
                }
                this.f864h = true;
            }
            Iterator it = this.f863g.iterator();
            while (it.hasNext()) {
                try {
                    int i11 = ((InputStream) it.next()).read(this.f862f, 0, C0340a.this.f851f > bArr.length ? bArr.length : C0340a.this.f851f);
                    if (i11 != -1) {
                        System.arraycopy(this.f862f, 0, bArr, 0, i11);
                        this.f858b += i11;
                        AbstractC14671l.m51727i(C0340a.this.f846a, "read len=" + i11);
                        return i11;
                    }
                } catch (Exception e11) {
                    AbstractC14671l.m51727i(C0340a.this.f846a, "read exception" + e11.getMessage());
                    this.f857a = true;
                    return 0;
                }
            }
            AbstractC14671l.m51727i(C0340a.this.f846a, "read finish");
            this.f857a = true;
            return 0;
        }
    }

    /* renamed from: android.taobao.windvane.extra.uc.a$b */
    public class b implements InterfaceC21758d, InterfaceC21761g, InterfaceC21760f {

        /* renamed from: a */
        public EventHandler f869a;

        /* renamed from: g */
        public String f870g;

        /* renamed from: h */
        public IRequest f871h;

        /* renamed from: i */
        public int f872i = 0;

        /* renamed from: j */
        public int f873j = 0;

        public b() {
        }

        /* renamed from: a */
        public void m1026a(EventHandler eventHandler) {
            this.f869a = eventHandler;
        }

        /* renamed from: b */
        public void m1027b(IRequest iRequest) {
            this.f871h = iRequest;
        }

        /* renamed from: c */
        public void m1028c(String str) {
            this.f870g = str;
        }

        @Override // p616t5.InterfaceC21760f
        public void onDataReceived(InterfaceC21763i interfaceC21763i, Object obj) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(C0340a.this.f846a, "[onDataReceived] event:" + interfaceC21763i + "event.getSize():" + interfaceC21763i.getSize() + ", data:" + interfaceC21763i.mo14381a().length + " bytes");
            }
            this.f869a.data(interfaceC21763i.mo14381a(), interfaceC21763i.getSize());
            this.f872i += interfaceC21763i.getSize();
            if (this.f873j == 0) {
                this.f873j = interfaceC21763i.mo14382b();
            }
        }

        @Override // p616t5.InterfaceC21758d
        public void onFinished(InterfaceC21762h interfaceC21762h, Object obj) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a(C0340a.this.f846a, "[onFinished] event:" + interfaceC21762h);
                AbstractC14671l.m51722d(C0340a.this.f846a, "onFinished code = " + interfaceC21762h.mo14374a() + ", url = " + this.f870g + ", rev_size = " + this.f872i + ", total_size = " + this.f873j);
            }
            if (C20327n.getPerformanceMonitor() != null) {
                try {
                    String str = interfaceC21762h.mo14376i().connectionType;
                    long j11 = interfaceC21762h.mo14376i().tcpConnTime;
                    C20327n.getPerformanceMonitor().didResourceFinishLoadAtTime(this.f870g, System.currentTimeMillis(), str, 0L);
                } catch (Throwable th2) {
                    C20327n.getPerformanceMonitor().didResourceFinishLoadAtTime(this.f870g, System.currentTimeMillis(), "unknown", 0L);
                    AbstractC14671l.m51722d(C0340a.this.f846a, "didResourceFinishLoadAtTime failed : " + th2.getMessage());
                }
            }
            C0342c c0342c = (C0342c) this.f871h;
            int iMo14374a = interfaceC21762h.mo14374a();
            C0346g.m1045h().m1053i(iMo14374a, this.f870g);
            if (iMo14374a >= 0) {
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(C0340a.this.f846a, "endData");
                }
                c0342c.f894q = "enddata";
                this.f869a.endData();
                c0342c.m1029a();
                return;
            }
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51722d(C0340a.this.f846a, "error code=" + iMo14374a + ",desc=" + interfaceC21762h.mo14377j() + ",url=" + this.f870g);
            }
            this.f869a.error(iMo14374a, interfaceC21762h.mo14377j());
            c0342c.m1029a();
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0091 A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:3:0x0003, B:5:0x0015, B:7:0x0023, B:13:0x0035, B:15:0x003d, B:17:0x0045, B:29:0x0061, B:31:0x006b, B:33:0x0075, B:35:0x0081, B:37:0x008b, B:39:0x0091, B:41:0x0099, B:44:0x00a2, B:46:0x00aa, B:47:0x00be, B:48:0x00d2), top: B:67:0x0003 }] */
        @Override // p616t5.InterfaceC21761g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onResponseCode(int r8, java.util.Map r9, java.lang.Object r10) {
            /*
                Method dump skipped, instructions count: 342
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.extra.p020uc.C0340a.b.onResponseCode(int, java.util.Map, java.lang.Object):boolean");
        }
    }

    public C0340a(Context context, String str) {
        this(context, 2, str);
    }

    /* renamed from: c */
    public int m1021c(Throwable th2) {
        if (th2 instanceof ParseException) {
            return -43;
        }
        if (th2 instanceof SocketTimeoutException) {
            return -46;
        }
        if (th2 instanceof SocketException) {
            return -47;
        }
        if (th2 instanceof IOException) {
            return -44;
        }
        if (th2 instanceof IllegalStateException) {
            return -45;
        }
        return th2 instanceof UnknownHostException ? -2 : -99;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public void cancelPrefetchLoad() {
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public void clearUserSslPrefTable() {
    }

    /* renamed from: d */
    public final boolean m1022d(C0342c c0342c) {
        InterfaceC21766l interfaceC21766lM1032d = c0342c.m1032d();
        EventHandler eventHandler = c0342c.getEventHandler();
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a(this.f846a, "requestURL eventId=" + c0342c.getEventHandler().hashCode() + ", url=" + c0342c.getUrl() + ",isSync=" + eventHandler.isSynchronous());
        }
        int i11 = this.f850e;
        if (i11 == 0) {
            InterfaceC21767m interfaceC21767mMo69598b = this.f848c.mo69598b(interfaceC21766lM1032d, null);
            Throwable thMo14396u = interfaceC21767mMo69598b.mo14396u();
            if (thMo14396u != null) {
                eventHandler.error(m1021c(thMo14396u), thMo14396u.toString());
            } else {
                int statusCode = interfaceC21767mMo69598b.getStatusCode();
                String str = interfaceC21767mMo69598b.mo14393i().connectionType;
                if (TextUtils.isEmpty(str) || !str.startsWith("http2")) {
                    eventHandler.status(0, 0, statusCode, "");
                } else {
                    eventHandler.status(2, 0, statusCode, "");
                }
                if (AbstractC14671l.m51726h()) {
                    AbstractC14671l.m51719a(this.f846a, "status code=" + statusCode);
                }
                eventHandler.headers((Map<String, List<String>>) interfaceC21767mMo69598b.mo14395k());
                byte[] bArrMo14387a = interfaceC21767mMo69598b.mo14387a();
                if (bArrMo14387a != null) {
                    eventHandler.data(bArrMo14387a, bArrMo14387a.length);
                }
                c0342c.f894q = "enddata";
                eventHandler.endData();
            }
        } else if (i11 == 1) {
            b bVar = new b();
            bVar.m1026a(eventHandler);
            bVar.m1028c(c0342c.getUrl());
            bVar.m1027b(c0342c);
            c0342c.m1033e(this.f848c.mo69597a(interfaceC21766lM1032d, null, null, bVar));
        }
        return true;
    }

    /* renamed from: e */
    public final void m1023e(InterfaceC21766l interfaceC21766l, C0342c c0342c) {
        if (c0342c.getUploadFileTotalLen() != 0) {
            Map uploadFileMap = c0342c.getUploadFileMap();
            Map uploadDataMap = c0342c.getUploadDataMap();
            interfaceC21766l.mo422b(new a(uploadFileMap.size() + uploadDataMap.size(), uploadFileMap, uploadDataMap));
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z11, Map map, Map map2, Map map3, Map map4, long j11, int i11, int i12) {
        C0342c c0342c = new C0342c(eventHandler, AbstractC0343d.m1036c(str), str2, z11, map, map2, map3, map4, j11, i11, i12, this.f852g, this.f853h);
        if (this.f854i) {
            c0342c.f894q = "reload";
        }
        m1023e(c0342c.m1032d(), c0342c);
        eventHandler.setRequest(c0342c);
        eventHandler.setResourceType(i11);
        return c0342c;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public int getNetworkType() {
        return 1;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public String getVersion() {
        return "1.0";
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z11, Map map, Map map2, Map map3, Map map4, long j11, int i11, int i12) {
        AbstractC14671l.m51719a(this.f846a, "requestURL:" + str + " isUCProxyReq:" + z11 + " requestType:" + i11);
        C0342c c0342c = new C0342c(eventHandler, AbstractC0343d.m1036c(str), str2, z11, map, map2, map3, map4, j11, i11, i12, this.f852g, this.f853h);
        if (this.f854i) {
            c0342c.f894q = "reload";
        }
        m1023e(c0342c.m1032d(), c0342c);
        eventHandler.setRequest(c0342c);
        return m1022d(c0342c);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.INetwork
    public boolean sendRequest(IRequest iRequest) {
        return m1022d((C0342c) iRequest);
    }

    public C0340a(Context context, int i11, String str) {
        this.f846a = "AliNetwork";
        this.f849d = -1;
        this.f850e = 1;
        this.f851f = 1024;
        this.f852g = true;
        this.f853h = "";
        this.f854i = false;
        this.f855j = false;
        this.f856k = new HashSet();
        this.f847b = context;
        this.f849d = i11;
        this.f853h = str;
        if (C0301a.f761b.f42381n > Math.random()) {
            this.f852g = true;
        } else {
            this.f852g = false;
        }
        int i12 = this.f849d;
        if (i12 == 0) {
            this.f848c = new C3302a(context);
        } else if (i12 == 1 || i12 == 2) {
            this.f848c = new C23334a(context);
        }
    }
}
