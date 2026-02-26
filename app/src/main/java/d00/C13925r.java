package d00;

import android.os.Bundle;
import com.google.android.gms.common.api.C8907a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;

/* renamed from: d00.r */
/* loaded from: classes5.dex */
public class C13925r implements C8907a.d {

    /* renamed from: b */
    public static final C13925r f41349b = m49359a().m49361a();

    /* renamed from: a */
    public final String f41350a;

    /* renamed from: d00.r$a */
    public static class a {

        /* renamed from: a */
        public String f41351a;

        public /* synthetic */ a(byte[] bArr) {
        }

        /* renamed from: a */
        public C13925r m49361a() {
            return new C13925r(this.f41351a, null);
        }

        /* renamed from: b */
        public a m49362b(String str) {
            this.f41351a = str;
            return this;
        }
    }

    public /* synthetic */ C13925r(String str, byte[] bArr) {
        this.f41350a = str;
    }

    /* renamed from: a */
    public static a m49359a() {
        return new a(null);
    }

    /* renamed from: b */
    public final Bundle m49360b() {
        Bundle bundle = new Bundle();
        String str = this.f41350a;
        if (str != null) {
            bundle.putString(MtopJSBridge.MtopJSParam.API, str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13925r) {
            return AbstractC13904k.m49313a(this.f41350a, ((C13925r) obj).f41350a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f41350a);
    }
}
