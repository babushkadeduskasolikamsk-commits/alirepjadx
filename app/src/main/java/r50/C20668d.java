package r50;

import java.util.List;

/* renamed from: r50.d */
/* loaded from: classes5.dex */
public final class C20668d {

    /* renamed from: a */
    public final byte[] f60857a;

    /* renamed from: b */
    public int f60858b;

    /* renamed from: c */
    public final String f60859c;

    /* renamed from: d */
    public final List f60860d;

    /* renamed from: e */
    public final String f60861e;

    /* renamed from: f */
    public Object f60862f;

    /* renamed from: g */
    public final int f60863g;

    /* renamed from: h */
    public final int f60864h;

    public C20668d(byte[] bArr, String str, List list, String str2, int i11, int i12) {
        this.f60857a = bArr;
        this.f60858b = bArr == null ? 0 : bArr.length * 8;
        this.f60859c = str;
        this.f60860d = list;
        this.f60861e = str2;
        this.f60863g = i12;
        this.f60864h = i11;
    }

    /* renamed from: a */
    public List m66138a() {
        return this.f60860d;
    }

    /* renamed from: b */
    public String m66139b() {
        return this.f60861e;
    }

    /* renamed from: c */
    public Object m66140c() {
        return this.f60862f;
    }

    /* renamed from: d */
    public byte[] m66141d() {
        return this.f60857a;
    }

    /* renamed from: e */
    public int m66142e() {
        return this.f60863g;
    }

    /* renamed from: f */
    public int m66143f() {
        return this.f60864h;
    }

    /* renamed from: g */
    public String m66144g() {
        return this.f60859c;
    }

    /* renamed from: h */
    public boolean m66145h() {
        return this.f60863g >= 0 && this.f60864h >= 0;
    }

    /* renamed from: i */
    public void m66146i(Object obj) {
        this.f60862f = obj;
    }
}
