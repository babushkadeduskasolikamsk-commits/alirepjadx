package com.aliexpress.aer.module.reviews.gallery.data.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.module.reviews.gallery.data.repository.b */
/* loaded from: classes4.dex */
public interface InterfaceC7057b {

    /* renamed from: a */
    public static final a f22220a = a.f22221a;

    /* renamed from: com.aliexpress.aer.module.reviews.gallery.data.repository.b$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f22221a = new a();

        /* renamed from: a */
        public final InterfaceC7057b m26927a(long j11, long j12, int i11, ClientCompat client) {
            Intrinsics.checkNotNullParameter(client, "client");
            return new LoadMediaRepositoryImpl(j11, j12, i11, client);
        }
    }

    /* renamed from: a */
    Object mo26923a(int i11, Continuation continuation);

    /* renamed from: b */
    Object mo26924b(Set set, Continuation continuation);
}
