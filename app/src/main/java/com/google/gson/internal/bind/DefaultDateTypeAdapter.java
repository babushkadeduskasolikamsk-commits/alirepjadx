package com.google.gson.internal.bind;

import com.google.gson.InterfaceC12450p;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.AbstractC12432c;
import com.google.gson.internal.AbstractC12435f;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import m50.AbstractC19040a;
import p315j$.util.Objects;

/* loaded from: classes5.dex */
public final class DefaultDateTypeAdapter<T extends Date> extends TypeAdapter {

    /* renamed from: a */
    public final AbstractC12385b f37240a;

    /* renamed from: b */
    public final List f37241b;

    /* renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC12385b {

        /* renamed from: b */
        public static final AbstractC12385b f37242b = new a(Date.class);

        /* renamed from: a */
        public final Class f37243a;

        /* renamed from: com.google.gson.internal.bind.DefaultDateTypeAdapter$b$a */
        public class a extends AbstractC12385b {
            public a(Class cls) {
                super(cls);
            }

            @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC12385b
            /* renamed from: d */
            public Date mo44707d(Date date) {
                return date;
            }
        }

        public AbstractC12385b(Class cls) {
            this.f37243a = cls;
        }

        /* renamed from: a */
        public final InterfaceC12450p m44704a(int i11, int i12) {
            return m44706c(new DefaultDateTypeAdapter(this, i11, i12));
        }

        /* renamed from: b */
        public final InterfaceC12450p m44705b(String str) {
            return m44706c(new DefaultDateTypeAdapter(this, str));
        }

        /* renamed from: c */
        public final InterfaceC12450p m44706c(DefaultDateTypeAdapter defaultDateTypeAdapter) {
            return TypeAdapters.m44742b(this.f37243a, defaultDateTypeAdapter);
        }

        /* renamed from: d */
        public abstract Date mo44707d(Date date);
    }

    /* renamed from: f */
    private Date m44701f(JsonReader jsonReader) throws IOException {
        String strNextString = jsonReader.nextString();
        synchronized (this.f37241b) {
            try {
                Iterator it = this.f37241b.iterator();
                while (it.hasNext()) {
                    try {
                        return ((DateFormat) it.next()).parse(strNextString);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return AbstractC19040a.m61047c(strNextString, new ParsePosition(0));
                } catch (ParseException e11) {
                    throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as Date; at path " + jsonReader.getPreviousPath(), e11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Date mo21166c(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return this.f37240a.mo44707d(m44701f(jsonReader));
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo21167e(JsonWriter jsonWriter, Date date) throws IOException {
        String str;
        if (date == null) {
            jsonWriter.nullValue();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f37241b.get(0);
        synchronized (this.f37241b) {
            str = dateFormat.format(date);
        }
        jsonWriter.value(str);
    }

    public String toString() {
        DateFormat dateFormat = (DateFormat) this.f37241b.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }

    public DefaultDateTypeAdapter(AbstractC12385b abstractC12385b, String str) {
        ArrayList arrayList = new ArrayList();
        this.f37241b = arrayList;
        Objects.requireNonNull(abstractC12385b);
        this.f37240a = abstractC12385b;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (Locale.getDefault().equals(locale)) {
            return;
        }
        arrayList.add(new SimpleDateFormat(str));
    }

    public DefaultDateTypeAdapter(AbstractC12385b abstractC12385b, int i11, int i12) {
        ArrayList arrayList = new ArrayList();
        this.f37241b = arrayList;
        Objects.requireNonNull(abstractC12385b);
        this.f37240a = abstractC12385b;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i11, i12, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i11, i12));
        }
        if (AbstractC12432c.m44820d()) {
            arrayList.add(AbstractC12435f.m44824c(i11, i12));
        }
    }
}
