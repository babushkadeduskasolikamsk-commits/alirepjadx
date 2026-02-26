package dk;

import android.content.Context;

/* renamed from: dk.a */
/* loaded from: classes.dex */
public class C14059a {

    /* renamed from: b */
    public static C14059a f41594b;

    /* renamed from: a */
    public C14060b f41595a;

    public C14059a() {
        this.f41595a = new C14060b();
    }

    /* renamed from: b */
    public static C14059a m49704b() {
        if (f41594b == null) {
            synchronized (C14059a.class) {
                try {
                    if (f41594b == null) {
                        f41594b = new C14059a();
                    }
                } finally {
                }
            }
        }
        return f41594b;
    }

    /* renamed from: c */
    public static C14059a m49705c(Context context) {
        if (f41594b == null) {
            synchronized (C14059a.class) {
                try {
                    if (f41594b == null) {
                        f41594b = new C14059a(context);
                    }
                } finally {
                }
            }
        }
        return f41594b;
    }

    /* renamed from: a */
    public boolean m49706a(String str, boolean z11) {
        return this.f41595a.m49719a(str, z11);
    }

    /* renamed from: d */
    public int m49707d(String str, int i11) {
        return this.f41595a.m49721c(str, i11);
    }

    /* renamed from: e */
    public boolean m49708e() {
        return this.f41595a.m49719a("IS_ENABLE_WHITE_LIST", true);
    }

    /* renamed from: f */
    public long m49709f(String str, long j11) {
        return this.f41595a.m49723e(str, j11);
    }

    /* renamed from: g */
    public String m49710g(String str, String str2) {
        return this.f41595a.m49724f(str, str2);
    }

    /* renamed from: h */
    public Boolean m49711h() {
        String strM49724f = this.f41595a.m49724f("search_result_list_style", "");
        if (strM49724f.isEmpty()) {
            return null;
        }
        return Boolean.valueOf(Boolean.parseBoolean(strM49724f));
    }

    /* renamed from: i */
    public void m49712i(String str, boolean z11) {
        this.f41595a.m49726h(str, z11);
    }

    /* renamed from: j */
    public void m49713j(String str, long j11) {
        this.f41595a.m49728j(str, j11);
    }

    /* renamed from: k */
    public void m49714k(String str, String str2) {
        this.f41595a.m49729k(str, str2);
    }

    /* renamed from: l */
    public void m49715l(String str) {
        this.f41595a.m49730l(str);
    }

    /* renamed from: m */
    public void m49716m(boolean z11) {
        this.f41595a.m49726h("requestPermissionDialog", z11);
    }

    /* renamed from: n */
    public boolean m49717n() {
        return this.f41595a.m49719a("requestPermissionDialog", false);
    }

    /* renamed from: o */
    public void m49718o(Context context) {
        C14060b c14060b = this.f41595a;
        if (c14060b == null || context == null) {
            return;
        }
        c14060b.m49731m(context);
    }

    public C14059a(Context context) {
        this.f41595a = new C14060b(context);
    }
}
