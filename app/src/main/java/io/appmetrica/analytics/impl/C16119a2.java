package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionState;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.a2 */
/* loaded from: classes6.dex */
public final class C16119a2 implements ProtobufConverter {

    /* renamed from: a */
    public final C15760L2 f47272a;

    public C16119a2() {
        this(new C15760L2());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16195d2 fromModel(@NonNull C16094Z1 c16094z1) {
        C16195d2 c16195d2 = new C16195d2();
        c16195d2.f47504a = new C16170c2[c16094z1.f47160a.size()];
        int i11 = 0;
        int i12 = 0;
        for (PermissionState permissionState : c16094z1.f47160a) {
            C16170c2[] c16170c2Arr = c16195d2.f47504a;
            C16170c2 c16170c2 = new C16170c2();
            c16170c2.f47409a = permissionState.name;
            c16170c2.f47410b = permissionState.granted;
            c16170c2Arr[i12] = c16170c2;
            i12++;
        }
        C15808N2 c15808n2 = c16094z1.f47161b;
        if (c15808n2 != null) {
            c16195d2.f47505b = this.f47272a.fromModel(c15808n2);
        }
        c16195d2.f47506c = new String[c16094z1.f47162c.size()];
        Iterator it = c16094z1.f47162c.iterator();
        while (it.hasNext()) {
            c16195d2.f47506c[i11] = (String) it.next();
            i11++;
        }
        return c16195d2;
    }

    public C16119a2(C15760L2 c15760l2) {
        this.f47272a = c15760l2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16094Z1 toModel(@NonNull C16195d2 c16195d2) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            C16170c2[] c16170c2Arr = c16195d2.f47504a;
            if (i12 >= c16170c2Arr.length) {
                break;
            }
            C16170c2 c16170c2 = c16170c2Arr[i12];
            arrayList.add(new PermissionState(c16170c2.f47409a, c16170c2.f47410b));
            i12++;
        }
        C16145b2 c16145b2 = c16195d2.f47505b;
        C15808N2 model = c16145b2 != null ? this.f47272a.toModel(c16145b2) : null;
        ArrayList arrayList2 = new ArrayList();
        while (true) {
            String[] strArr = c16195d2.f47506c;
            if (i11 < strArr.length) {
                arrayList2.add(strArr[i11]);
                i11++;
            } else {
                return new C16094Z1(arrayList, model, arrayList2);
            }
        }
    }
}
