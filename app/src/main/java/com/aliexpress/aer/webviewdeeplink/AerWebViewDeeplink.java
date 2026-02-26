package com.aliexpress.aer.webviewdeeplink;

import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public abstract class AerWebViewDeeplink {

    /* renamed from: a */
    public static final C7625b f23633a = new C7625b(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/webviewdeeplink/AerWebViewDeeplink$PresentationMode;", "", "<init>", "(Ljava/lang/String;I)V", "PUSH", "PRESENT", "module-aer-webview-deeplink_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class PresentationMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PresentationMode[] $VALUES;
        public static final PresentationMode PUSH = new PresentationMode("PUSH", 0);
        public static final PresentationMode PRESENT = new PresentationMode("PRESENT", 1);

        private static final /* synthetic */ PresentationMode[] $values() {
            return new PresentationMode[]{PUSH, PRESENT};
        }

        static {
            PresentationMode[] presentationModeArr$values = $values();
            $VALUES = presentationModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(presentationModeArr$values);
        }

        private PresentationMode(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<PresentationMode> getEntries() {
            return $ENTRIES;
        }

        public static PresentationMode valueOf(String str) {
            return (PresentationMode) Enum.valueOf(PresentationMode.class, str);
        }

        public static PresentationMode[] values() {
            return (PresentationMode[]) $VALUES.clone();
        }
    }

    /* renamed from: com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink$a */
    public static final class C7624a {

        /* renamed from: a */
        public final String f23634a;

        /* renamed from: b */
        public final Map f23635b;

        /* renamed from: c */
        public String f23636c;

        public C7624a(String nonEncodedUrl) {
            Intrinsics.checkNotNullParameter(nonEncodedUrl, "nonEncodedUrl");
            this.f23634a = nonEncodedUrl;
            this.f23635b = new LinkedHashMap();
            this.f23636c = "m.aliexpress.ru";
        }

        /* renamed from: a */
        public final void m28950a(String str, String str2) {
            this.f23635b.put(str, str2);
        }

        /* renamed from: b */
        public final String m28951b() {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : this.f23635b.entrySet()) {
                sb2.append("&" + ((String) entry.getKey()) + "=" + ((String) entry.getValue()));
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strEncode = URLEncoder.encode(this.f23634a, Charsets.UTF_8.name());
            return "https://" + this.f23636c + "/new_inapp_browser/?url=" + strEncode + string;
        }

        /* renamed from: c */
        public final C7624a m28952c(boolean z11) {
            m28950a("hasShareButton", String.valueOf(z11));
            return this;
        }

        /* renamed from: d */
        public final C7624a m28953d(boolean z11) {
            m28950a("hastoolbar", String.valueOf(z11));
            return this;
        }

        /* renamed from: e */
        public final C7624a m28954e(String nonEncodedValue) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(nonEncodedValue, "nonEncodedValue");
            String strEncode = URLEncoder.encode(nonEncodedValue, Charsets.UTF_8.name());
            Intrinsics.checkNotNull(strEncode);
            m28950a("returnUrl", strEncode);
            return this;
        }

        /* renamed from: f */
        public final C7624a m28955f(boolean z11) {
            m28950a("whitelist", String.valueOf(z11));
            return this;
        }
    }

    /* renamed from: com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink$b */
    public static final class C7625b {
        public /* synthetic */ C7625b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m28956a(Uri uri) {
            String path = uri.getPath();
            return path != null && StringsKt.contains$default((CharSequence) path, (CharSequence) "new_inapp_browser", false, 2, (Object) null);
        }

        /* renamed from: b */
        public final boolean m28957b(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return m28956a(uri);
        }

        public C7625b() {
        }
    }
}
