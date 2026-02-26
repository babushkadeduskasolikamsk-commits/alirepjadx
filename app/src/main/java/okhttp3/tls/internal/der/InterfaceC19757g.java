package okhttp3.tls.internal.der;

import com.alibaba.wireless.security.SecExceptionCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.BasicDerAdapter;
import okio.ByteString;
import okio.C19781e;

/* renamed from: okhttp3.tls.internal.der.g */
/* loaded from: classes6.dex */
public interface InterfaceC19757g {

    /* renamed from: okhttp3.tls.internal.der.g$a */
    public static final class a {

        /* renamed from: okhttp3.tls.internal.der.g$a$a, reason: collision with other inner class name */
        public static final class C23802a implements BasicDerAdapter.InterfaceC19749a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC19757g f58255a;

            public C23802a(InterfaceC19757g interfaceC19757g) {
                this.f58255a = interfaceC19757g;
            }

            @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public List mo63402a(C19759i reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                ArrayList arrayList = new ArrayList();
                while (reader.m63494l()) {
                    arrayList.add(this.f58255a.mo63397c(reader));
                }
                return arrayList;
            }

            @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo63403b(C19760j writer, List value) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                Intrinsics.checkNotNullParameter(value, "value");
                Iterator it = value.iterator();
                while (it.hasNext()) {
                    this.f58255a.mo63395a(writer, it.next());
                }
            }
        }

        /* renamed from: okhttp3.tls.internal.der.g$a$b */
        public static final class b implements BasicDerAdapter.InterfaceC19749a {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC19757g f58256a;

            /* renamed from: b */
            public final /* synthetic */ Boolean f58257b;

            public b(InterfaceC19757g interfaceC19757g, Boolean bool) {
                this.f58256a = interfaceC19757g;
                this.f58257b = bool;
            }

            @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
            /* renamed from: a */
            public Object mo63402a(C19759i reader) {
                Intrinsics.checkNotNullParameter(reader, "reader");
                return this.f58256a.mo63397c(reader);
            }

            @Override // okhttp3.tls.internal.der.BasicDerAdapter.InterfaceC19749a
            /* renamed from: b */
            public void mo63403b(C19760j writer, Object obj) {
                Intrinsics.checkNotNullParameter(writer, "writer");
                this.f58256a.mo63395a(writer, obj);
                Boolean bool = this.f58257b;
                if (bool != null) {
                    writer.m63510b(bool.booleanValue());
                }
            }
        }

        /* renamed from: a */
        public static BasicDerAdapter m63469a(InterfaceC19757g interfaceC19757g, String name, int i11, long j11) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new BasicDerAdapter(name, i11, j11, new C23802a(interfaceC19757g), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        }

        /* renamed from: b */
        public static /* synthetic */ BasicDerAdapter m63470b(InterfaceC19757g interfaceC19757g, String str, int i11, long j11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: asSequenceOf");
            }
            if ((i12 & 1) != 0) {
                str = "SEQUENCE OF";
            }
            if ((i12 & 2) != 0) {
                i11 = 0;
            }
            if ((i12 & 4) != 0) {
                j11 = 16;
            }
            return interfaceC19757g.mo63399e(str, i11, j11);
        }

        /* renamed from: c */
        public static BasicDerAdapter m63471c(InterfaceC19757g interfaceC19757g) {
            return interfaceC19757g.mo63399e("SET OF", 0, 17L);
        }

        /* renamed from: d */
        public static Object m63472d(InterfaceC19757g interfaceC19757g, ByteString byteString) {
            Intrinsics.checkNotNullParameter(byteString, "byteString");
            return interfaceC19757g.mo63397c(new C19759i(new C19781e().mo63792M1(byteString)));
        }

        /* renamed from: e */
        public static ByteString m63473e(InterfaceC19757g interfaceC19757g, Object obj) {
            C19781e c19781e = new C19781e();
            interfaceC19757g.mo63395a(new C19760j(c19781e), obj);
            return c19781e.m63785I();
        }

        /* renamed from: f */
        public static BasicDerAdapter m63474f(InterfaceC19757g interfaceC19757g, int i11, long j11, Boolean bool) {
            return new BasicDerAdapter("EXPLICIT", i11, j11, new b(interfaceC19757g, bool), false, null, false, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, null);
        }

        /* renamed from: g */
        public static /* synthetic */ BasicDerAdapter m63475g(InterfaceC19757g interfaceC19757g, int i11, long j11, Boolean bool, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withExplicitBox");
            }
            if ((i12 & 1) != 0) {
                i11 = 128;
            }
            if ((i12 & 4) != 0) {
                bool = null;
            }
            return interfaceC19757g.mo63398d(i11, j11, bool);
        }
    }

    /* renamed from: a */
    void mo63395a(C19760j c19760j, Object obj);

    /* renamed from: b */
    boolean mo63396b(C19758h c19758h);

    /* renamed from: c */
    Object mo63397c(C19759i c19759i);

    /* renamed from: d */
    BasicDerAdapter mo63398d(int i11, long j11, Boolean bool);

    /* renamed from: e */
    BasicDerAdapter mo63399e(String str, int i11, long j11);
}
