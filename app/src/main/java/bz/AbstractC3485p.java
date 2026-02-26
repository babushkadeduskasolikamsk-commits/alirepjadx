package bz;

import android.util.Base64;
import bz.C3473d;
import com.google.android.datatransport.Priority;

/* renamed from: bz.p */
/* loaded from: classes.dex */
public abstract class AbstractC3485p {

    /* renamed from: bz.p$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC3485p mo15409a();

        /* renamed from: b */
        public abstract a mo15410b(String str);

        /* renamed from: c */
        public abstract a mo15411c(byte[] bArr);

        /* renamed from: d */
        public abstract a mo15412d(Priority priority);
    }

    /* renamed from: a */
    public static a m15440a() {
        return new C3473d.b().mo15412d(Priority.DEFAULT);
    }

    /* renamed from: b */
    public abstract String mo15406b();

    /* renamed from: c */
    public abstract byte[] mo15407c();

    /* renamed from: d */
    public abstract Priority mo15408d();

    /* renamed from: e */
    public boolean m15441e() {
        return mo15407c() != null;
    }

    /* renamed from: f */
    public AbstractC3485p m15442f(Priority priority) {
        return m15440a().mo15410b(mo15406b()).mo15412d(priority).mo15411c(mo15407c()).mo15409a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", mo15406b(), mo15408d(), mo15407c() == null ? "" : Base64.encodeToString(mo15407c(), 2));
    }
}
