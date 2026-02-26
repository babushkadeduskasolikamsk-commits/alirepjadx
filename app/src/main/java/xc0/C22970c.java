package xc0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import okhttp3.AbstractC19689b0;
import retrofit2.InterfaceC20786g;

/* renamed from: xc0.c */
/* loaded from: classes6.dex */
public final class C22970c implements InterfaceC20786g {

    /* renamed from: a */
    public final Gson f68164a;

    /* renamed from: b */
    public final TypeAdapter f68165b;

    public C22970c(Gson gson, TypeAdapter typeAdapter) {
        this.f68164a = gson;
        this.f68165b = typeAdapter;
    }

    @Override // retrofit2.InterfaceC20786g
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object mo66516a(AbstractC19689b0 abstractC19689b0) {
        JsonReader jsonReaderM44590t = this.f68164a.m44590t(abstractC19689b0.m62893c());
        try {
            Object objMo21166c = this.f68165b.mo21166c(jsonReaderM44590t);
            if (jsonReaderM44590t.peek() == JsonToken.END_DOCUMENT) {
                return objMo21166c;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            abstractC19689b0.close();
        }
    }
}
