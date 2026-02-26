package com.aliexpress.aer.adultSettings.localStorage;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.adultSettings.localStorage.b */
/* loaded from: classes.dex */
public final class C4578b implements InterfaceC4577a {

    /* renamed from: a */
    public final SharedPreferences f16648a;

    public C4578b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("SearchPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f16648a = sharedPreferences;
    }

    @Override // com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a
    /* renamed from: a */
    public LocalUserAdultInfo mo19173a() {
        String string;
        SharedPreferences sharedPreferences = this.f16648a;
        Boolean booleanStrictOrNull = (!sharedPreferences.contains("allowedForbiddenContent") || (string = sharedPreferences.getString("allowedForbiddenContent", null)) == null) ? null : StringsKt.toBooleanStrictOrNull(string);
        Long lValueOf = Long.valueOf(sharedPreferences.getLong("lastStatusSetTimeInMillis", -1L));
        return new LocalUserAdultInfo(LocalUserAdultInfo.Status.INSTANCE.m19172a(booleanStrictOrNull), lValueOf.longValue() != -1 ? lValueOf : null);
    }

    @Override // com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a
    /* renamed from: b */
    public void mo19174b(LocalUserAdultInfo.Status adultInfoStatus) {
        Intrinsics.checkNotNullParameter(adultInfoStatus, "adultInfoStatus");
        SharedPreferences.Editor editorEdit = this.f16648a.edit();
        if (adultInfoStatus == LocalUserAdultInfo.Status.UNKNOWN) {
            editorEdit.remove("allowedForbiddenContent");
        } else {
            editorEdit.putString("allowedForbiddenContent", String.valueOf(adultInfoStatus.toNullableBoolean()));
        }
        editorEdit.putLong("lastStatusSetTimeInMillis", Calendar.getInstance().getTimeInMillis());
        editorEdit.apply();
    }
}
