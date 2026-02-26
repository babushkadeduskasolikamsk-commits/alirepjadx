package p184eb;

import android.os.Handler;
import android.os.Looper;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import kotlin.Pair;
import p015ab.C0170f;
import p214fb.InterfaceC14462a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: eb.b */
/* loaded from: classes4.dex */
public class C14210b {

    /* renamed from: a */
    public static final Handler f42002a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public static volatile C14210b f42003b;

    /* renamed from: eb.b$a */
    public class a implements InterfaceC14462a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC14462a f42004a;

        public a(InterfaceC14462a interfaceC14462a) {
            this.f42004a = interfaceC14462a;
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
            InterfaceC14462a interfaceC14462a = this.f42004a;
            if (interfaceC14462a != null) {
                interfaceC14462a.mo20202a(i11, str, num, str2, str3);
            }
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            C0170f.m557g().m577t(authInfo);
            InterfaceC14462a interfaceC14462a = this.f42004a;
            if (interfaceC14462a != null) {
                interfaceC14462a.mo20203b(authInfo);
            }
        }
    }

    /* renamed from: eb.b$b */
    public class b implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ String f42006a;

        /* renamed from: b */
        public final /* synthetic */ String f42007b;

        /* renamed from: c */
        public final /* synthetic */ int f42008c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC14462a f42009d;

        /* renamed from: eb.b$b$a */
        public class a implements InterfaceC14462a {

            /* renamed from: eb.b$b$a$a, reason: collision with other inner class name */
            public class RunnableC23709a implements Runnable {

                /* renamed from: a */
                public final /* synthetic */ AuthInfo f42012a;

                public RunnableC23709a(AuthInfo authInfo) {
                    this.f42012a = authInfo;
                }

                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC14462a interfaceC14462a = b.this.f42009d;
                    if (interfaceC14462a != null) {
                        interfaceC14462a.mo20203b(this.f42012a);
                    }
                }
            }

            /* renamed from: eb.b$b$a$b, reason: collision with other inner class name */
            public class RunnableC23710b implements Runnable {

                /* renamed from: a */
                public final /* synthetic */ int f42014a;

                /* renamed from: b */
                public final /* synthetic */ String f42015b;

                /* renamed from: c */
                public final /* synthetic */ Integer f42016c;

                /* renamed from: d */
                public final /* synthetic */ String f42017d;

                public RunnableC23710b(int i11, String str, Integer num, String str2) {
                    this.f42014a = i11;
                    this.f42015b = str;
                    this.f42016c = num;
                    this.f42017d = str2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC14462a interfaceC14462a = b.this.f42009d;
                    if (interfaceC14462a != null) {
                        interfaceC14462a.mo20202a(this.f42014a, this.f42015b, this.f42016c, this.f42017d, "");
                    }
                }
            }

            public a() {
            }

            @Override // p214fb.InterfaceC14462a
            /* renamed from: a */
            public void mo20202a(int i11, String str, Integer num, String str2, String str3) {
                C14210b.f42002a.post(new RunnableC23710b(i11, str, num, str2));
            }

            @Override // p214fb.InterfaceC14462a
            /* renamed from: b */
            public void mo20203b(AuthInfo authInfo) {
                C0170f.m557g().m577t(authInfo);
                C14210b.f42002a.post(new RunnableC23709a(authInfo));
            }
        }

        public b(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
            this.f42006a = str;
            this.f42007b = str2;
            this.f42008c = i11;
            this.f42009d = interfaceC14462a;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            C14209a.m50261f().m50265j(this.f42006a, this.f42007b, this.f42008c, new a());
            return null;
        }
    }

    /* renamed from: b */
    public static C14210b m50267b() {
        if (f42003b == null) {
            synchronized (C14210b.class) {
                try {
                    if (f42003b == null) {
                        f42003b = new C14210b();
                    }
                } finally {
                }
            }
        }
        return f42003b;
    }

    /* renamed from: c */
    public void m50268c(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
        AbstractC20523e.m65574b().m65568c(new b(str, str2, i11, interfaceC14462a));
    }

    /* renamed from: d */
    public Pair m50269d(String str, String str2, int i11, InterfaceC14462a interfaceC14462a) {
        return C14209a.m50261f().m50265j(str, str2, i11, new a(interfaceC14462a));
    }
}
