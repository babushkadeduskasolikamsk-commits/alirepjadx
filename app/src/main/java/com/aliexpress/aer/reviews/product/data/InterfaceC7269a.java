package com.aliexpress.aer.reviews.product.data;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.product.data.additional.ConfigAdditionalRepositoryImpl;
import com.aliexpress.aer.reviews.product.data.plain.ConfigRepositoryImpl;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.product.data.a */
/* loaded from: classes4.dex */
public interface InterfaceC7269a {

    /* renamed from: a */
    public static final a f22752a = a.f22753a;

    /* renamed from: com.aliexpress.aer.reviews.product.data.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f22753a = new a();

        /* renamed from: a */
        public final InterfaceC7269a m27624a(ClientCompat client, boolean z11) {
            Intrinsics.checkNotNullParameter(client, "client");
            return z11 ? new ConfigAdditionalRepositoryImpl(client) : new ConfigRepositoryImpl(client);
        }
    }

    /* renamed from: a */
    Object mo27623a(long j11, Continuation continuation);
}
