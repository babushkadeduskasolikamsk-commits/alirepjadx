package com.twitter.sdk.android.core.models;

import com.google.gson.Gson;
import com.google.gson.InterfaceC12450p;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public class SafeListAdapter implements InterfaceC12450p {
    @Override // com.google.gson.InterfaceC12450p
    /* renamed from: c */
    public TypeAdapter mo21165c(Gson gson, final TypeToken typeToken) {
        final TypeAdapter typeAdapterM44589r = gson.m44589r(this, typeToken);
        return new TypeAdapter() { // from class: com.twitter.sdk.android.core.models.SafeListAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: c */
            public Object mo21166c(JsonReader jsonReader) {
                Object objMo21166c = typeAdapterM44589r.mo21166c(jsonReader);
                return List.class.isAssignableFrom(typeToken.m44863d()) ? objMo21166c == null ? Collections.EMPTY_LIST : Collections.unmodifiableList((List) objMo21166c) : objMo21166c;
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public void mo21167e(JsonWriter jsonWriter, Object obj) {
                typeAdapterM44589r.mo21167e(jsonWriter, obj);
            }
        };
    }
}
