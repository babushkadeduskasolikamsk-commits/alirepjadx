package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.ba */
/* loaded from: classes6.dex */
public final class C16153ba implements InterfaceC15669H9 {

    /* renamed from: a */
    public final C15618F8 f47387a = new C15618F8();

    @NotNull
    /* renamed from: a */
    public final C16126a9[] m54625a(@Nullable byte[] bArr) {
        int i11 = 0;
        if (bArr == null) {
            return new C16126a9[0];
        }
        Map<String, byte[]> model = this.f47387a.toModel(bArr);
        int size = model.size();
        C16126a9[] c16126a9Arr = new C16126a9[size];
        for (int i12 = 0; i12 < size; i12++) {
            c16126a9Arr[i12] = new C16126a9();
        }
        for (Object obj : model.entrySet()) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            C16126a9 c16126a9 = c16126a9Arr[i11];
            c16126a9.f47292a = ((String) entry.getKey()).getBytes(Charsets.UTF_8);
            c16126a9.f47293b = (byte[]) entry.getValue();
            i11 = i13;
        }
        return c16126a9Arr;
    }
}
