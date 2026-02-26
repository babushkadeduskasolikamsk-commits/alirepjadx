package android.taobao.windvane.connect;

import java.util.HashMap;
import java.util.Map;

/* renamed from: android.taobao.windvane.connect.d */
/* loaded from: classes.dex */
public class C0306d {

    /* renamed from: a */
    public int f788a = 0;

    /* renamed from: b */
    public String f789b = null;

    /* renamed from: c */
    public Map f790c = new HashMap();

    /* renamed from: d */
    public byte[] f791d = null;

    /* renamed from: a */
    public void m987a(String str, String str2) {
        this.f790c.put(str, str2);
    }

    /* renamed from: b */
    public byte[] m988b() {
        return this.f791d;
    }

    /* renamed from: c */
    public Map m989c() {
        return this.f790c;
    }

    /* renamed from: d */
    public int m990d() {
        return this.f788a;
    }

    /* renamed from: e */
    public boolean m991e() {
        return this.f788a == 200;
    }

    /* renamed from: f */
    public void m992f(byte[] bArr) {
        this.f791d = bArr;
    }

    /* renamed from: g */
    public void m993g(String str) {
        this.f789b = str;
    }

    /* renamed from: h */
    public void m994h(int i11) {
        this.f788a = i11;
    }
}
