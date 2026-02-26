package androidx.work;

import android.app.Notification;

/* renamed from: androidx.work.f */
/* loaded from: classes3.dex */
public final class C2927f {

    /* renamed from: a */
    public final int f10617a;

    /* renamed from: b */
    public final int f10618b;

    /* renamed from: c */
    public final Notification f10619c;

    public C2927f(int i11, Notification notification, int i12) {
        this.f10617a = i11;
        this.f10619c = notification;
        this.f10618b = i12;
    }

    /* renamed from: a */
    public int m13792a() {
        return this.f10618b;
    }

    /* renamed from: b */
    public Notification m13793b() {
        return this.f10619c;
    }

    /* renamed from: c */
    public int m13794c() {
        return this.f10617a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2927f.class != obj.getClass()) {
            return false;
        }
        C2927f c2927f = (C2927f) obj;
        if (this.f10617a == c2927f.f10617a && this.f10618b == c2927f.f10618b) {
            return this.f10619c.equals(c2927f.f10619c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f10617a * 31) + this.f10618b) * 31) + this.f10619c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f10617a + ", mForegroundServiceType=" + this.f10618b + ", mNotification=" + this.f10619c + '}';
    }
}
