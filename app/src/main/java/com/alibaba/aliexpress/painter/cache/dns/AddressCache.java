package com.alibaba.aliexpress.painter.cache.dns;

import androidx.collection.C1401o;
import java.net.InetAddress;
import p764y.C23082f;

/* loaded from: classes.dex */
public class AddressCache {

    /* renamed from: a */
    public final long f13910a;

    /* renamed from: b */
    public final C1401o f13911b = new C1401o(16);

    public enum From {
        httpdns,
        lookup
    }

    /* renamed from: com.alibaba.aliexpress.painter.cache.dns.AddressCache$a */
    public static class C4091a {

        /* renamed from: a */
        public final InetAddress[] f13912a;

        /* renamed from: b */
        public final long f13913b;

        public C4091a(InetAddress[] inetAddressArr, long j11) {
            this.f13912a = inetAddressArr;
            this.f13913b = System.currentTimeMillis() + j11;
        }
    }

    /* renamed from: com.alibaba.aliexpress.painter.cache.dns.AddressCache$b */
    public static class C4092b {

        /* renamed from: a */
        public final String f13914a;

        /* renamed from: b */
        public final From f13915b;

        public C4092b(String str, From from) {
            this.f13914a = str;
            this.f13915b = from;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4092b)) {
                return false;
            }
            C4092b c4092b = (C4092b) obj;
            String str = this.f13914a;
            if (str == null ? c4092b.f13914a == null : str.equals(c4092b.f13914a)) {
                return this.f13915b == c4092b.f13915b;
            }
            return false;
        }

        public int hashCode() {
            String str = this.f13914a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            From from = this.f13915b;
            return iHashCode + (from != null ? from.hashCode() : 0);
        }
    }

    public AddressCache(long j11) {
        this.f13910a = j11 <= 0 ? C23082f.UPDATE_MAX_AGE : j11;
    }

    /* renamed from: a */
    public void m17187a() {
        this.f13911b.evictAll();
    }

    /* renamed from: b */
    public InetAddress[] m17188b(String str, From from) {
        C4091a c4091a = (C4091a) this.f13911b.get(new C4092b(str, from));
        if (c4091a == null || c4091a.f13913b < System.currentTimeMillis()) {
            return null;
        }
        return c4091a.f13912a;
    }

    /* renamed from: c */
    public void m17189c(String str, From from, InetAddress[] inetAddressArr) {
        this.f13911b.put(new C4092b(str, from), new C4091a(inetAddressArr, this.f13910a));
    }
}
