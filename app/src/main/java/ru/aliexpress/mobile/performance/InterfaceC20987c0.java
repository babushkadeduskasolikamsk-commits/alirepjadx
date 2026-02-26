package ru.aliexpress.mobile.performance;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* renamed from: ru.aliexpress.mobile.performance.c0 */
/* loaded from: classes3.dex */
public interface InterfaceC20987c0 {

    /* renamed from: ru.aliexpress.mobile.performance.c0$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m67295a(InterfaceC20987c0 interfaceC20987c0, String str, String str2, List list, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementCounter");
            }
            if ((i12 & 2) != 0) {
                str2 = null;
            }
            if ((i12 & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((i12 & 8) != 0) {
                i11 = 1;
            }
            interfaceC20987c0.mo67294c(str, str2, list, i11);
        }

        /* renamed from: b */
        public static /* synthetic */ void m67296b(InterfaceC20987c0 interfaceC20987c0, String str, String str2, List list, double d11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record");
            }
            if ((i11 & 4) != 0) {
                list = CollectionsKt.emptyList();
            }
            interfaceC20987c0.mo67293b(str, str2, list, d11);
        }
    }

    /* renamed from: a */
    InterfaceC21017v mo67292a(String str, long j11);

    /* renamed from: b */
    void mo67293b(String str, String str2, List list, double d11);

    /* renamed from: c */
    void mo67294c(String str, String str2, List list, int i11);
}
