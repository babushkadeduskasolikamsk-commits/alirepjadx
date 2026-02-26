package com.alipay.p087a.p088a.p089a.p090a;

/* renamed from: com.alipay.a.a.a.a.g */
/* loaded from: classes4.dex */
public final class C8201g extends Exception {

    /* renamed from: a */
    int f25256a;

    /* renamed from: b */
    String f25257b;

    public C8201g(Integer num, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Http Transport error");
        if (num != null) {
            sb2.append("[");
            sb2.append(num);
            sb2.append("]");
        }
        sb2.append(" : ");
        if (str != null) {
            sb2.append(str);
        }
        super(sb2.toString());
        this.f25256a = num.intValue();
        this.f25257b = str;
    }
}
