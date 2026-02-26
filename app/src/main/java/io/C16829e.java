package io;

import android.database.Cursor;
import android.provider.ContactsContract;
import com.aliexpress.aer.webview.domain.entity.Contact;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.p369io.CloseableKt;
import p194eo.InterfaceC14278c;

/* renamed from: io.e */
/* loaded from: classes4.dex */
public final class C16829e {
    /* renamed from: a */
    public final InterfaceC14278c m55701a() {
        Cursor cursorQuery = AbstractC8160a.m30717b().getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, new String[]{"contact_id", "display_name", "data1"}, "has_phone_number = 1", null, "display_name ASC");
        if (cursorQuery == null) {
            return InterfaceC14278c.a.f42186a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            int columnIndex = cursorQuery.getColumnIndex("contact_id");
            int columnIndex2 = cursorQuery.getColumnIndex("display_name");
            int columnIndex3 = cursorQuery.getColumnIndex("data1");
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex);
                String string2 = cursorQuery.getString(columnIndex2);
                String str = "";
                if (string2 == null) {
                    string2 = "";
                }
                String string3 = cursorQuery.getString(columnIndex3);
                if (string3 != null) {
                    str = string3;
                }
                Object contact = linkedHashMap.get(string);
                if (contact == null) {
                    Intrinsics.checkNotNull(string);
                    contact = new Contact(string, string2, new ArrayList());
                    linkedHashMap.put(string, contact);
                }
                Contact contact2 = (Contact) contact;
                if (!contact2.getPhones().contains(str)) {
                    List<String> phones = contact2.getPhones();
                    Intrinsics.checkNotNull(phones, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                    TypeIntrinsics.asMutableList(phones).add(str);
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorQuery, null);
            return new InterfaceC14278c.c(CollectionsKt.toList(linkedHashMap.values()));
        } finally {
        }
    }
}
