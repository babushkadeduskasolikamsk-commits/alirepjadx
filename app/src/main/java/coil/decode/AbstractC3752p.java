package coil.decode;

import android.content.Context;
import coil.decode.AbstractC3751o;
import coil.util.AbstractC3826j;
import java.io.Closeable;
import okio.AbstractC19801k;
import okio.C19778c0;
import okio.InterfaceC19785g;

/* renamed from: coil.decode.p */
/* loaded from: classes3.dex */
public abstract class AbstractC3752p {
    /* renamed from: a */
    public static final AbstractC3751o m16169a(InterfaceC19785g interfaceC19785g, Context context) {
        return new C3754r(interfaceC19785g, AbstractC3826j.m16541l(context), null);
    }

    /* renamed from: b */
    public static final AbstractC3751o m16170b(InterfaceC19785g interfaceC19785g, Context context, AbstractC3751o.a aVar) {
        return new C3754r(interfaceC19785g, AbstractC3826j.m16541l(context), aVar);
    }

    /* renamed from: c */
    public static final AbstractC3751o m16171c(C19778c0 c19778c0, AbstractC19801k abstractC19801k, String str, Closeable closeable) {
        return new C3750n(c19778c0, abstractC19801k, str, closeable, null);
    }

    /* renamed from: d */
    public static /* synthetic */ AbstractC3751o m16172d(C19778c0 c19778c0, AbstractC19801k abstractC19801k, String str, Closeable closeable, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            abstractC19801k = AbstractC19801k.f58517b;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            closeable = null;
        }
        return m16171c(c19778c0, abstractC19801k, str, closeable);
    }
}
