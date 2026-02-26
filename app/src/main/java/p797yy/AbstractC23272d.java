package p797yy;

import com.google.android.datatransport.Priority;

/* renamed from: yy.d */
/* loaded from: classes.dex */
public abstract class AbstractC23272d {
    /* renamed from: f */
    public static AbstractC23272d m73652f(Object obj) {
        return new C23269a(null, obj, Priority.DEFAULT, null, null);
    }

    /* renamed from: g */
    public static AbstractC23272d m73653g(Object obj, AbstractC23274f abstractC23274f) {
        return new C23269a(null, obj, Priority.DEFAULT, abstractC23274f, null);
    }

    /* renamed from: h */
    public static AbstractC23272d m73654h(Object obj) {
        return new C23269a(null, obj, Priority.VERY_LOW, null, null);
    }

    /* renamed from: i */
    public static AbstractC23272d m73655i(Object obj) {
        return new C23269a(null, obj, Priority.HIGHEST, null, null);
    }

    /* renamed from: a */
    public abstract Integer mo73644a();

    /* renamed from: b */
    public abstract AbstractC23273e mo73645b();

    /* renamed from: c */
    public abstract Object mo73646c();

    /* renamed from: d */
    public abstract Priority mo73647d();

    /* renamed from: e */
    public abstract AbstractC23274f mo73648e();
}
