package p354k4;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: k4.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17674a {

    /* renamed from: a */
    public final DataSetObservable f52492a = new DataSetObservable();

    /* renamed from: b */
    public DataSetObserver f52493b;

    /* renamed from: c */
    public abstract void mo17373c(ViewGroup viewGroup, int i11, Object obj);

    /* renamed from: e */
    public void mo17374e(ViewGroup viewGroup) {
        m57581d(viewGroup);
    }

    /* renamed from: f */
    public abstract int mo17375f();

    /* renamed from: h */
    public abstract int mo17376h(Object obj);

    /* renamed from: i */
    public CharSequence m57582i(int i11) {
        return null;
    }

    /* renamed from: j */
    public float m57583j(int i11) {
        return 1.0f;
    }

    /* renamed from: k */
    public abstract Object mo17377k(ViewGroup viewGroup, int i11);

    /* renamed from: l */
    public abstract boolean mo17378l(View view, Object obj);

    /* renamed from: m */
    public void m57584m() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f52493b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f52492a.notifyChanged();
    }

    /* renamed from: n */
    public void m57585n(DataSetObserver dataSetObserver) {
        this.f52492a.registerObserver(dataSetObserver);
    }

    /* renamed from: p */
    public Parcelable m57587p() {
        return null;
    }

    /* renamed from: r */
    public void mo29588r(ViewGroup viewGroup, int i11, Object obj) {
        m57588q(viewGroup, i11, obj);
    }

    /* renamed from: s */
    public void m57589s(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f52493b = dataSetObserver;
        }
    }

    /* renamed from: u */
    public void mo17379u(ViewGroup viewGroup) {
        m57590t(viewGroup);
    }

    /* renamed from: v */
    public void m57591v(DataSetObserver dataSetObserver) {
        this.f52492a.unregisterObserver(dataSetObserver);
    }

    /* renamed from: d */
    public void m57581d(View view) {
    }

    /* renamed from: t */
    public void m57590t(View view) {
    }

    /* renamed from: o */
    public void m57586o(Parcelable parcelable, ClassLoader classLoader) {
    }

    /* renamed from: q */
    public void m57588q(View view, int i11, Object obj) {
    }
}
