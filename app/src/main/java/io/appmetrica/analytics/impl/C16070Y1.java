package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Y1 */
/* loaded from: classes6.dex */
public final class C16070Y1 implements InterfaceC16467o {

    /* renamed from: a */
    public final ArrayList f47120a;

    /* renamed from: b */
    public volatile C16750z7 f47121b;

    /* renamed from: c */
    public final C16517q f47122c;

    /* renamed from: d */
    public final ICommonExecutor f47123d;

    public C16070Y1(@NonNull ICommonExecutor iCommonExecutor) {
        this(C16647v4.m55487h().m55490b(), iCommonExecutor);
    }

    /* renamed from: a */
    public final void m54480a(@NonNull C16750z7 c16750z7) {
        ArrayList arrayListM54479a;
        synchronized (this) {
            this.f47121b = c16750z7;
            arrayListM54479a = m54479a();
        }
        Iterator it = arrayListM54479a.iterator();
        while (it.hasNext()) {
            ((InterfaceC16706xd) it.next()).consume(c16750z7);
        }
    }

    /* renamed from: b */
    public final void m54481b() {
        this.f47122c.m55244a(this, EnumC16442n.CREATED);
    }

    public C16070Y1(C16517q c16517q, ICommonExecutor iCommonExecutor) {
        this.f47120a = new ArrayList();
        this.f47121b = null;
        this.f47123d = iCommonExecutor;
        this.f47122c = c16517q;
    }

    /* renamed from: a */
    public final synchronized ArrayList m54479a() {
        ArrayList arrayList;
        arrayList = new ArrayList(this.f47120a);
        this.f47120a.clear();
        return arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16467o
    @MainThread
    /* renamed from: a */
    public final void mo53879a(@NonNull Activity activity, @NonNull EnumC16442n enumC16442n) {
        Intent intent = (Intent) SystemServiceUtils.accessSystemServiceSafely(activity, "getting intent", "activity", new C16022W1());
        String dataString = intent == null ? null : intent.getDataString();
        if (TextUtils.isEmpty(dataString)) {
            return;
        }
        C16046X1 c16046x1 = new C16046X1(dataString);
        synchronized (this) {
            try {
                C16750z7 c16750z7 = this.f47121b;
                if (c16750z7 == null) {
                    this.f47120a.add(c16046x1);
                } else {
                    this.f47123d.execute(new RunnableC15998V1(c16046x1, c16750z7));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
