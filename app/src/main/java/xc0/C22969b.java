package xc0;

import com.adjust.sdk.Constants;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import okio.C19781e;
import retrofit2.InterfaceC20786g;

/* renamed from: xc0.b */
/* loaded from: classes6.dex */
public final class C22969b implements InterfaceC20786g {

    /* renamed from: c */
    public static final C19767v f68160c = C19767v.m63547e("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f68161d = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final Gson f68162a;

    /* renamed from: b */
    public final TypeAdapter f68163b;

    public C22969b(Gson gson, TypeAdapter typeAdapter) {
        this.f68162a = gson;
        this.f68163b = typeAdapter;
    }

    @Override // retrofit2.InterfaceC20786g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC19771z mo66516a(Object obj) throws IOException {
        C19781e c19781e = new C19781e();
        JsonWriter jsonWriterM44591u = this.f68162a.m44591u(new OutputStreamWriter(c19781e.mo63805Z1(), f68161d));
        this.f68163b.mo21167e(jsonWriterM44591u, obj);
        jsonWriterM44591u.close();
        return AbstractC19771z.create(f68160c, c19781e.m63785I());
    }
}
