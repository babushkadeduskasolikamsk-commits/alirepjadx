package p514qc;

import p551rc.AbstractC20739o;

/* renamed from: qc.a */
/* loaded from: classes4.dex */
public class C20443a {

    /* renamed from: a */
    public String f60149a;

    /* renamed from: b */
    public long f60150b;

    /* renamed from: c */
    public long f60151c;

    /* renamed from: d */
    public long f60152d;

    /* renamed from: e */
    public long f60153e;

    public C20443a(String str) {
        this.f60149a = str;
        String[] strArrSplit = str.split("_");
        if (strArrSplit == null || strArrSplit.length < 6) {
            return;
        }
        this.f60150b = AbstractC20739o.m66424l(strArrSplit[1]);
        this.f60151c = AbstractC20739o.m66424l(strArrSplit[2]);
        this.f60152d = AbstractC20739o.m66424l(strArrSplit[3]);
        this.f60153e = AbstractC20739o.m66424l(strArrSplit[4]);
    }

    /* renamed from: a */
    public String m65391a() {
        return this.f60149a;
    }
}
