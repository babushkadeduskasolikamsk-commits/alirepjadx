package p542r3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.C1587e;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p482p2.AbstractC20009a;
import p542r3.AbstractC20649c;

/* renamed from: r3.b */
/* loaded from: classes3.dex */
public class C20648b extends AbstractC20647a {

    /* renamed from: o */
    public final AbstractC20649c.a f60792o;

    /* renamed from: p */
    public Uri f60793p;

    /* renamed from: q */
    public String[] f60794q;

    /* renamed from: r */
    public String f60795r;

    /* renamed from: s */
    public String[] f60796s;

    /* renamed from: t */
    public String f60797t;

    /* renamed from: u */
    public Cursor f60798u;

    /* renamed from: v */
    public C1587e f60799v;

    public C20648b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f60792o = new AbstractC20649c.a();
        this.f60793p = uri;
        this.f60794q = strArr;
        this.f60795r = str;
        this.f60796s = strArr2;
        this.f60797t = str2;
    }

    @Override // p542r3.AbstractC20647a
    /* renamed from: A */
    public void mo66051A() {
        super.mo66051A();
        synchronized (this) {
            try {
                C1587e c1587e = this.f60799v;
                if (c1587e != null) {
                    c1587e.m7069a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public void mo66066f(Cursor cursor) {
        if (m66078k()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f60798u;
        this.f60798u = cursor;
        if (m66079l()) {
            super.mo66066f(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p542r3.AbstractC20647a
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public Cursor mo66056F() {
        synchronized (this) {
            if (m66055E()) {
                throw new OperationCanceledException();
            }
            this.f60799v = new C1587e();
        }
        try {
            Cursor cursorM64296a = AbstractC20009a.m64296a(m66076i().getContentResolver(), this.f60793p, this.f60794q, this.f60795r, this.f60796s, this.f60797t, this.f60799v);
            if (cursorM64296a != null) {
                try {
                    cursorM64296a.getCount();
                    cursorM64296a.registerContentObserver(this.f60792o);
                } catch (RuntimeException e11) {
                    cursorM64296a.close();
                    throw e11;
                }
            }
            synchronized (this) {
                this.f60799v = null;
            }
            return cursorM64296a;
        } catch (Throwable th2) {
            synchronized (this) {
                this.f60799v = null;
                throw th2;
            }
        }
    }

    @Override // p542r3.AbstractC20647a
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void mo66057G(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p542r3.AbstractC20647a, p542r3.AbstractC20649c
    /* renamed from: g */
    public void mo66059g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo66059g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f60793p);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f60794q));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f60795r);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f60796s));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f60797t);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f60798u);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f60806g);
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: q */
    public void mo66067q() {
        super.mo66067q();
        mo66069s();
        Cursor cursor = this.f60798u;
        if (cursor != null && !cursor.isClosed()) {
            this.f60798u.close();
        }
        this.f60798u = null;
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: r */
    public void mo66068r() {
        Cursor cursor = this.f60798u;
        if (cursor != null) {
            mo66066f(cursor);
        }
        if (m66087y() || this.f60798u == null) {
            m66075h();
        }
    }

    @Override // p542r3.AbstractC20649c
    /* renamed from: s */
    public void mo66069s() {
        m66071b();
    }
}
