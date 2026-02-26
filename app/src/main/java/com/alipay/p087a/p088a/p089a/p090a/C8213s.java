package com.alipay.p087a.p088a.p089a.p090a;

/* renamed from: com.alipay.a.a.a.a.s */
/* loaded from: classes.dex */
public final class C8213s extends RuntimeException {

    /* renamed from: a */
    String f25304a;

    /* renamed from: b */
    private int f25305b;

    /* renamed from: c */
    private String f25306c;

    public C8213s(Integer num, String str) {
        super(m30934a(num, str));
        this.f25305b = num.intValue();
        this.f25306c = str;
    }

    /* renamed from: a */
    private static String m30934a(Integer num, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("RPCException: ");
        if (num != null) {
            sb2.append("[");
            sb2.append(num);
            sb2.append("]");
        }
        sb2.append(" : ");
        if (str != null) {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C8213s(Integer num, String str, Throwable th2) {
        super(m30934a(num, str), th2);
        this.f25305b = num.intValue();
        this.f25306c = str;
    }
}
