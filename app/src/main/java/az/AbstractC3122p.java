package az;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.Reader;

/* renamed from: az.p */
/* loaded from: classes.dex */
public abstract class AbstractC3122p {
    /* renamed from: a */
    public static AbstractC3122p m14554a(long j11) {
        return new C3115i(j11);
    }

    /* renamed from: b */
    public static AbstractC3122p m14555b(Reader reader) throws IOException {
        JsonReader jsonReader = new JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? m14554a(Long.parseLong(jsonReader.nextString())) : m14554a(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    /* renamed from: c */
    public abstract long mo14542c();
}
