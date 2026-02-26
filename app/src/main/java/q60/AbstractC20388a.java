package q60;

import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: q60.a */
/* loaded from: classes4.dex */
public abstract class AbstractC20388a {

    /* renamed from: c */
    public static final a f60039c = new a(null);

    /* renamed from: a */
    public final String f60040a;

    /* renamed from: b */
    public final String f60041b;

    /* renamed from: q60.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: q60.a$b */
    public static final class b extends AbstractC20388a {

        /* renamed from: d */
        public final Throwable f60042d;

        /* renamed from: e */
        public final String f60043e;

        /* renamed from: f */
        public final Object f60044f;

        /* renamed from: g */
        public final JSONObject f60045g;

        public /* synthetic */ b(Throwable th2, String str, Object obj, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(th2, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : obj);
        }

        @Override // q60.AbstractC20388a
        /* renamed from: b */
        public Throwable mo65280b() {
            return this.f60042d;
        }

        /* renamed from: d */
        public Object m65282d() {
            return this.f60044f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f60042d, bVar.f60042d) && Intrinsics.areEqual(this.f60043e, bVar.f60043e) && Intrinsics.areEqual(this.f60044f, bVar.f60044f);
        }

        public int hashCode() {
            int iHashCode = this.f60042d.hashCode() * 31;
            String str = this.f60043e;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Object obj = this.f60044f;
            return iHashCode2 + (obj != null ? obj.hashCode() : 0);
        }

        public String toString() {
            return "Exception(exception=" + this.f60042d + ", details=" + this.f60043e + ", additional=" + this.f60044f + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public b(Throwable exception, String str, Object obj) throws JSONException {
            String message;
            Intrinsics.checkNotNullParameter(exception, "exception");
            if (str == null) {
                message = exception.getMessage();
                if (message == null) {
                    message = "<no details>";
                }
            } else {
                message = str;
            }
            super("Exception", message, null);
            this.f60042d = exception;
            this.f60043e = str;
            this.f60044f = obj;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, String.valueOf(System.currentTimeMillis()));
            jSONObject.put("exception_name", mo65280b().getClass().getCanonicalName());
            jSONObject.put("message", mo65280b().getMessage());
            jSONObject.put("payload", m65282d());
            this.f60045g = jSONObject;
        }
    }

    /* renamed from: q60.a$c */
    public static final class c extends AbstractC20388a {

        /* renamed from: d */
        public final String f60046d;

        /* renamed from: e */
        public final JSONObject f60047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String details) throws JSONException {
            super("Logic", details, null);
            Intrinsics.checkNotNullParameter(details, "details");
            this.f60046d = details;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, System.currentTimeMillis());
            this.f60047e = jSONObject;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && Intrinsics.areEqual(this.f60046d, ((c) obj).f60046d);
        }

        public int hashCode() {
            return this.f60046d.hashCode();
        }

        public String toString() {
            return "Logic(details=" + this.f60046d + ")";
        }
    }

    public /* synthetic */ AbstractC20388a(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    /* renamed from: a */
    public final String m65279a() {
        return this.f60040a;
    }

    /* renamed from: b */
    public Throwable mo65280b() {
        return null;
    }

    /* renamed from: c */
    public final String m65281c() {
        return this.f60041b;
    }

    public AbstractC20388a(String str, String str2) {
        this.f60040a = str;
        this.f60041b = str2;
    }
}
