package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* renamed from: com.google.android.gms.dynamite.f */
/* loaded from: classes.dex */
public final class C8941f implements DynamiteModule.InterfaceC8935a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8935a
    /* renamed from: a */
    public final DynamiteModule.InterfaceC8935a.b mo34218a(Context context, String str, DynamiteModule.InterfaceC8935a.a aVar) {
        int iMo34219a;
        DynamiteModule.InterfaceC8935a.b bVar = new DynamiteModule.InterfaceC8935a.b();
        int iMo34220b = aVar.mo34220b(context, str);
        bVar.f28398a = iMo34220b;
        int i11 = 1;
        int i12 = 0;
        if (iMo34220b != 0) {
            iMo34219a = aVar.mo34219a(context, str, false);
            bVar.f28399b = iMo34219a;
        } else {
            iMo34219a = aVar.mo34219a(context, str, true);
            bVar.f28399b = iMo34219a;
        }
        int i13 = bVar.f28398a;
        if (i13 == 0) {
            if (iMo34219a == 0) {
                i11 = 0;
            }
            bVar.f28400c = i11;
            return bVar;
        }
        i12 = i13;
        if (i12 >= iMo34219a) {
            i11 = -1;
        }
        bVar.f28400c = i11;
        return bVar;
    }
}
