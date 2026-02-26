package p605s9;

import android.text.TextUtils;
import java.util.HashMap;
import p548r9.C20695d;

/* renamed from: s9.b */
/* loaded from: classes.dex */
public class C21480b {

    /* renamed from: b */
    public static final C21480b f63680b = new C21480b();

    /* renamed from: a */
    public final HashMap f63681a = new HashMap();

    /* renamed from: a */
    public static C21480b m68931a() {
        return f63680b;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062 A[Catch: all -> 0x0069, IllegalAccessException -> 0x006b, InstantiationException -> 0x006d, TryCatch #4 {all -> 0x0069, blocks: (B:32:0x005a, B:34:0x0062, B:41:0x006f), top: B:51:0x005a, outer: #1 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m68932b(java.lang.Class r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            return r0
        L4:
            monitor-enter(r7)
            java.lang.String r1 = r7.getName()     // Catch: java.lang.Throwable -> L13
            java.util.HashMap r2 = r6.f63681a     // Catch: java.lang.Throwable -> L13
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L16
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L13
            return r2
        L13:
            r0 = move-exception
            goto L82
        L16:
            r9.d r2 = p548r9.C20695d.m66198f()     // Catch: java.lang.Throwable -> L13
            android.app.Application r3 = r2.m66202c()     // Catch: java.lang.Throwable -> L13
            r9.c r4 = r2.m66203d(r1)     // Catch: java.lang.Throwable -> L13
            if (r4 == 0) goto L38
            r9.c r0 = r2.m66203d(r1)     // Catch: java.lang.Throwable -> L13
            boolean r2 = p252h.AbstractC14982b.m52392a(r0)     // Catch: java.lang.Throwable -> L13
            if (r2 == 0) goto L31
            r0.doInit(r3, r6)     // Catch: java.lang.Throwable -> L13
        L31:
            java.util.HashMap r2 = r6.f63681a     // Catch: java.lang.Throwable -> L13
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L13
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L13
            return r0
        L38:
            p605s9.AbstractC21482d.m68939c(r3)     // Catch: java.lang.Throwable -> L13
            java.lang.String r4 = r7.getName()     // Catch: java.lang.Throwable -> L13 java.lang.ClassNotFoundException -> L50
            java.lang.String r5 = p605s9.AbstractC21482d.m68937a(r4)     // Catch: java.lang.Throwable -> L13 java.lang.ClassNotFoundException -> L50
            if (r5 != 0) goto L47
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L13
            return r0
        L47:
            java.lang.String r4 = p605s9.AbstractC21482d.m68937a(r4)     // Catch: java.lang.Throwable -> L13 java.lang.ClassNotFoundException -> L50
            java.lang.Class r2 = java.lang.Class.forName(r4)     // Catch: java.lang.Throwable -> L13 java.lang.ClassNotFoundException -> L50
            goto L5a
        L50:
            r2.m66205g()     // Catch: java.lang.Throwable -> L55
        L53:
            r2 = r0
            goto L5a
        L55:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L13
            goto L53
        L5a:
            java.lang.Object r0 = r2.newInstance()     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            boolean r2 = r0 instanceof p548r9.AbstractC20694c     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            if (r2 == 0) goto L6f
            r2 = r0
            r9.c r2 = (p548r9.AbstractC20694c) r2     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            r2.doInit(r3, r6)     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            goto L6f
        L69:
            r1 = move-exception
            goto L75
        L6b:
            r1 = move-exception
            goto L79
        L6d:
            r1 = move-exception
            goto L7d
        L6f:
            java.util.HashMap r2 = r6.f63681a     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L69 java.lang.IllegalAccessException -> L6b java.lang.InstantiationException -> L6d
            goto L80
        L75:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L13
            goto L80
        L79:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L13
            goto L80
        L7d:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L13
        L80:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L13
            return r0
        L82:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L13
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p605s9.C21480b.m68932b(java.lang.Class):java.lang.Object");
    }

    /* renamed from: c */
    public Object m68933c(String str) throws ClassNotFoundException {
        Class<?> cls;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            cls = Class.forName(str.replace("$classPath:", ""));
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
            try {
                C20695d.m66198f().m66205g();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            cls = null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException e12) {
            e12.printStackTrace();
            return null;
        } catch (InstantiationException e13) {
            e13.printStackTrace();
            return null;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public boolean m68934d(String str) {
        this.f63681a.remove(str);
        return true;
    }
}
