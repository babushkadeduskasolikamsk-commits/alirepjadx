package f80;

import com.yandex.pay.data.redirection.models.RedirectionStrategy;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f80.a */
/* loaded from: classes4.dex */
public final class C14454a {

    /* renamed from: a */
    public final int f42781a;

    /* renamed from: b */
    public final int f42782b;

    /* renamed from: c */
    public final String f42783c;

    /* renamed from: d */
    public final List f42784d;

    /* renamed from: e */
    public final RedirectionStrategy f42785e;

    public C14454a(int i11, int i12, String packageName, List fingerprints, RedirectionStrategy redirectionStrategy) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(fingerprints, "fingerprints");
        Intrinsics.checkNotNullParameter(redirectionStrategy, "redirectionStrategy");
        this.f42781a = i11;
        this.f42782b = i12;
        this.f42783c = packageName;
        this.f42784d = fingerprints;
        this.f42785e = redirectionStrategy;
    }

    /* renamed from: a */
    public final List m50885a() {
        return this.f42784d;
    }

    /* renamed from: b */
    public final int m50886b() {
        return this.f42782b;
    }

    /* renamed from: c */
    public final int m50887c() {
        return this.f42781a;
    }

    /* renamed from: d */
    public final String m50888d() {
        return this.f42783c;
    }

    /* renamed from: e */
    public final RedirectionStrategy m50889e() {
        return this.f42785e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14454a)) {
            return false;
        }
        C14454a c14454a = (C14454a) obj;
        return this.f42781a == c14454a.f42781a && this.f42782b == c14454a.f42782b && Intrinsics.areEqual(this.f42783c, c14454a.f42783c) && Intrinsics.areEqual(this.f42784d, c14454a.f42784d) && this.f42785e == c14454a.f42785e;
    }

    public int hashCode() {
        return (((((((this.f42781a * 31) + this.f42782b) * 31) + this.f42783c.hashCode()) * 31) + this.f42784d.hashCode()) * 31) + this.f42785e.hashCode();
    }

    public String toString() {
        return "HostApp(minPaySdkVersionForRedirect=" + this.f42781a + ", minAmVersionForRedirect=" + this.f42782b + ", packageName=" + this.f42783c + ", fingerprints=" + this.f42784d + ", redirectionStrategy=" + this.f42785e + ")";
    }
}
