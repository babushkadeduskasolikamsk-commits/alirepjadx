package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes.dex */
class SqlTimestampTypeAdapter extends TypeAdapter {

    /* renamed from: b */
    public static final InterfaceC12450p f37401b = new InterfaceC12450p() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.InterfaceC12450p
        /* renamed from: c */
        public TypeAdapter mo21165c(Gson gson, TypeToken typeToken) {
            if (typeToken.m44863d() == Timestamp.class) {
                return new SqlTimestampTypeAdapter(gson.m44588q(Date.class));
            }
            return null;
        }
    };

    /* renamed from: a */
    public final TypeAdapter f37402a;

    @Override // com.google.gson.TypeAdapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Timestamp mo21166c(JsonReader jsonReader) {
        Date date = (Date) this.f37402a.mo21166c(jsonReader);
        if (date != null) {
            return new Timestamp(date.getTime());
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo21167e(JsonWriter jsonWriter, Timestamp timestamp) {
        this.f37402a.mo21167e(jsonWriter, timestamp);
    }

    public SqlTimestampTypeAdapter(TypeAdapter typeAdapter) {
        this.f37402a = typeAdapter;
    }
}
