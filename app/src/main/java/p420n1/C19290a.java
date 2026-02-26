package p420n1;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import p420n1.C19326s;

/* renamed from: n1.a */
/* loaded from: classes3.dex */
public final class C19290a extends C19326s.b {

    /* renamed from: a */
    public final int f56506a;

    /* renamed from: b */
    public final int f56507b;

    /* renamed from: c */
    public final CallbackToFutureAdapter.C1421a f56508c;

    public C19290a(int i11, int i12, CallbackToFutureAdapter.C1421a c1421a) {
        this.f56506a = i11;
        this.f56507b = i12;
        if (c1421a == null) {
            throw new NullPointerException("Null completer");
        }
        this.f56508c = c1421a;
    }

    @Override // p420n1.C19326s.b
    /* renamed from: a */
    public CallbackToFutureAdapter.C1421a mo61956a() {
        return this.f56508c;
    }

    @Override // p420n1.C19326s.b
    /* renamed from: b */
    public int mo61957b() {
        return this.f56506a;
    }

    @Override // p420n1.C19326s.b
    /* renamed from: c */
    public int mo61958c() {
        return this.f56507b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C19326s.b) {
            C19326s.b bVar = (C19326s.b) obj;
            if (this.f56506a == bVar.mo61957b() && this.f56507b == bVar.mo61958c() && this.f56508c.equals(bVar.mo61956a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f56506a ^ 1000003) * 1000003) ^ this.f56507b) * 1000003) ^ this.f56508c.hashCode();
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.f56506a + ", rotationDegrees=" + this.f56507b + ", completer=" + this.f56508c + "}";
    }
}
