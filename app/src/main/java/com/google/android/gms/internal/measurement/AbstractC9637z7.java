package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.measurement.z7 */
/* loaded from: classes5.dex */
public abstract class AbstractC9637z7 {

    /* renamed from: a */
    public static final Uri f29483a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b */
    public static final Uri f29484b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* renamed from: c */
    public static final Pattern f29485c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* renamed from: d */
    public static final Pattern f29486d = Pattern.compile("^(0|false|f|off|no|n)$", 2);
}
