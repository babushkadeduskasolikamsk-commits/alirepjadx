package p679vl;

import android.content.Context;
import com.aliexpress.aer.notifications.permission.data.repository.PermissionInfoCache;
import hm.C15181b;
import hm.InterfaceC15180a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p713wl.InterfaceC22781b;

/* renamed from: vl.l */
/* loaded from: classes4.dex */
public final class C22544l implements InterfaceC22533a {

    /* renamed from: a */
    public final Context f67017a;

    /* renamed from: b */
    public final Lazy f67018b;

    /* renamed from: c */
    public final Lazy f67019c;

    /* renamed from: d */
    public final Lazy f67020d;

    public C22544l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f67017a = context;
        this.f67018b = LazyKt.lazy(new Function0() { // from class: vl.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22544l.m71884e(this.f67015a);
            }
        });
        this.f67019c = LazyKt.lazy(new Function0() { // from class: vl.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22544l.m71885i(this.f67016a);
            }
        });
        this.f67020d = LazyKt.lazy(new Function0() { // from class: vl.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C22544l.m71883d();
            }
        });
    }

    /* renamed from: d */
    public static final C15181b m71883d() {
        return new C15181b();
    }

    /* renamed from: e */
    public static final PermissionInfoCache m71884e(C22544l c22544l) {
        return (PermissionInfoCache) PermissionInfoCache.f22512e.m49732a(c22544l.f67017a);
    }

    /* renamed from: i */
    public static final PermissionInfoCache m71885i(C22544l c22544l) {
        return c22544l.m71887g();
    }

    /* renamed from: f */
    public final InterfaceC15180a m71886f() {
        return (InterfaceC15180a) this.f67020d.getValue();
    }

    /* renamed from: g */
    public final PermissionInfoCache m71887g() {
        return (PermissionInfoCache) this.f67018b.getValue();
    }

    /* renamed from: h */
    public final InterfaceC22781b m71888h() {
        return (InterfaceC22781b) this.f67019c.getValue();
    }
}
