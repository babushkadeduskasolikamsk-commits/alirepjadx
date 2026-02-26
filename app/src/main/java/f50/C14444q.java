package f50;

import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.InterfaceC12260n;

/* renamed from: f50.q */
/* loaded from: classes.dex */
public class C14444q implements InterfaceC12260n {

    /* renamed from: a */
    public final String f42748a;

    /* renamed from: b */
    public final int f42749b;

    public C14444q(String str, int i11) {
        this.f42748a = str;
        this.f42749b = i11;
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12260n
    /* renamed from: a */
    public String mo44308a() {
        if (this.f42749b == 0) {
            return "";
        }
        m50864f();
        return this.f42748a;
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12260n
    /* renamed from: b */
    public long mo44309b() {
        if (this.f42749b == 0) {
            return 0L;
        }
        String strM50863e = m50863e();
        try {
            return Long.valueOf(strM50863e).longValue();
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM50863e, Constants.LONG), e11);
        }
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12260n
    /* renamed from: c */
    public double mo44310c() {
        if (this.f42749b == 0) {
            return 0.0d;
        }
        String strM50863e = m50863e();
        try {
            return Double.valueOf(strM50863e).doubleValue();
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM50863e, "double"), e11);
        }
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12260n
    /* renamed from: d */
    public boolean mo44311d() {
        if (this.f42749b == 0) {
            return false;
        }
        String strM50863e = m50863e();
        if (C14439l.f42722f.matcher(strM50863e).matches()) {
            return true;
        }
        if (C14439l.f42723g.matcher(strM50863e).matches()) {
            return false;
        }
        throw new IllegalArgumentException(String.format("[Value: %s] cannot be converted to a %s.", strM50863e, "boolean"));
    }

    /* renamed from: e */
    public final String m50863e() {
        return mo44308a().trim();
    }

    /* renamed from: f */
    public final void m50864f() {
        if (this.f42748a == null) {
            throw new IllegalArgumentException("Value is null, and cannot be converted to the desired type.");
        }
    }

    @Override // com.google.firebase.remoteconfig.InterfaceC12260n
    public int getSource() {
        return this.f42749b;
    }
}
