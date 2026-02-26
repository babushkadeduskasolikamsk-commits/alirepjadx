package com.p130vk.api.sdk.utils;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.utils.b */
/* loaded from: classes3.dex */
public interface InterfaceC13365b {

    /* renamed from: a */
    public static final a f39805a = a.f39806a;

    /* renamed from: com.vk.api.sdk.utils.b$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f39806a = new a();

        /* renamed from: b */
        public static final InterfaceC13365b f39807b = new C23703a();

        /* renamed from: com.vk.api.sdk.utils.b$a$a, reason: collision with other inner class name */
        public static final class C23703a implements InterfaceC13365b {
            @Override // com.p130vk.api.sdk.utils.InterfaceC13365b
            /* renamed from: a */
            public void mo47777a(int i11, String methodName) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
            }

            @Override // com.p130vk.api.sdk.utils.InterfaceC13365b
            /* renamed from: b */
            public boolean mo47778b(String methodName) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                return false;
            }

            @Override // com.p130vk.api.sdk.utils.InterfaceC13365b
            /* renamed from: c */
            public int mo47779c() {
                return 0;
            }

            @Override // com.p130vk.api.sdk.utils.InterfaceC13365b
            public boolean isActive() {
                return false;
            }
        }

        /* renamed from: a */
        public final InterfaceC13365b m47780a() {
            return f39807b;
        }
    }

    /* renamed from: a */
    void mo47777a(int i11, String str);

    /* renamed from: b */
    boolean mo47778b(String str);

    /* renamed from: c */
    int mo47779c();

    boolean isActive();
}
