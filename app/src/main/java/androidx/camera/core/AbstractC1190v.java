package androidx.camera.core;

import androidx.camera.core.impl.InterfaceC1048k0;
import androidx.camera.core.impl.InterfaceC1056m0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: androidx.camera.core.v */
/* loaded from: classes3.dex */
public abstract class AbstractC1190v {

    /* renamed from: androidx.camera.core.v$a */
    public static final class a implements InterfaceC1048k0 {

        /* renamed from: a */
        public final List f4126a;

        public a(List list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f4126a = Collections.unmodifiableList(new ArrayList(list));
        }

        @Override // androidx.camera.core.impl.InterfaceC1048k0
        /* renamed from: a */
        public List mo4158a() {
            return this.f4126a;
        }
    }

    /* renamed from: a */
    public static InterfaceC1048k0 m4722a(InterfaceC1056m0... interfaceC1056m0Arr) {
        return new a(Arrays.asList(interfaceC1056m0Arr));
    }

    /* renamed from: b */
    public static InterfaceC1048k0 m4723b() {
        return m4722a(new InterfaceC1056m0.a());
    }
}
