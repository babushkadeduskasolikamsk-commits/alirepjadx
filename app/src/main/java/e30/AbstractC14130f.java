package e30;

import com.google.crypto.tink.C11781c;
import com.google.crypto.tink.proto.KeyStatusType;
import h30.C15031c;
import h30.InterfaceC15030b;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;
import x20.C22887j;

/* renamed from: e30.f */
/* loaded from: classes.dex */
public abstract class AbstractC14130f {

    /* renamed from: a */
    public static final InterfaceC15030b.a f41793a = new b(null);

    /* renamed from: e30.f$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41794a;

        static {
            int[] iArr = new int[KeyStatusType.values().length];
            f41794a = iArr;
            try {
                iArr[KeyStatusType.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41794a[KeyStatusType.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41794a[KeyStatusType.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: e30.f$b */
    public static class b implements InterfaceC15030b.a {
        public b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // h30.InterfaceC15030b.a
        /* renamed from: b */
        public void mo50020b() {
        }

        @Override // h30.InterfaceC15030b.a
        /* renamed from: a */
        public void mo50019a(int i11, long j11) {
        }
    }

    /* renamed from: a */
    public static C15031c m50017a(C11781c c11781c) {
        C15031c.b bVarM52512a = C15031c.m52512a();
        bVarM52512a.m52516d(c11781c.m41962d());
        Iterator it = c11781c.m41961c().iterator();
        while (it.hasNext()) {
            for (C11781c.c cVar : (List) it.next()) {
                bVarM52512a.m52513a(m50018b(cVar.m41979g()), cVar.m41975c(), cVar.m41977e());
            }
        }
        if (c11781c.m41963e() != null) {
            bVarM52512a.m52517e(c11781c.m41963e().m41975c());
        }
        try {
            return bVarM52512a.m52514b();
        } catch (GeneralSecurityException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: b */
    public static C22887j m50018b(KeyStatusType keyStatusType) {
        int i11 = a.f41794a[keyStatusType.ordinal()];
        if (i11 == 1) {
            return C22887j.f67801b;
        }
        if (i11 == 2) {
            return C22887j.f67802c;
        }
        if (i11 == 3) {
            return C22887j.f67803d;
        }
        throw new IllegalStateException("Unknown key status");
    }
}
