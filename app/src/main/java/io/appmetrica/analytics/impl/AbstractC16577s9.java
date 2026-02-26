package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.s9 */
/* loaded from: classes6.dex */
public abstract class AbstractC16577s9 {

    /* renamed from: a */
    public static final Set f48544a;

    /* renamed from: b */
    public static final EnumSet f48545b;

    /* renamed from: c */
    public static final EnumSet f48546c;

    /* renamed from: d */
    public static final EnumSet f48547d;

    /* renamed from: e */
    public static final EnumSet f48548e;

    /* renamed from: f */
    public static final EnumSet f48549f;

    /* renamed from: g */
    public static final EnumSet f48550g;

    /* renamed from: h */
    public static final List f48551h;

    /* renamed from: i */
    public static final List f48552i;

    static {
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE;
        f48544a = CollectionUtils.unmodifiableSetOf(5892, 5896, 5891, 5889, 5890, 5968);
        EnumC15935Sa enumC15935Sa2 = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        EnumC15935Sa enumC15935Sa3 = EnumC15935Sa.EVENT_TYPE_PURGE_BUFFER;
        EnumC15935Sa enumC15935Sa4 = EnumC15935Sa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF;
        EnumC15935Sa enumC15935Sa5 = EnumC15935Sa.EVENT_TYPE_SET_SESSION_EXTRA;
        f48545b = EnumSet.of(enumC15935Sa2, enumC15935Sa3, EnumC15935Sa.EVENT_TYPE_SEND_REFERRER, EnumC15935Sa.EVENT_TYPE_APP_ENVIRONMENT_UPDATED, EnumC15935Sa.EVENT_TYPE_APP_ENVIRONMENT_CLEARED, EnumC15935Sa.EVENT_TYPE_ACTIVATION, enumC15935Sa4, enumC15935Sa5);
        f48546c = EnumSet.of(EnumC15935Sa.EVENT_TYPE_UPDATE_FOREGROUND_TIME, enumC15935Sa);
        EnumC15935Sa enumC15935Sa6 = EnumC15935Sa.EVENT_TYPE_REGULAR;
        f48547d = EnumSet.of(enumC15935Sa, EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, EnumC15935Sa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, enumC15935Sa4, enumC15935Sa6, EnumC15935Sa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION);
        f48548e = EnumSet.of(enumC15935Sa6);
        f48549f = EnumSet.of(enumC15935Sa4);
        f48550g = EnumSet.of(EnumC15935Sa.EVENT_TYPE_ALIVE, enumC15935Sa3, enumC15935Sa5);
        f48551h = Arrays.asList(0, 6145, 4097, 8224);
        f48552i = Arrays.asList(12290);
    }
}
