package p481p1;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* renamed from: p1.b */
/* loaded from: classes3.dex */
public final class C20003b extends AbstractC20006e {

    /* renamed from: a */
    public final UUID f58731a;

    /* renamed from: b */
    public final int f58732b;

    /* renamed from: c */
    public final int f58733c;

    /* renamed from: d */
    public final Rect f58734d;

    /* renamed from: e */
    public final Size f58735e;

    /* renamed from: f */
    public final int f58736f;

    /* renamed from: g */
    public final boolean f58737g;

    /* renamed from: h */
    public final boolean f58738h;

    public C20003b(UUID uuid, int i11, int i12, Rect rect, Size size, int i13, boolean z11, boolean z12) {
        if (uuid == null) {
            throw new NullPointerException("Null getUuid");
        }
        this.f58731a = uuid;
        this.f58732b = i11;
        this.f58733c = i12;
        if (rect == null) {
            throw new NullPointerException("Null getCropRect");
        }
        this.f58734d = rect;
        if (size == null) {
            throw new NullPointerException("Null getSize");
        }
        this.f58735e = size;
        this.f58736f = i13;
        this.f58737g = z11;
        this.f58738h = z12;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: a */
    public Rect mo64279a() {
        return this.f58734d;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: b */
    public int mo64280b() {
        return this.f58733c;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: c */
    public int mo64281c() {
        return this.f58736f;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: d */
    public Size mo64282d() {
        return this.f58735e;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: e */
    public int mo64283e() {
        return this.f58732b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC20006e) {
            AbstractC20006e abstractC20006e = (AbstractC20006e) obj;
            if (this.f58731a.equals(abstractC20006e.mo64284f()) && this.f58732b == abstractC20006e.mo64283e() && this.f58733c == abstractC20006e.mo64280b() && this.f58734d.equals(abstractC20006e.mo64279a()) && this.f58735e.equals(abstractC20006e.mo64282d()) && this.f58736f == abstractC20006e.mo64281c() && this.f58737g == abstractC20006e.mo64285g() && this.f58738h == abstractC20006e.mo64286k()) {
                return true;
            }
        }
        return false;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: f */
    public UUID mo64284f() {
        return this.f58731a;
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: g */
    public boolean mo64285g() {
        return this.f58737g;
    }

    public int hashCode() {
        return ((((((((((((((this.f58731a.hashCode() ^ 1000003) * 1000003) ^ this.f58732b) * 1000003) ^ this.f58733c) * 1000003) ^ this.f58734d.hashCode()) * 1000003) ^ this.f58735e.hashCode()) * 1000003) ^ this.f58736f) * 1000003) ^ (this.f58737g ? 1231 : 1237)) * 1000003) ^ (this.f58738h ? 1231 : 1237);
    }

    @Override // p481p1.AbstractC20006e
    /* renamed from: k */
    public boolean mo64286k() {
        return this.f58738h;
    }

    public String toString() {
        return "OutConfig{getUuid=" + this.f58731a + ", getTargets=" + this.f58732b + ", getFormat=" + this.f58733c + ", getCropRect=" + this.f58734d + ", getSize=" + this.f58735e + ", getRotationDegrees=" + this.f58736f + ", isMirroring=" + this.f58737g + ", shouldRespectInputCropRect=" + this.f58738h + "}";
    }
}
