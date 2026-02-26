package ru.mail.libverify.p577l;

import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.l.f */
/* loaded from: classes6.dex */
public final class C21150f implements Gsonable {
    private a detail_status;
    private String eTag;
    private long lastModified;
    private b status;
    private long timeout;
    private long timestamp;
    private String url;

    /* renamed from: ru.mail.libverify.l.f$a */
    public enum a {
        CALL_TEMPLATE_SENT,
        ERROR,
        UNKNOWN
    }

    /* renamed from: ru.mail.libverify.l.f$b */
    public enum b {
        ENABLED,
        DISABLED,
        UNKNOWN
    }

    /* renamed from: a */
    public final String m67999a() {
        return this.eTag;
    }

    /* renamed from: b */
    public final void m68000b(long j11) {
        this.timestamp = j11;
    }

    /* renamed from: c */
    public final void m68001c(Long l11) {
        if (l11 == null) {
            return;
        }
        this.lastModified = l11.longValue();
    }

    /* renamed from: d */
    public final void m68002d(String str) {
        if (str == null) {
            return;
        }
        this.eTag = str;
    }

    /* renamed from: e */
    public final long m68003e() {
        return this.lastModified;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C21150f.class == obj.getClass()) {
            C21150f c21150f = (C21150f) obj;
            if (this.timeout != c21150f.timeout) {
                return false;
            }
            String str = this.url;
            if (str == null ? c21150f.url != null : !str.equals(c21150f.url)) {
                return false;
            }
            if (this.status == c21150f.status && this.detail_status == c21150f.detail_status) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final b m68004f() {
        if (this.status == null) {
            this.status = b.UNKNOWN;
        }
        return this.status;
    }

    /* renamed from: g */
    public final long m68005g() {
        return this.timeout;
    }

    /* renamed from: h */
    public final long m68006h() {
        return this.timestamp;
    }

    public final int hashCode() {
        long j11 = this.timeout;
        int i11 = ((int) (j11 ^ (j11 >>> 32))) * 31;
        String str = this.url;
        int iHashCode = (i11 + (str != null ? str.hashCode() : 0)) * 31;
        b bVar = this.status;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        a aVar = this.detail_status;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    /* renamed from: i */
    public final String m68007i() {
        return this.url;
    }
}
