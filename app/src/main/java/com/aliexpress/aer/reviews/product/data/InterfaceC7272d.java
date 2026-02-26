package com.aliexpress.aer.reviews.product.data;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl;
import com.aliexpress.aer.reviews.product.data.plain.PublishRepositoryImpl;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.reviews.product.data.d */
/* loaded from: classes4.dex */
public interface InterfaceC7272d {

    /* renamed from: a */
    public static final a f22756a = a.f22757a;

    /* renamed from: com.aliexpress.aer.reviews.product.data.d$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f22757a = new a();

        /* renamed from: a */
        public final InterfaceC7272d m27627a(ClientCompat client, boolean z11) {
            Intrinsics.checkNotNullParameter(client, "client");
            return z11 ? new PublishAdditionalReviewRepositoryImpl(client) : new PublishRepositoryImpl(client);
        }
    }

    /* renamed from: a */
    Object mo27625a(C7274f c7274f, Continuation continuation);
}
