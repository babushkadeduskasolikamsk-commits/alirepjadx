package android.taobao.windvane.connect;

import p173e0.C14105c;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.connect.a */
/* loaded from: classes.dex */
public class C0303a {

    /* renamed from: a */
    public static C0303a f775a;

    /* renamed from: android.taobao.windvane.connect.a$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f776a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC0304b f777b;

        public a(String str, AbstractC0304b abstractC0304b) {
            this.f776a = str;
            this.f777b = abstractC0304b;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14671l.m51719a("WVThreadPool", "Task has been executed");
            try {
                new HttpConnector().m970d(new C0305c(this.f776a), this.f777b);
            } catch (Exception e11) {
                AbstractC14671l.m51719a("WVThreadPool", "Task exception:" + e11.getMessage());
            }
        }
    }

    /* renamed from: d */
    public static synchronized C0303a m971d() {
        try {
            if (f775a == null) {
                f775a = new C0303a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f775a;
    }

    /* renamed from: a */
    public void m972a(String str, AbstractC0304b abstractC0304b) {
        m973b(str, abstractC0304b, null);
    }

    /* renamed from: b */
    public void m973b(String str, AbstractC0304b abstractC0304b, String str2) {
        if (str == null) {
            return;
        }
        C14105c.m49823d().m49825b(new a(str, abstractC0304b), str2);
    }

    /* renamed from: c */
    public C0306d m974c(String str, AbstractC0304b abstractC0304b) {
        if (str == null) {
            return null;
        }
        try {
            return new HttpConnector().m970d(new C0305c(str), abstractC0304b);
        } catch (Exception unused) {
            return null;
        }
    }
}
