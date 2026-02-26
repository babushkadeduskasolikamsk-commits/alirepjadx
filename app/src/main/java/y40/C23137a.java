package y40;

import com.google.firebase.perf.p116v1.C12230c;
import w40.C22673a;

/* renamed from: y40.a */
/* loaded from: classes.dex */
public class C23137a extends AbstractC23141e {

    /* renamed from: b */
    public static final C22673a f68609b = C22673a.m72213e();

    /* renamed from: a */
    public final C12230c f68610a;

    public C23137a(C12230c c12230c) {
        this.f68610a = c12230c;
    }

    @Override // y40.AbstractC23141e
    /* renamed from: c */
    public boolean mo73265c() {
        if (m73266g()) {
            return true;
        }
        f68609b.m72222j("ApplicationInfo is invalid");
        return false;
    }

    /* renamed from: g */
    public final boolean m73266g() {
        C12230c c12230c = this.f68610a;
        if (c12230c == null) {
            f68609b.m72222j("ApplicationInfo is null");
            return false;
        }
        if (!c12230c.m43995d0()) {
            f68609b.m72222j("GoogleAppId is null");
            return false;
        }
        if (!this.f68610a.m43993b0()) {
            f68609b.m72222j("AppInstanceId is null");
            return false;
        }
        if (!this.f68610a.m43994c0()) {
            f68609b.m72222j("ApplicationProcessState is null");
            return false;
        }
        if (!this.f68610a.m43992a0()) {
            return true;
        }
        if (!this.f68610a.m43990X().m43966W()) {
            f68609b.m72222j("AndroidAppInfo.packageName is null");
            return false;
        }
        if (this.f68610a.m43990X().m43967X()) {
            return true;
        }
        f68609b.m72222j("AndroidAppInfo.sdkVersion is null");
        return false;
    }
}
