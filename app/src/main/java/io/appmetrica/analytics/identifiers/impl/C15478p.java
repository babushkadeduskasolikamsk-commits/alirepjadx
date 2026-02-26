package io.appmetrica.analytics.identifiers.impl;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.identifiers.impl.p */
/* loaded from: classes5.dex */
public final class C15478p extends Lambda implements Function1 {

    /* renamed from: a */
    public static final C15478p f45847a = new C15478p();

    public C15478p() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        IBinder iBinder = (IBinder) obj;
        int i11 = AbstractBinderC15482t.f45851a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.yandex.android.advid.service.YandexAdvIdInterface");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC15483u)) ? new C15481s(iBinder) : (InterfaceC15483u) iInterfaceQueryLocalInterface;
    }
}
