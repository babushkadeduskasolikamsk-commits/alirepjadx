package j60;

import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthToken;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j60.a */
/* loaded from: classes5.dex */
public interface InterfaceC17440a {

    /* renamed from: j60.a$a */
    public static final class a implements InterfaceC17440a {

        /* renamed from: a */
        public static final a f50453a = new a();
    }

    /* renamed from: j60.a$b */
    public static final class b implements InterfaceC17440a {

        /* renamed from: a */
        public final YandexAuthException f50454a;

        public b(YandexAuthException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.f50454a = exception;
        }

        /* renamed from: a */
        public final YandexAuthException m56977a() {
            return this.f50454a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.areEqual(this.f50454a, ((b) obj).f50454a);
        }

        public int hashCode() {
            return this.f50454a.hashCode();
        }

        public String toString() {
            return "Failure(exception=" + this.f50454a + ')';
        }
    }

    /* renamed from: j60.a$c */
    public static final class c implements InterfaceC17440a {

        /* renamed from: a */
        public final YandexAuthToken f50455a;

        public c(YandexAuthToken token) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.f50455a = token;
        }

        /* renamed from: a */
        public final YandexAuthToken m56978a() {
            return this.f50455a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f50455a, ((c) obj).f50455a);
        }

        public int hashCode() {
            return this.f50455a.hashCode();
        }

        public String toString() {
            return "Success(token=" + this.f50455a + ')';
        }
    }
}
