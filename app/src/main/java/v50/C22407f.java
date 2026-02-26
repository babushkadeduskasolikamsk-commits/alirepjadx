package v50;

import com.google.zxing.qrcode.decoder.C12620g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* renamed from: v50.f */
/* loaded from: classes5.dex */
public final class C22407f {

    /* renamed from: a */
    public Mode f66581a;

    /* renamed from: b */
    public ErrorCorrectionLevel f66582b;

    /* renamed from: c */
    public C12620g f66583c;

    /* renamed from: d */
    public int f66584d = -1;

    /* renamed from: e */
    public C22403b f66585e;

    /* renamed from: b */
    public static boolean m71458b(int i11) {
        return i11 >= 0 && i11 < 8;
    }

    /* renamed from: a */
    public C22403b m71459a() {
        return this.f66585e;
    }

    /* renamed from: c */
    public void m71460c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f66582b = errorCorrectionLevel;
    }

    /* renamed from: d */
    public void m71461d(int i11) {
        this.f66584d = i11;
    }

    /* renamed from: e */
    public void m71462e(C22403b c22403b) {
        this.f66585e = c22403b;
    }

    /* renamed from: f */
    public void m71463f(Mode mode) {
        this.f66581a = mode;
    }

    /* renamed from: g */
    public void m71464g(C12620g c12620g) {
        this.f66583c = c12620g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f66581a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f66582b);
        sb2.append("\n version: ");
        sb2.append(this.f66583c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f66584d);
        if (this.f66585e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f66585e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
