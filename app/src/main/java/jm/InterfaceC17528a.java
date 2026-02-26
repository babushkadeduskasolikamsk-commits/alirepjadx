package jm;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.notifications.permission.data.repository.NotificationsPermissionRepositoryImpl;
import kotlin.coroutines.Continuation;

/* renamed from: jm.a */
/* loaded from: classes.dex */
public interface InterfaceC17528a {

    /* renamed from: a */
    public static final a f50644a = a.f50645a;

    /* renamed from: jm.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f50645a = new a();

        /* renamed from: a */
        public final InterfaceC17528a m57262a() {
            return new NotificationsPermissionRepositoryImpl(C4603d.f16735t.m19291n());
        }
    }

    /* renamed from: a */
    Object mo27277a(Continuation continuation);
}
