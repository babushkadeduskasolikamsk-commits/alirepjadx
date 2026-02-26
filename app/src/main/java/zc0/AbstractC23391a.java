package zc0;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: zc0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC23391a {

    /* renamed from: a */
    public static final a f69690a = new a(null);

    /* renamed from: b */
    public static final Pattern f69691b = Pattern.compile("aliexpress\\.(\\w+)(?:/\\w)?/item/(?:.+)/([\\w-]+)(?:\\.html?)?");

    /* renamed from: c */
    public static final Pattern f69692c = Pattern.compile("aliexpress\\.(\\w+)(?:/\\w)?/item/([\\w-]+)(?:\\.html?)?");

    /* renamed from: d */
    public static final Pattern f69693d = Pattern.compile("aliexpress\\.(\\w+)(?:/\\w+)/item/([\\w-]+)(?:\\.html?)?");

    /* renamed from: zc0.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m74032a(String originalUrl) {
            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
            String strReplace$default = StringsKt.replace$default(originalUrl, WVUtils.URL_SEPARATOR, "/", false, 4, (Object) null);
            Matcher matcher = AbstractC23391a.f69691b.matcher(strReplace$default);
            if (matcher.find()) {
                return matcher.group(2);
            }
            Matcher matcher2 = AbstractC23391a.f69692c.matcher(strReplace$default);
            if (matcher2.find()) {
                return matcher2.group(2);
            }
            Matcher matcher3 = AbstractC23391a.f69693d.matcher(strReplace$default);
            if (matcher3.find()) {
                return matcher3.group(2);
            }
            return null;
        }

        /* renamed from: b */
        public final void m74033b(Intent intent) {
            Uri data;
            String string;
            String strM74032a;
            b bVarM74037a;
            String strM74034a;
            String strM74036c;
            Bundle extras;
            String string2 = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("productId");
            if (string2 != null && string2.length() != 0) {
                b bVarM74037a2 = b.f69694c.m74037a(string2);
                if (bVarM74037a2 != null && (strM74036c = bVarM74037a2.m74036c()) != null) {
                    intent.putExtra("sourceId", strM74036c);
                }
                if (bVarM74037a2 != null && (strM74034a = bVarM74037a2.m74034a()) != null) {
                    string2 = strM74034a;
                }
                intent.putExtra("compositeKey", string2);
                return;
            }
            if (intent == null || (data = intent.getData()) == null || (string = data.toString()) == null || (strM74032a = AbstractC23391a.f69690a.m74032a(string)) == null || (bVarM74037a = b.f69694c.m74037a(strM74032a)) == null) {
                return;
            }
            intent.putExtra("sourceId", bVarM74037a.m74036c());
            intent.putExtra("productId", bVarM74037a.m74035b());
            String strM74034a2 = bVarM74037a.m74034a();
            if (strM74034a2 == null) {
                strM74034a2 = bVarM74037a.m74035b();
            }
            intent.putExtra("compositeKey", strM74034a2);
        }

        public a() {
        }
    }

    /* renamed from: zc0.a$b */
    public static final class b {

        /* renamed from: c */
        public static final a f69694c = new a(null);

        /* renamed from: a */
        public final String f69695a;

        /* renamed from: b */
        public final String f69696b;

        /* renamed from: zc0.a$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final b m74037a(String compositeKeyRaw) {
                Intrinsics.checkNotNullParameter(compositeKeyRaw, "compositeKeyRaw");
                String str = null;
                byte b11 = 0;
                int i11 = 1;
                if (!StringsKt.contains$default((CharSequence) compositeKeyRaw, (CharSequence) "_", false, 2, (Object) null)) {
                    return new b(str, compositeKeyRaw, i11, b11 == true ? 1 : 0);
                }
                List listSplit$default = StringsKt.split$default((CharSequence) compositeKeyRaw, new String[]{"_"}, false, 0, 6, (Object) null);
                if (listSplit$default.size() > 1) {
                    return new b((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                }
                return null;
            }

            public a() {
            }
        }

        public b(String str, String productId) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            this.f69695a = str;
            this.f69696b = productId;
        }

        /* renamed from: a */
        public final String m74034a() {
            String str = this.f69695a;
            if (str == null || str.length() <= 0) {
                return null;
            }
            return this.f69695a + "_" + this.f69696b;
        }

        /* renamed from: b */
        public final String m74035b() {
            return this.f69696b;
        }

        /* renamed from: c */
        public final String m74036c() {
            return this.f69695a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f69695a, bVar.f69695a) && Intrinsics.areEqual(this.f69696b, bVar.f69696b);
        }

        public int hashCode() {
            String str = this.f69695a;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.f69696b.hashCode();
        }

        public String toString() {
            return "ComplexProductKey(sourceId=" + this.f69695a + ", productId=" + this.f69696b + ")";
        }

        public /* synthetic */ b(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, str2);
        }
    }

    /* renamed from: d */
    public static final void m74031d(Intent intent) {
        f69690a.m74033b(intent);
    }
}
