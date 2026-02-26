package com.aliexpress.aer.webview.domain.usecase;

import android.net.Uri;
import androidx.paging.AbstractC2394o;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class AerWebViewParameters {

    /* renamed from: k */
    public static final C7532b f23364k = new C7532b(null);

    /* renamed from: a */
    public final Uri f23365a;

    /* renamed from: b */
    public final C7562s f23366b;

    /* renamed from: c */
    public final String f23367c;

    /* renamed from: d */
    public final PresentationMode f23368d;

    /* renamed from: e */
    public final String f23369e;

    /* renamed from: f */
    public final String f23370f;

    /* renamed from: g */
    public final List f23371g;

    /* renamed from: h */
    public final C7531a f23372h;

    /* renamed from: i */
    public final C7534d f23373i;

    /* renamed from: j */
    public final C7533c f23374j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/webview/domain/usecase/AerWebViewParameters$PresentationMode;", "", "<init>", "(Ljava/lang/String;I)V", "PUSH", "PRESENT", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters$a */
    public static final class C7531a {

        /* renamed from: a */
        public final boolean f23375a;

        /* renamed from: b */
        public final boolean f23376b;

        public C7531a(boolean z11, boolean z12) {
            this.f23375a = z11;
            this.f23376b = z12;
        }

        /* renamed from: a */
        public final boolean m28519a() {
            return this.f23375a;
        }

        /* renamed from: b */
        public final boolean m28520b() {
            return this.f23376b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7531a)) {
                return false;
            }
            C7531a c7531a = (C7531a) obj;
            return this.f23375a == c7531a.f23375a && this.f23376b == c7531a.f23376b;
        }

        public int hashCode() {
            return (AbstractC2394o.m11299a(this.f23375a) * 31) + AbstractC2394o.m11299a(this.f23376b);
        }

        public String toString() {
            return "BrowserSettings(immersiveMode=" + this.f23375a + ", whitelist=" + this.f23376b + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters$b */
    public static final class C7532b {
        public /* synthetic */ C7532b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: l */
        public final String m28532l(Uri uri) {
            String queryParameter;
            return (uri == null || (queryParameter = uri.getQueryParameter("color")) == null) ? "" : queryParameter;
        }

        /* renamed from: m */
        public final boolean m28533m(Uri uri) {
            return uri.getBooleanQueryParameter("hasShareButton", false);
        }

        /* renamed from: n */
        public final boolean m28534n(Uri uri) {
            return uri.getBooleanQueryParameter("hastoolbar", true);
        }

        /* renamed from: o */
        public final boolean m28535o(Uri uri) {
            return uri.getBooleanQueryParameter("immersiveMode", false);
        }

        /* renamed from: p */
        public final List m28536p(Uri uri) {
            List listSplit$default;
            String queryParameter = uri.getQueryParameter("mixerIds");
            if (queryParameter == null || (listSplit$default = StringsKt.split$default((CharSequence) queryParameter, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        /* renamed from: q */
        public final String m28537q(Uri uri) {
            return uri.getQueryParameter("postData");
        }

        /* renamed from: r */
        public final PresentationMode m28538r(Uri uri) {
            String queryParameter = uri.getQueryParameter("presentationMode");
            return (queryParameter != null && queryParameter.hashCode() == -318277445 && queryParameter.equals("present")) ? PresentationMode.PRESENT : PresentationMode.PUSH;
        }

        /* renamed from: s */
        public final String m28539s(Uri uri) {
            return uri.getQueryParameter("returnUrl");
        }

        /* renamed from: t */
        public final String m28540t(Uri uri) {
            String queryParameter = uri.getQueryParameter(ShareConstants.SHARE_TITLE);
            return queryParameter == null ? "" : queryParameter;
        }

        /* renamed from: u */
        public final String m28541u(Uri uri) {
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null) {
                return queryParameter;
            }
            String string = uri.buildUpon().appendQueryParameter("is_aer_webview", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* renamed from: v */
        public final boolean m28542v(Uri uri) {
            return uri.getBooleanQueryParameter("whitelist", true);
        }

        public C7532b() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters$d */
    public static final class C7534d {

        /* renamed from: a */
        public final Uri f23382a;

        /* renamed from: b */
        public final String f23383b;

        /* renamed from: c */
        public final String f23384c;

        /* renamed from: d */
        public final boolean f23385d;

        /* renamed from: e */
        public final boolean f23386e;

        public C7534d(Uri uri, String title, String color, boolean z11, boolean z12) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(color, "color");
            this.f23382a = uri;
            this.f23383b = title;
            this.f23384c = color;
            this.f23385d = z11;
            this.f23386e = z12;
        }

        /* renamed from: a */
        public final String m28547a() {
            return this.f23384c;
        }

        /* renamed from: b */
        public final boolean m28548b() {
            return this.f23386e;
        }

        /* renamed from: c */
        public final boolean m28549c() {
            return this.f23385d;
        }

        /* renamed from: d */
        public final String m28550d() {
            return this.f23383b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C7534d)) {
                return false;
            }
            C7534d c7534d = (C7534d) obj;
            return Intrinsics.areEqual(this.f23382a, c7534d.f23382a) && Intrinsics.areEqual(this.f23383b, c7534d.f23383b) && Intrinsics.areEqual(this.f23384c, c7534d.f23384c) && this.f23385d == c7534d.f23385d && this.f23386e == c7534d.f23386e;
        }

        public int hashCode() {
            return (((((((this.f23382a.hashCode() * 31) + this.f23383b.hashCode()) * 31) + this.f23384c.hashCode()) * 31) + AbstractC2394o.m11299a(this.f23385d)) * 31) + AbstractC2394o.m11299a(this.f23386e);
        }

        public String toString() {
            return "ToolbarParameters(uri=" + this.f23382a + ", title=" + this.f23383b + ", color=" + this.f23384c + ", hastoolbar=" + this.f23385d + ", hasShareButton=" + this.f23386e + ")";
        }
    }

    public AerWebViewParameters(Uri uri, C7562s rewriteUrl) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(rewriteUrl, "rewriteUrl");
        this.f23365a = uri;
        this.f23366b = rewriteUrl;
        C7532b c7532b = f23364k;
        this.f23367c = rewriteUrl.m28626a(c7532b.m28541u(uri));
        this.f23368d = c7532b.m28538r(uri);
        this.f23369e = c7532b.m28539s(uri);
        this.f23370f = c7532b.m28537q(uri);
        this.f23371g = c7532b.m28536p(uri);
        this.f23372h = new C7531a(c7532b.m28535o(uri), c7532b.m28542v(uri));
        C7534d c7534d = new C7534d(uri, c7532b.m28540t(uri), c7532b.m28532l(uri), c7532b.m28534n(uri), c7532b.m28533m(uri));
        this.f23373i = c7534d;
        this.f23374j = new C7533c(c7534d);
    }

    /* renamed from: a */
    public final C7531a m28512a() {
        return this.f23372h;
    }

    /* renamed from: b */
    public final List m28513b() {
        return this.f23371g;
    }

    /* renamed from: c */
    public final String m28514c() {
        return this.f23370f;
    }

    /* renamed from: d */
    public final String m28515d() {
        return this.f23369e;
    }

    /* renamed from: e */
    public final C7533c m28516e() {
        return this.f23374j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AerWebViewParameters)) {
            return false;
        }
        AerWebViewParameters aerWebViewParameters = (AerWebViewParameters) obj;
        return Intrinsics.areEqual(this.f23365a, aerWebViewParameters.f23365a) && Intrinsics.areEqual(this.f23366b, aerWebViewParameters.f23366b);
    }

    /* renamed from: f */
    public final C7534d m28517f() {
        return this.f23373i;
    }

    /* renamed from: g */
    public final String m28518g() {
        return this.f23367c;
    }

    public int hashCode() {
        return (this.f23365a.hashCode() * 31) + this.f23366b.hashCode();
    }

    public String toString() {
        return "AerWebViewParameters(uri=" + this.f23365a + ", rewriteUrl=" + this.f23366b + ")";
    }

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters$c */
    public static final class C7533c {

        /* renamed from: e */
        public static final a f23377e = new a(null);

        /* renamed from: a */
        public final String f23378a;

        /* renamed from: b */
        public boolean f23379b;

        /* renamed from: c */
        public boolean f23380c;

        /* renamed from: d */
        public String f23381d;

        /* renamed from: com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters$c$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C7533c(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.f23378a = title;
            this.f23379b = true;
            this.f23381d = "#FFFFFF";
        }

        /* renamed from: a */
        public final boolean m28543a() {
            return this.f23380c;
        }

        /* renamed from: b */
        public final boolean m28544b() {
            return this.f23379b;
        }

        /* renamed from: c */
        public final String m28545c() {
            return this.f23378a;
        }

        /* renamed from: d */
        public final String m28546d() {
            return this.f23381d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C7533c) && Intrinsics.areEqual(this.f23378a, ((C7533c) obj).f23378a);
        }

        public int hashCode() {
            return this.f23378a.hashCode();
        }

        public String toString() {
            return "ToolbarConfig(title=" + this.f23378a + ")";
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C7533c(C7534d toolbarParameters) {
            String str;
            this(toolbarParameters.m28550d());
            Intrinsics.checkNotNullParameter(toolbarParameters, "toolbarParameters");
            String strM28547a = toolbarParameters.m28547a();
            if (StringsKt.isBlank(strM28547a)) {
                str = "#FFFFFF";
            } else {
                str = "#" + strM28547a;
            }
            this.f23381d = str;
            this.f23379b = toolbarParameters.m28549c();
            this.f23380c = toolbarParameters.m28548b();
        }
    }
}
