package b00;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.C1377a;
import com.google.android.gms.internal.common.HandlerC9125l;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.DesugarCollections;

/* renamed from: b00.a3 */
/* loaded from: classes5.dex */
public final class C3132a3 {

    /* renamed from: a */
    public final Map f11362a = DesugarCollections.synchronizedMap(new C1377a());

    /* renamed from: b */
    public int f11363b = 0;

    /* renamed from: c */
    public Bundle f11364c;

    /* renamed from: a */
    public final AbstractC3162i m14586a(String str, Class cls) {
        return (AbstractC3162i) cls.cast(this.f11362a.get(str));
    }

    /* renamed from: b */
    public final void m14587b(String str, AbstractC3162i abstractC3162i) {
        Map map = this.f11362a;
        if (map.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("LifecycleCallback with tag ");
            sb2.append(str);
            sb2.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb2.toString());
        }
        map.put(str, abstractC3162i);
        if (this.f11363b > 0) {
            new HandlerC9125l(Looper.getMainLooper()).post(new RunnableC3233z2(this, abstractC3162i, str));
        }
    }

    /* renamed from: c */
    public final void m14588c(Bundle bundle) {
        this.f11363b = 1;
        this.f11364c = bundle;
        for (Map.Entry entry : this.f11362a.entrySet()) {
            ((AbstractC3162i) entry.getValue()).mo14725f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    /* renamed from: d */
    public final void m14589d() {
        this.f11363b = 2;
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).mo14729j();
        }
    }

    /* renamed from: e */
    public final void m14590e() {
        this.f11363b = 3;
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).mo14727h();
        }
    }

    /* renamed from: f */
    public final void m14591f(int i11, int i12, Intent intent) {
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).mo14724e(i11, i12, intent);
        }
    }

    /* renamed from: g */
    public final void m14592g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f11362a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC3162i) entry.getValue()).mo14728i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    /* renamed from: h */
    public final void m14593h() {
        this.f11363b = 4;
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).mo14730k();
        }
    }

    /* renamed from: i */
    public final void m14594i() {
        this.f11363b = 5;
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).m14726g();
        }
    }

    /* renamed from: j */
    public final void m14595j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f11362a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3162i) it.next()).mo14722a(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* renamed from: k */
    public final /* synthetic */ int m14596k() {
        return this.f11363b;
    }

    /* renamed from: l */
    public final /* synthetic */ Bundle m14597l() {
        return this.f11364c;
    }
}
