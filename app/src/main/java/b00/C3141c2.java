package b00;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: b00.c2 */
/* loaded from: classes5.dex */
public final class C3141c2 {

    /* renamed from: c */
    public static final Status f11382c = new Status(8, "The connection to Google Play services was lost");

    /* renamed from: a */
    public final Set f11383a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* renamed from: b */
    public final C3136b2 f11384b = new C3136b2(this);

    /* renamed from: a */
    public final void m14620a(BasePendingResult basePendingResult) {
        this.f11383a.add(basePendingResult);
        basePendingResult.m34081o(this.f11384b);
    }

    /* renamed from: b */
    public final void m14621b() {
        Set set = this.f11383a;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) set.toArray(new BasePendingResult[0])) {
            basePendingResult.m34081o(null);
            if (basePendingResult.m34079l()) {
                set.remove(basePendingResult);
            }
        }
    }
}
