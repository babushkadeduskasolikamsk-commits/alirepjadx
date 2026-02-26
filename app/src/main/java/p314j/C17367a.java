package p314j;

import com.p125uc.webview.export.WebView;

/* renamed from: j.a */
/* loaded from: classes3.dex */
public class C17367a {

    /* renamed from: c */
    public static C17367a f50312c;

    /* renamed from: a */
    public boolean f50313a = false;

    /* renamed from: b */
    public boolean f50314b = false;

    /* renamed from: j.a$a */
    public interface a {
    }

    /* renamed from: b */
    public static C17367a m56545b() {
        if (f50312c == null) {
            synchronized (C17367a.class) {
                try {
                    if (f50312c == null) {
                        f50312c = new C17367a();
                    }
                } finally {
                }
            }
        }
        return f50312c;
    }

    /* renamed from: a */
    public a m56546a() {
        return null;
    }

    /* renamed from: c */
    public boolean m56547c() {
        return this.f50314b && WebView.getCoreType() == 3;
    }

    /* renamed from: d */
    public void m56548d(boolean z11) {
        this.f50314b = z11;
    }
}
