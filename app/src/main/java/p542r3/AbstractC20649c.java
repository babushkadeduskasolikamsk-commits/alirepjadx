package p542r3;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.core.util.AbstractC1608c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: r3.c */
/* loaded from: classes3.dex */
public abstract class AbstractC20649c {

    /* renamed from: a */
    public int f60800a;

    /* renamed from: b */
    public b f60801b;

    /* renamed from: c */
    public Context f60802c;

    /* renamed from: d */
    public boolean f60803d = false;

    /* renamed from: e */
    public boolean f60804e = false;

    /* renamed from: f */
    public boolean f60805f = true;

    /* renamed from: g */
    public boolean f60806g = false;

    /* renamed from: h */
    public boolean f60807h = false;

    /* renamed from: r3.c$a */
    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            AbstractC20649c.this.m66081o();
        }
    }

    /* renamed from: r3.c$b */
    public interface b {
        /* renamed from: a */
        void mo65151a(AbstractC20649c abstractC20649c, Object obj);
    }

    public AbstractC20649c(Context context) {
        this.f60802c = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m66070a() {
        this.f60804e = true;
        m66080m();
    }

    /* renamed from: b */
    public boolean m66071b() {
        return mo66060n();
    }

    /* renamed from: c */
    public void m66072c() {
        this.f60807h = false;
    }

    /* renamed from: d */
    public String m66073d(Object obj) {
        StringBuilder sb2 = new StringBuilder(64);
        AbstractC1608c.m7150a(obj, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    /* renamed from: f */
    public void mo66066f(Object obj) {
        b bVar = this.f60801b;
        if (bVar != null) {
            bVar.mo65151a(this, obj);
        }
    }

    /* renamed from: g */
    public void mo66059g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f60800a);
        printWriter.print(" mListener=");
        printWriter.println(this.f60801b);
        if (this.f60803d || this.f60806g || this.f60807h) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f60803d);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f60806g);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f60807h);
        }
        if (this.f60804e || this.f60805f) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f60804e);
            printWriter.print(" mReset=");
            printWriter.println(this.f60805f);
        }
    }

    /* renamed from: h */
    public void m66075h() {
        mo66061p();
    }

    /* renamed from: i */
    public Context m66076i() {
        return this.f60802c;
    }

    /* renamed from: j */
    public boolean m66077j() {
        return this.f60804e;
    }

    /* renamed from: k */
    public boolean m66078k() {
        return this.f60805f;
    }

    /* renamed from: l */
    public boolean m66079l() {
        return this.f60803d;
    }

    /* renamed from: n */
    public abstract boolean mo66060n();

    /* renamed from: o */
    public void m66081o() {
        if (this.f60803d) {
            m66075h();
        } else {
            this.f60806g = true;
        }
    }

    /* renamed from: r */
    public abstract void mo66068r();

    /* renamed from: t */
    public void m66082t(int i11, b bVar) {
        if (this.f60801b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f60801b = bVar;
        this.f60800a = i11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        AbstractC1608c.m7150a(this, sb2);
        sb2.append(" id=");
        sb2.append(this.f60800a);
        sb2.append("}");
        return sb2.toString();
    }

    /* renamed from: u */
    public void m66083u() {
        mo66067q();
        this.f60805f = true;
        this.f60803d = false;
        this.f60804e = false;
        this.f60806g = false;
        this.f60807h = false;
    }

    /* renamed from: v */
    public void m66084v() {
        if (this.f60807h) {
            m66081o();
        }
    }

    /* renamed from: w */
    public final void m66085w() {
        this.f60803d = true;
        this.f60805f = false;
        this.f60804e = false;
        mo66068r();
    }

    /* renamed from: x */
    public void m66086x() {
        this.f60803d = false;
        mo66069s();
    }

    /* renamed from: y */
    public boolean m66087y() {
        boolean z11 = this.f60806g;
        this.f60806g = false;
        this.f60807h |= z11;
        return z11;
    }

    /* renamed from: z */
    public void m66088z(b bVar) {
        b bVar2 = this.f60801b;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (bVar2 != bVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f60801b = null;
    }

    /* renamed from: e */
    public void m66074e() {
    }

    /* renamed from: m */
    public void m66080m() {
    }

    /* renamed from: p */
    public void mo66061p() {
    }

    /* renamed from: q */
    public void mo66067q() {
    }

    /* renamed from: s */
    public void mo66069s() {
    }
}
