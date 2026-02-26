package zb0;

import ac0.AbstractC0178a;
import ac0.AbstractC0179b;
import anetwork.channel.aidl.InterfaceC3068d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.AbstractC19230d;
import p616t5.InterfaceC21758d;
import p616t5.InterfaceC21759e;
import p616t5.InterfaceC21761g;
import p616t5.InterfaceC21762h;
import xb0.InterfaceC22958b;
import xb0.InterfaceC22960d;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;
import yb0.AbstractC23178d;
import yb0.C23177c;

/* renamed from: zb0.c */
/* loaded from: classes6.dex */
public class C23385c implements InterfaceC21761g, InterfaceC21759e, InterfaceC21758d {

    /* renamed from: a */
    public int f69666a;

    /* renamed from: g */
    public Map f69667g;

    /* renamed from: h */
    public final String f69668h;

    /* renamed from: i */
    public volatile boolean f69669i = false;

    /* renamed from: j */
    public InterfaceC21762h f69670j = null;

    /* renamed from: k */
    public boolean f69671k = false;

    /* renamed from: l */
    public ByteArrayOutputStream f69672l = null;

    /* renamed from: m */
    public int f69673m = 0;

    /* renamed from: n */
    public InterfaceC22958b f69674n;

    /* renamed from: o */
    public InterfaceC22960d f69675o;

    /* renamed from: zb0.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC3068d f69676a;

        /* renamed from: b */
        public final /* synthetic */ Object f69677b;

        public a(InterfaceC3068d interfaceC3068d, Object obj) {
            this.f69676a = interfaceC3068d;
            this.f69677b = obj;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            InterfaceC3068d interfaceC3068d;
            try {
                try {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m61545c("mtopsdk.NetworkListenerAdapter", C23385c.this.f69668h, "[onInputStreamGet]start to read input stream");
                    }
                    C23385c.this.f69672l = new ByteArrayOutputStream(this.f69676a.length() > 0 ? this.f69676a.length() : C23385c.this.f69673m);
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i11 = this.f69676a.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                            TBSdkLog.m61545c("mtopsdk.NetworkListenerAdapter", C23385c.this.f69668h, "[onInputStreamGet]data chunk content: " + new String(bArr, 0, i11));
                        }
                        C23385c.this.f69672l.write(bArr, 0, i11);
                    }
                    interfaceC3068d = this.f69676a;
                } catch (Exception e11) {
                    TBSdkLog.m61548f("mtopsdk.NetworkListenerAdapter", C23385c.this.f69668h, "[onInputStreamGet]Read data from inputstream failed.", e11);
                    C23385c.this.f69672l = null;
                    interfaceC3068d = this.f69676a;
                    if (interfaceC3068d != null) {
                    }
                }
                if (interfaceC3068d != null) {
                    try {
                        interfaceC3068d.close();
                    } catch (Exception unused) {
                    }
                }
                AbstractC0179b.m600a(C23385c.this.f69672l);
                synchronized (C23385c.this) {
                    try {
                        C23385c c23385c = C23385c.this;
                        InterfaceC21762h interfaceC21762h = c23385c.f69670j;
                        if (interfaceC21762h != null) {
                            c23385c.m74014a(interfaceC21762h, this.f69677b);
                        } else {
                            c23385c.f69671k = true;
                        }
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                InterfaceC3068d interfaceC3068d2 = this.f69676a;
                if (interfaceC3068d2 != null) {
                    try {
                        interfaceC3068d2.close();
                    } catch (Exception unused2) {
                    }
                }
                AbstractC0179b.m600a(C23385c.this.f69672l);
                throw th2;
            }
        }
    }

    /* renamed from: zb0.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21762h f69679a;

        /* renamed from: b */
        public final /* synthetic */ Object f69680b;

        public b(InterfaceC21762h interfaceC21762h, Object obj) {
            this.f69679a = interfaceC21762h;
            this.f69680b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C23385c.this.m74015b(this.f69679a, this.f69680b);
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61545c("mtopsdk.NetworkListenerAdapter", C23385c.this.f69668h, "[callFinish] execute onFinishTask time[ms] " + (System.currentTimeMillis() - jCurrentTimeMillis));
                }
            } catch (Exception e11) {
                TBSdkLog.m61548f("mtopsdk.NetworkListenerAdapter", C23385c.this.f69668h, "[callFinish]execute onFinishTask error.", e11);
            }
        }
    }

    /* renamed from: zb0.c$c */
    public class c extends AbstractC23178d {

        /* renamed from: b */
        public final /* synthetic */ byte[] f69682b;

        public c(byte[] bArr) {
            this.f69682b = bArr;
        }

        @Override // yb0.AbstractC23178d
        /* renamed from: a */
        public byte[] mo72782a() {
            return this.f69682b;
        }
    }

    public C23385c(InterfaceC22958b interfaceC22958b, InterfaceC22960d interfaceC22960d, String str) {
        this.f69674n = interfaceC22958b;
        this.f69675o = interfaceC22960d;
        this.f69668h = str;
    }

    /* renamed from: a */
    public void m74014a(InterfaceC21762h interfaceC21762h, Object obj) {
        String str = this.f69668h;
        AbstractC19230d.m61687f(str != null ? str.hashCode() : hashCode(), new b(interfaceC21762h, obj));
    }

    /* renamed from: b */
    public void m74015b(InterfaceC21762h interfaceC21762h, Object obj) {
        if (this.f69675o == null) {
            TBSdkLog.m61547e("mtopsdk.NetworkListenerAdapter", this.f69668h, "[onFinishTask]networkCallback is null");
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = this.f69672l;
        this.f69675o.mo64518a(this.f69674n, new C23177c.b().m73484f(this.f69674n.mo72779b()).m73481c(interfaceC21762h.mo14374a()).m73483e(interfaceC21762h.mo14377j()).m73482d(this.f69667g).m73479a(new c(byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null)).m73485g(AbstractC0178a.m597a(interfaceC21762h.mo14376i())).m73480b());
    }

    @Override // p616t5.InterfaceC21758d
    public void onFinished(InterfaceC21762h interfaceC21762h, Object obj) {
        synchronized (this) {
            try {
                this.f69670j = interfaceC21762h;
                if (this.f69671k || !this.f69669i) {
                    m74014a(interfaceC21762h, obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p616t5.InterfaceC21761g
    public boolean onResponseCode(int i11, Map map, Object obj) {
        this.f69666a = i11;
        this.f69667g = map;
        try {
            String strM73452b = AbstractC23169a.m73452b(map, "content-length");
            if (AbstractC23171c.m73456c(strM73452b)) {
                strM73452b = AbstractC23169a.m73452b(this.f69667g, "x-bin-length");
            }
            if (!AbstractC23171c.m73458e(strM73452b)) {
                return false;
            }
            this.f69673m = Integer.parseInt(strM73452b);
            return false;
        } catch (Exception unused) {
            TBSdkLog.m61547e("mtopsdk.NetworkListenerAdapter", this.f69668h, "[onResponseCode]parse Response HeaderField ContentLength error ");
            return false;
        }
    }

    @Override // p616t5.InterfaceC21759e
    /* renamed from: u */
    public void mo69599u(InterfaceC3068d interfaceC3068d, Object obj) {
        this.f69669i = true;
        AbstractC19230d.m61688g(new a(interfaceC3068d, obj));
    }
}
