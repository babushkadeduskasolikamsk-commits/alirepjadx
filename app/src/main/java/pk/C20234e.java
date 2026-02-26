package pk;

import android.view.View;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.InterfaceC1708v;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pk.e */
/* loaded from: classes4.dex */
public final class C20234e implements InterfaceC1708v {

    /* renamed from: b */
    public static final a f59521b = new a(null);

    /* renamed from: c */
    public static final String[] f59522c = {MimeType.TEXT};

    /* renamed from: a */
    public final Function1 f59523a;

    /* renamed from: pk.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String[] m64771a() {
            return C20234e.f59522c;
        }

        public a() {
        }
    }

    public C20234e(Function1 doInsteadOfPasting) {
        Intrinsics.checkNotNullParameter(doInsteadOfPasting, "doInsteadOfPasting");
        this.f59523a = doInsteadOfPasting;
    }

    @Override // androidx.core.view.InterfaceC1708v
    /* renamed from: a */
    public ContentInfoCompat mo7728a(View view, ContentInfoCompat payload) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.f59523a.invoke(payload.m7182b().getItemAt(0).getText().toString());
        return null;
    }
}
