package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.support.v4.media.AbstractC0272a;
import android.util.LongSparseArray;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.camera.extensions.internal.sessionprocessor.c */
/* loaded from: classes3.dex */
public class C1215c {

    /* renamed from: a */
    public final Object f4146a = new Object();

    /* renamed from: b */
    public final LongSparseArray f4147b = new LongSparseArray();

    /* renamed from: c */
    public Map f4148c = new HashMap();

    /* renamed from: d */
    public final LongSparseArray f4149d = new LongSparseArray();

    /* renamed from: e */
    public a f4150e;

    /* renamed from: androidx.camera.extensions.internal.sessionprocessor.c$a */
    public interface a {
    }

    /* renamed from: a */
    public final void m4743a(LongSparseArray longSparseArray, long j11, Object obj) {
        List arrayList = (List) longSparseArray.get(j11);
        if (arrayList == null) {
            arrayList = new ArrayList();
            longSparseArray.put(j11, arrayList);
        }
        arrayList.add(obj);
    }

    /* renamed from: b */
    public void m4744b(TotalCaptureResult totalCaptureResult) {
        m4745c(totalCaptureResult, 0);
    }

    /* renamed from: c */
    public void m4745c(TotalCaptureResult totalCaptureResult, int i11) {
        synchronized (this.f4146a) {
            try {
                long jM4748f = m4748f(totalCaptureResult);
                if (jM4748f == -1) {
                    return;
                }
                m4743a(this.f4147b, jM4748f, totalCaptureResult);
                this.f4148c.put(totalCaptureResult, Integer.valueOf(i11));
                m4750h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public void m4746d() {
        synchronized (this.f4146a) {
            try {
                this.f4147b.clear();
                for (int i11 = 0; i11 < this.f4149d.size(); i11++) {
                    Iterator it = ((List) this.f4149d.get(this.f4149d.keyAt(i11))).iterator();
                    if (it.hasNext()) {
                        AbstractC0272a.m854a(it.next());
                        throw null;
                    }
                }
                this.f4149d.clear();
                this.f4148c.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m4747e() {
        synchronized (this.f4146a) {
            this.f4150e = null;
        }
    }

    /* renamed from: f */
    public final long m4748f(TotalCaptureResult totalCaptureResult) {
        Long l11 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l11 != null) {
            return l11.longValue();
        }
        return -1L;
    }

    /* renamed from: g */
    public void m4749g(InterfaceC1216d interfaceC1216d) {
        synchronized (this.f4146a) {
            m4743a(this.f4149d, interfaceC1216d.get().getTimestamp(), interfaceC1216d);
        }
        m4750h();
    }

    /* renamed from: h */
    public final void m4750h() {
        synchronized (this.f4146a) {
            try {
                int size = this.f4147b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    List list = (List) this.f4147b.valueAt(size);
                    if (!list.isEmpty()) {
                        TotalCaptureResult totalCaptureResult = (TotalCaptureResult) list.get(0);
                        long jM4748f = m4748f(totalCaptureResult);
                        AbstractC1614i.m7170i(jM4748f == this.f4147b.keyAt(size));
                        List list2 = (List) this.f4149d.get(jM4748f);
                        if (list2 != null && !list2.isEmpty()) {
                            AbstractC0272a.m854a(list2.get(0));
                            m4751i(this.f4149d, jM4748f, null);
                            list.remove(totalCaptureResult);
                            if (list.isEmpty()) {
                                this.f4147b.removeAt(size);
                            }
                        }
                    }
                    size--;
                }
                m4752j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final void m4751i(LongSparseArray longSparseArray, long j11, Object obj) {
        List list = (List) longSparseArray.get(j11);
        if (list != null) {
            list.remove(obj);
            if (list.isEmpty()) {
                longSparseArray.remove(j11);
            }
        }
    }

    /* renamed from: j */
    public final void m4752j() {
        synchronized (this.f4146a) {
            try {
                if (this.f4149d.size() != 0 && this.f4147b.size() != 0) {
                    long jKeyAt = this.f4149d.keyAt(0);
                    Long lValueOf = Long.valueOf(jKeyAt);
                    long jKeyAt2 = this.f4147b.keyAt(0);
                    AbstractC1614i.m7162a(!Long.valueOf(jKeyAt2).equals(lValueOf));
                    if (jKeyAt2 > jKeyAt) {
                        for (int size = this.f4149d.size() - 1; size >= 0; size--) {
                            if (this.f4149d.keyAt(size) < jKeyAt2) {
                                Iterator it = ((List) this.f4149d.valueAt(size)).iterator();
                                if (it.hasNext()) {
                                    AbstractC0272a.m854a(it.next());
                                    throw null;
                                }
                                this.f4149d.removeAt(size);
                            }
                        }
                    } else {
                        for (int size2 = this.f4147b.size() - 1; size2 >= 0; size2--) {
                            if (this.f4147b.keyAt(size2) < jKeyAt) {
                                this.f4147b.removeAt(size2);
                            }
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: k */
    public void m4753k(a aVar) {
        synchronized (this.f4146a) {
            this.f4150e = aVar;
        }
    }
}
