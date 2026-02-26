package p614t3;

import android.text.TextUtils;
import androidx.core.util.AbstractC1609d;

/* renamed from: t3.f */
/* loaded from: classes3.dex */
public class C21727f implements InterfaceC21724c {

    /* renamed from: a */
    public String f64135a;

    /* renamed from: b */
    public int f64136b;

    /* renamed from: c */
    public int f64137c;

    public C21727f(String str, int i11, int i12) {
        this.f64135a = str;
        this.f64136b = i11;
        this.f64137c = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21727f)) {
            return false;
        }
        C21727f c21727f = (C21727f) obj;
        return (this.f64136b < 0 || c21727f.f64136b < 0) ? TextUtils.equals(this.f64135a, c21727f.f64135a) && this.f64137c == c21727f.f64137c : TextUtils.equals(this.f64135a, c21727f.f64135a) && this.f64136b == c21727f.f64136b && this.f64137c == c21727f.f64137c;
    }

    public int hashCode() {
        return AbstractC1609d.m7152b(this.f64135a, Integer.valueOf(this.f64137c));
    }
}
