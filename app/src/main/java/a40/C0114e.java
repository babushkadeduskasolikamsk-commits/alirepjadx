package a40;

import java.util.Stack;

/* renamed from: a40.e */
/* loaded from: classes.dex */
public class C0114e {

    /* renamed from: a */
    public final String f215a;

    /* renamed from: b */
    public final String f216b;

    /* renamed from: c */
    public final StackTraceElement[] f217c;

    /* renamed from: d */
    public final C0114e f218d;

    public C0114e(String str, String str2, StackTraceElement[] stackTraceElementArr, C0114e c0114e) {
        this.f215a = str;
        this.f216b = str2;
        this.f217c = stackTraceElementArr;
        this.f218d = c0114e;
    }

    /* renamed from: a */
    public static C0114e m386a(Throwable th2, InterfaceC0113d interfaceC0113d) {
        Stack stack = new Stack();
        while (th2 != null) {
            stack.push(th2);
            th2 = th2.getCause();
        }
        C0114e c0114e = null;
        while (!stack.isEmpty()) {
            Throwable th3 = (Throwable) stack.pop();
            c0114e = new C0114e(th3.getLocalizedMessage(), th3.getClass().getName(), interfaceC0113d.mo383a(th3.getStackTrace()), c0114e);
        }
        return c0114e;
    }
}
