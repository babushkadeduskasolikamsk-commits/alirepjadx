package com.google.gson.internal.bind;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12449o;
import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NumberTypeAdapter extends TypeAdapter {

    /* renamed from: b */
    public static final InterfaceC12450p f37251b = m44714g(ToNumberPolicy.LAZILY_PARSED_NUMBER);

    /* renamed from: a */
    public final InterfaceC12449o f37252a;

    /* renamed from: com.google.gson.internal.bind.NumberTypeAdapter$a */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class C12387a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37254a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            f37254a = iArr;
            try {
                iArr[JsonToken.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37254a[JsonToken.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37254a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public NumberTypeAdapter(InterfaceC12449o interfaceC12449o) {
        this.f37252a = interfaceC12449o;
    }

    /* renamed from: f */
    public static InterfaceC12450p m44713f(InterfaceC12449o interfaceC12449o) {
        return interfaceC12449o == ToNumberPolicy.LAZILY_PARSED_NUMBER ? f37251b : m44714g(interfaceC12449o);
    }

    /* renamed from: g */
    public static InterfaceC12450p m44714g(InterfaceC12449o interfaceC12449o) {
        return new InterfaceC12450p() { // from class: com.google.gson.internal.bind.NumberTypeAdapter.1
            @Override // com.google.gson.InterfaceC12450p
            /* renamed from: c */
            public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
                if (typeToken.m44863d() == Number.class) {
                    return NumberTypeAdapter.this;
                }
                return null;
            }
        };
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Number mo21166c(JsonReader jsonReader) throws IOException {
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i11 = C12387a.f37254a[jsonTokenPeek.ordinal()];
        if (i11 == 1) {
            jsonReader.nextNull();
            return null;
        }
        if (i11 == 2 || i11 == 3) {
            return this.f37252a.readNumber(jsonReader);
        }
        throw new JsonSyntaxException("Expecting number, got: " + jsonTokenPeek + "; at path " + jsonReader.getPath());
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void mo21167e(JsonWriter jsonWriter, Number number) throws IOException {
        jsonWriter.value(number);
    }
}
