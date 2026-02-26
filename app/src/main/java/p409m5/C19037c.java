package p409m5;

import android.content.Context;
import android.text.TextUtils;
import p601s5.AbstractC21431d;

/* renamed from: m5.c */
/* loaded from: classes3.dex */
public class C19037c implements InterfaceC19035a {

    /* renamed from: a */
    public String f55482a;

    public C19037c(String str) {
        this.f55482a = str;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: a */
    public boolean mo61037a() {
        return true;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: b */
    public boolean mo61038b(Context context, String str, byte[] bArr) {
        return false;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: c */
    public byte[] mo61039c(Context context, String str) {
        return null;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: d */
    public String mo61040d(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(this.f55482a) && "HMAC_SHA1".equalsIgnoreCase(str)) {
            return AbstractC21431d.m68802b(this.f55482a.getBytes(), str3.getBytes());
        }
        return null;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: e */
    public byte[] mo61041e(Context context, String str, String str2, byte[] bArr) {
        return null;
    }
}
