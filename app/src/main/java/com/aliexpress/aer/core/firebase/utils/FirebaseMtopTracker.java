package com.aliexpress.aer.core.firebase.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import s30.C21415i;

/* loaded from: classes.dex */
public final class FirebaseMtopTracker {

    /* renamed from: a */
    public static final FirebaseMtopTracker f17386a = new FirebaseMtopTracker();

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/firebase/utils/FirebaseMtopTracker$MtopTrackerException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "firebase-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class MtopTrackerException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MtopTrackerException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/firebase/utils/FirebaseMtopTracker$NetworkType;", "", "<init>", "(Ljava/lang/String;I)V", "UNDEFINED", "MTOP", "COSMOS", "firebase-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class NetworkType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ NetworkType[] $VALUES;
        public static final NetworkType UNDEFINED = new NetworkType("UNDEFINED", 0);
        public static final NetworkType MTOP = new NetworkType("MTOP", 1);
        public static final NetworkType COSMOS = new NetworkType("COSMOS", 2);

        private static final /* synthetic */ NetworkType[] $values() {
            return new NetworkType[]{UNDEFINED, MTOP, COSMOS};
        }

        static {
            NetworkType[] networkTypeArr$values = $values();
            $VALUES = networkTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(networkTypeArr$values);
        }

        private NetworkType(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<NetworkType> getEntries() {
            return $ENTRIES;
        }

        public static NetworkType valueOf(String str) {
            return (NetworkType) Enum.valueOf(NetworkType.class, str);
        }

        public static NetworkType[] values() {
            return (NetworkType[]) $VALUES.clone();
        }
    }

    /* renamed from: a */
    public static final void m20305a(String str, String str2, String str3, NetworkType networkType, String str4, Map params) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(params, "params");
        String string = new JSONObject(params).toString(4);
        String strTrimIndent = StringsKt.trimIndent("\n\n            \"url\": \"" + str + "\",\n            \"mtopApiName\": \"" + str2 + "\",\n            \"mtopApiVersion\": \"" + str3 + "\",\n            \"networkType\": \"" + networkType + "\",\n            \"chinaPageName\": \"" + str4 + "\"\n            \"params\": " + string + "\n        ");
        C21415i c21415iM68740b = C21415i.m68740b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FirebaseLegacyNetworkTracker / Request params: ");
        sb2.append(string);
        c21415iM68740b.m68742d(sb2.toString());
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "apply(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new MtopTrackerException(strTrimIndent), null, 2, null);
    }
}
