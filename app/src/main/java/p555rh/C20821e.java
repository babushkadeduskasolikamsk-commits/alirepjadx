package p555rh;

import com.aliexpress.aer.core.network.model.request.parts.DataType;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;
import okhttp3.C19728r;
import okhttp3.C19767v;
import okhttp3.C19768w;
import p519qh.AbstractC20480c;
import p744xg.InterfaceC22985a;

/* renamed from: rh.e */
/* loaded from: classes.dex */
public final class C20821e {

    /* renamed from: a */
    public final InterfaceC22985a f61585a;

    public C20821e(InterfaceC22985a dataSerializer) {
        Intrinsics.checkNotNullParameter(dataSerializer, "dataSerializer");
        this.f61585a = dataSerializer;
    }

    /* renamed from: a */
    public final C19728r m66673a(DataType.Form form) {
        Intrinsics.checkNotNullParameter(form, "<this>");
        C19728r.a aVar = new C19728r.a(null, 1, 0 == true ? 1 : 0);
        for (Map.Entry<?, ?> entry : form.getBody().entrySet()) {
            aVar.m63258a(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
        }
        return aVar.m63260c();
    }

    /* renamed from: b */
    public final C19768w m66674b(DataType.MultipartForm multipartForm) {
        Intrinsics.checkNotNullParameter(multipartForm, "<this>");
        C19768w.a aVar = new C19768w.a(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        C19767v.a aVar2 = C19767v.f58299g;
        C19768w.a aVarM63561f = aVar.m63561f(aVar2.m63552a(multipartForm.getMimeType()));
        String path = multipartForm.getFile().getPath();
        AbstractC19771z.a aVar3 = AbstractC19771z.Companion;
        File file = multipartForm.getFile();
        String strM65481a = AbstractC20480c.m65481a(multipartForm.getFile());
        return aVarM63561f.m63557b("file", path, aVar3.m63683a(file, strM65481a != null ? aVar2.m63553b(strM65481a) : null)).m63560e();
    }

    /* renamed from: c */
    public final AbstractC19771z m66675c(DataType.File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return AbstractC19771z.Companion.m63683a(file.getFile(), C19767v.f58299g.m63553b(file.getMimeType()));
    }

    /* renamed from: d */
    public final AbstractC19771z m66676d(DataType.Json json) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        String strMo51004a = this.f61585a.mo51004a(json.getBody());
        if (strMo51004a != null) {
            return AbstractC19771z.Companion.m63684b(strMo51004a, C19767v.f58299g.m63552a(json.getMimeType()));
        }
        return null;
    }

    /* renamed from: e */
    public final AbstractC19771z m66677e(DataType.Plain plain) {
        Intrinsics.checkNotNullParameter(plain, "<this>");
        return AbstractC19771z.Companion.m63684b(plain.getBody().toString(), C19767v.f58299g.m63552a(plain.getMimeType()));
    }
}
