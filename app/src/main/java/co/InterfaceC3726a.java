package co;

import com.aliexpress.aer.webview.data.pojo.Event;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p462oi.AbstractC19674a;
import ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage;

/* renamed from: co.a */
/* loaded from: classes4.dex */
public interface InterfaceC3726a {

    /* renamed from: co.a$a */
    public static final class a implements InterfaceC3726a {

        /* renamed from: a */
        public final PerformanceAnalyticsWebPage f12696a;

        /* renamed from: b */
        public final String f12697b;

        public a(PerformanceAnalyticsWebPage performanceAnalyticsWebPage) {
            Intrinsics.checkNotNullParameter(performanceAnalyticsWebPage, "performanceAnalyticsWebPage");
            this.f12696a = performanceAnalyticsWebPage;
            this.f12697b = "error";
        }

        @Override // co.InterfaceC3726a
        /* renamed from: a */
        public Event mo16059a(Event event, Map data) {
            String strM62812b;
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(data, "data");
            Object obj = data.get("url");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            this.f12696a.mo66820b(strM62812b, PerformanceAnalyticsWebPage.ErrorType.f61859JS);
            return Event.makeSuccess$default(event, null, 1, null);
        }

        @Override // co.InterfaceC3726a
        public String getType() {
            return this.f12697b;
        }
    }

    /* renamed from: co.a$b */
    public static final class b implements InterfaceC3726a {

        /* renamed from: a */
        public final boolean f12698a;

        /* renamed from: b */
        public final PerformanceAnalyticsWebPage f12699b;

        /* renamed from: c */
        public final String f12700c;

        public b(boolean z11, PerformanceAnalyticsWebPage performanceAnalyticsWebPage) {
            Intrinsics.checkNotNullParameter(performanceAnalyticsWebPage, "performanceAnalyticsWebPage");
            this.f12698a = z11;
            this.f12699b = performanceAnalyticsWebPage;
            this.f12700c = "time_to_full_cp";
        }

        @Override // co.InterfaceC3726a
        /* renamed from: a */
        public Event mo16059a(Event event, Map data) {
            String strM62812b;
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(data, "data");
            Object obj = data.get("url");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            this.f12699b.mo66819a(strM62812b, this.f12698a);
            return Event.makeSuccess$default(event, null, 1, null);
        }

        @Override // co.InterfaceC3726a
        public String getType() {
            return this.f12700c;
        }
    }

    /* renamed from: co.a$c */
    public static final class c implements InterfaceC3726a {

        /* renamed from: a */
        public final boolean f12701a;

        /* renamed from: b */
        public final PerformanceAnalyticsWebPage f12702b;

        /* renamed from: c */
        public final String f12703c;

        public c(boolean z11, PerformanceAnalyticsWebPage performanceAnalyticsWebPage) {
            Intrinsics.checkNotNullParameter(performanceAnalyticsWebPage, "performanceAnalyticsWebPage");
            this.f12701a = z11;
            this.f12702b = performanceAnalyticsWebPage;
            this.f12703c = "time_to_lcp";
        }

        @Override // co.InterfaceC3726a
        /* renamed from: a */
        public Event mo16059a(Event event, Map data) {
            String strM62812b;
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(data, "data");
            Object obj = data.get("url");
            String str = obj instanceof String ? (String) obj : null;
            if (str == null || (strM62812b = AbstractC19674a.m62812b(str)) == null) {
                strM62812b = "unknown";
            }
            this.f12702b.mo66821c(strM62812b, this.f12701a);
            return Event.makeSuccess$default(event, null, 1, null);
        }

        @Override // co.InterfaceC3726a
        public String getType() {
            return this.f12703c;
        }
    }

    /* renamed from: a */
    Event mo16059a(Event event, Map map);

    String getType();
}
