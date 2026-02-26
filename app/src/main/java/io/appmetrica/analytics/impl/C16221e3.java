package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.BiConsumer;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.e3 */
/* loaded from: classes6.dex */
public final class C16221e3 implements BiConsumer {

    /* renamed from: a */
    public final /* synthetic */ C16246f3 f47556a;

    public C16221e3(C16246f3 c16246f3) {
        this.f47556a = c16246f3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.BiConsumer
    public final void consume(Object obj, Object obj2) {
        Intent intent = (Intent) obj2;
        synchronized (this.f47556a) {
            try {
                C16246f3 c16246f3 = this.f47556a;
                c16246f3.f47642b = intent;
                Iterator it = c16246f3.f47641a.iterator();
                while (it.hasNext()) {
                    ((Consumer) it.next()).consume(intent);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
