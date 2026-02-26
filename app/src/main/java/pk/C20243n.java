package pk;

import android.view.View;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.InterfaceC1708v;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.n */
/* loaded from: classes4.dex */
public final class C20243n implements InterfaceC1708v {

    /* renamed from: b */
    public static final a f59541b = new a(null);

    /* renamed from: c */
    public static final String[] f59542c = {MimeType.TEXT};

    /* renamed from: a */
    public final Function1 f59543a;

    /* renamed from: pk.n$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String[] m64794a() {
            return C20243n.f59542c;
        }

        public a() {
        }
    }

    public C20243n(Function1 doOnPhonePasting) {
        Intrinsics.checkNotNullParameter(doOnPhonePasting, "doOnPhonePasting");
        this.f59543a = doOnPhonePasting;
    }

    @Override // androidx.core.view.InterfaceC1708v
    /* renamed from: a */
    public ContentInfoCompat mo7728a(View view, ContentInfoCompat payload) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload.m7184d() != 4) {
            String string = payload.m7182b().getItemAt(0).getText().toString();
            if (!AbstractC5775f.m23275b(string)) {
                this.f59543a.invoke(string);
                return null;
            }
        }
        return payload;
    }
}
