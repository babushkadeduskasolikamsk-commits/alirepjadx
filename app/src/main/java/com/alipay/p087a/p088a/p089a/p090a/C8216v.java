package com.alipay.p087a.p088a.p089a.p090a;

import android.os.Looper;
import com.alipay.p110c.p111a.p112a.p113a.InterfaceC8292a;
import com.alipay.p110c.p111a.p112a.p113a.InterfaceC8293b;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicInteger;
import p828zu.C23445d;
import p828zu.C23446e;

/* renamed from: com.alipay.a.a.a.a.v */
/* loaded from: classes.dex */
public final class C8216v {

    /* renamed from: d */
    public static final ThreadLocal f25312d = new ThreadLocal();

    /* renamed from: e */
    public static final ThreadLocal f25313e = new ThreadLocal();

    /* renamed from: a */
    public byte f25314a = 0;

    /* renamed from: b */
    public AtomicInteger f25315b = new AtomicInteger();

    /* renamed from: c */
    public C8214t f25316c;

    public C8216v(C8214t c8214t) {
        this.f25316c = c8214t;
    }

    /* renamed from: a */
    public final Object m30935a(Method method, Object[] objArr) {
        if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("can't in main thread call rpc .");
        }
        InterfaceC8292a interfaceC8292a = (InterfaceC8292a) method.getAnnotation(InterfaceC8292a.class);
        boolean z11 = method.getAnnotation(InterfaceC8293b.class) != null;
        Type genericReturnType = method.getGenericReturnType();
        method.getAnnotations();
        ThreadLocal threadLocal = f25312d;
        threadLocal.set(null);
        ThreadLocal threadLocal2 = f25313e;
        threadLocal2.set(null);
        if (interfaceC8292a == null) {
            throw new IllegalStateException("OperationType must be set.");
        }
        String strM31176a = interfaceC8292a.m31176a();
        int iIncrementAndGet = this.f25315b.incrementAndGet();
        try {
            if (this.f25314a == 0) {
                C23446e c23446e = new C23446e(iIncrementAndGet, strM31176a, objArr);
                if (threadLocal2.get() != null) {
                    c23446e.mo74194a(threadLocal2.get());
                }
                byte[] bArr = (byte[]) new C8199e(this.f25316c.f25307a, method, iIncrementAndGet, strM31176a, c23446e.mo74195a(), z11).mo30902a();
                threadLocal2.set(null);
                Object objMo74193a = new C23445d(genericReturnType, bArr).mo74193a();
                if (genericReturnType != Void.TYPE) {
                    threadLocal.set(objMo74193a);
                }
            }
            return threadLocal.get();
        } catch (C8213s e11) {
            e11.f25304a = strM31176a;
            throw e11;
        }
    }
}
