package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.regex.Pattern;

/* renamed from: io.appmetrica.analytics.impl.qi */
/* loaded from: classes6.dex */
public final class C16536qi implements InterfaceC16561ri {

    /* renamed from: a */
    public final Context f48407a;

    public C16536qi(@NonNull Context context) {
        this.f48407a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15904R3 invoke() {
        Cursor cursorQuery;
        String string;
        String string2;
        try {
            cursorQuery = this.f48407a.getContentResolver().query(Uri.parse("content://com.yandex.preinstallsatellite.appmetrica.provider/clids"), null, null, null, null);
            try {
            } catch (Throwable th2) {
                th = th2;
                try {
                    Pattern pattern = AbstractC15603Ei.f46066a;
                    Log.e("AppMetrica-Attribution", String.format("Error while getting satellite clids", new Object[0]), th);
                    return null;
                } finally {
                    AbstractC16391kn.m55070a(cursorQuery);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            Pattern pattern2 = AbstractC15603Ei.f46066a;
            String.format("No Satellite content provider found", new Object[0]);
            return null;
        }
        HashMap map = new HashMap();
        while (cursorQuery.moveToNext()) {
            try {
                string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_key"));
                string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("clid_value"));
            } catch (Throwable unused) {
            }
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                Object[] objArr = {string, string2};
                Pattern pattern3 = AbstractC15603Ei.f46066a;
                String.format("Invalid clid {%s : %s}", objArr);
            } else {
                map.put(string, string2);
            }
        }
        Pattern pattern4 = AbstractC15603Ei.f46066a;
        String.format("Clids from satellite: %s", map);
        return new C15904R3(map, EnumC15861P7.f46653d);
    }
}
