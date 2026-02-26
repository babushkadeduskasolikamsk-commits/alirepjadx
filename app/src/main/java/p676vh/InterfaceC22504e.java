package p676vh;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vh.e */
/* loaded from: classes.dex */
public interface InterfaceC22504e {

    /* renamed from: vh.e$b */
    public static final class b implements InterfaceC22504e {

        /* renamed from: a */
        public final String f66833a;

        /* renamed from: b */
        public final InterfaceC22501b f66834b;

        public b(String key, InterfaceC22501b configDecoder) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(configDecoder, "configDecoder");
            this.f66833a = key;
            this.f66834b = configDecoder;
        }

        @Override // p676vh.InterfaceC22504e
        /* renamed from: a */
        public InterfaceC22501b mo71819a() {
            return this.f66834b;
        }

        @Override // p676vh.InterfaceC22504e
        public String getKey() {
            return this.f66833a;
        }
    }

    /* renamed from: a */
    InterfaceC22501b mo71819a();

    String getKey();

    /* renamed from: vh.e$a */
    public static final class a implements InterfaceC22504e {

        /* renamed from: a */
        public final String f66830a;

        /* renamed from: b */
        public final InterfaceC22505f f66831b;

        /* renamed from: c */
        public final InterfaceC22501b f66832c;

        public a(String key, InterfaceC22505f interfaceC22505f, InterfaceC22501b configDecoder) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(configDecoder, "configDecoder");
            this.f66830a = key;
            this.f66831b = interfaceC22505f;
            this.f66832c = configDecoder;
        }

        @Override // p676vh.InterfaceC22504e
        /* renamed from: a */
        public InterfaceC22501b mo71819a() {
            return this.f66832c;
        }

        /* renamed from: b */
        public final InterfaceC22505f m71820b() {
            return this.f66831b;
        }

        @Override // p676vh.InterfaceC22504e
        public String getKey() {
            return this.f66830a;
        }

        public /* synthetic */ a(String str, InterfaceC22505f interfaceC22505f, InterfaceC22501b interfaceC22501b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? null : interfaceC22505f, interfaceC22501b);
        }
    }
}
