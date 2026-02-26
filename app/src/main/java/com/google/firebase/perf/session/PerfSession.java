package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.p116v1.C12235h;
import com.google.firebase.perf.p116v1.SessionVerbosity;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.Timer;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new C12190a();

    /* renamed from: a */
    public final String f36690a;

    /* renamed from: b */
    public final Timer f36691b;

    /* renamed from: c */
    public boolean f36692c;

    /* renamed from: com.google.firebase.perf.session.PerfSession$a */
    public class C12190a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PerfSession createFromParcel(Parcel parcel) {
            return new PerfSession(parcel, (C12190a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PerfSession[] newArray(int i11) {
            return new PerfSession[i11];
        }
    }

    public /* synthetic */ PerfSession(Parcel parcel, C12190a c12190a) {
        this(parcel);
    }

    /* renamed from: b */
    public static C12235h[] m43840b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        C12235h[] c12235hArr = new C12235h[list.size()];
        C12235h c12235hM43843a = ((PerfSession) list.get(0)).m43843a();
        boolean z11 = false;
        for (int i11 = 1; i11 < list.size(); i11++) {
            C12235h c12235hM43843a2 = ((PerfSession) list.get(i11)).m43843a();
            if (z11 || !((PerfSession) list.get(i11)).m43847g()) {
                c12235hArr[i11] = c12235hM43843a2;
            } else {
                c12235hArr[0] = c12235hM43843a2;
                c12235hArr[i11] = c12235hM43843a;
                z11 = true;
            }
        }
        if (!z11) {
            c12235hArr[0] = c12235hM43843a;
        }
        return c12235hArr;
    }

    /* renamed from: c */
    public static PerfSession m43841c(String str) {
        PerfSession perfSession = new PerfSession(str.replace("-", ""), new C12198a());
        perfSession.m43849i(m43842j());
        return perfSession;
    }

    /* renamed from: j */
    public static boolean m43842j() {
        C12159a c12159aM43689g = C12159a.m43689g();
        return c12159aM43689g.m43700K() && Math.random() < c12159aM43689g.m43693D();
    }

    /* renamed from: a */
    public C12235h m43843a() {
        C12235h.c cVarM44085D = C12235h.m44078Y().m44085D(this.f36690a);
        if (this.f36692c) {
            cVarM44085D.m44084C(SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS);
        }
        return (C12235h) cVarM44085D.m45068r();
    }

    /* renamed from: d */
    public Timer m43844d() {
        return this.f36691b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public boolean m43845e() {
        return this.f36692c;
    }

    /* renamed from: f */
    public boolean m43846f() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f36691b.m43861c()) > C12159a.m43689g().m43690A();
    }

    /* renamed from: g */
    public boolean m43847g() {
        return this.f36692c;
    }

    /* renamed from: h */
    public String m43848h() {
        return this.f36690a;
    }

    /* renamed from: i */
    public void m43849i(boolean z11) {
        this.f36692c = z11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f36690a);
        parcel.writeByte(this.f36692c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f36691b, 0);
    }

    public PerfSession(String str, C12198a c12198a) {
        this.f36692c = false;
        this.f36690a = str;
        this.f36691b = c12198a.m43867a();
    }

    public PerfSession(Parcel parcel) {
        this.f36692c = false;
        this.f36690a = parcel.readString();
        this.f36692c = parcel.readByte() != 0;
        this.f36691b = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }
}
