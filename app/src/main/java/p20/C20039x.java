package p20;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityServiceException;
import i10.AbstractC15274l;
import i10.C15270j;
import java.util.ArrayList;
import v20.AbstractC22334a0;
import v20.AbstractC22342h;
import v20.C22348n;
import v20.C22359y;

/* renamed from: p20.x */
/* loaded from: classes5.dex */
public final class C20039x {

    /* renamed from: a */
    public final C22348n f58770a;

    /* renamed from: b */
    public final String f58771b;

    /* renamed from: c */
    public final C22359y f58772c;

    public C20039x(Context context, C22348n c22348n) {
        this.f58771b = context.getPackageName();
        this.f58770a = c22348n;
        if (AbstractC22334a0.m71238a(context)) {
            this.f58772c = new C22359y(context, c22348n, "IntegrityService", AbstractC20040y.f58773a, C20036u.f58761a, null, null);
        } else {
            c22348n.m71253b("Phonesky is not installed.", new Object[0]);
            this.f58772c = null;
        }
    }

    /* renamed from: a */
    public static /* bridge */ /* synthetic */ Bundle m64323a(C20039x c20039x, byte[] bArr, Long l11) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c20039x.f58771b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 1);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l11 != null) {
            bundle.putLong("cloud.prj", l11.longValue());
        }
        ArrayList<AbstractC22342h> arrayList = new ArrayList();
        arrayList.add(AbstractC22342h.m71248c(3, System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC22342h abstractC22342h : arrayList) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("event_type", 3);
            bundle2.putLong("event_timestamp", abstractC22342h.mo71247b());
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }

    /* renamed from: b */
    public final Task m64325b(AbstractC20018c abstractC20018c) {
        if (this.f58772c == null) {
            return AbstractC15274l.m53185d(new IntegrityServiceException(-2, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(abstractC20018c.mo64309c(), 10);
            Long lMo64308b = abstractC20018c.mo64308b();
            this.f58770a.m71255d("requestIntegrityToken(%s)", abstractC20018c);
            C15270j c15270j = new C15270j();
            this.f58772c.m71273p(new C20037v(this, c15270j, bArrDecode, lMo64308b, c15270j, abstractC20018c), c15270j);
            return c15270j.m53167a();
        } catch (IllegalArgumentException e11) {
            return AbstractC15274l.m53185d(new IntegrityServiceException(-13, e11));
        }
    }
}
