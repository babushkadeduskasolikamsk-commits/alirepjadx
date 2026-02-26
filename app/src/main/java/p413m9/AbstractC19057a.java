package p413m9;

import android.app.Application;
import android.text.TextUtils;
import com.alibaba.analytics.core.selfmonitor.exception.AppMonitorException;
import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.event.C4262e;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.appmonitor.model.Metric;
import com.alibaba.appmonitor.model.MetricRepo;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.Measure;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.p129ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.util.Map;
import p212f9.AbstractC14458c;
import p244g9.C14787e;
import p315j$.util.concurrent.ConcurrentHashMap;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p428n9.C19406d;
import p489p9.C20107b;
import p773y8.C23156d;

/* renamed from: m9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19057a {

    /* renamed from: a */
    public static boolean f55508a = false;

    /* renamed from: b */
    public static Application f55509b = null;

    /* renamed from: c */
    public static volatile boolean f55510c = false;

    /* renamed from: d */
    public static Map f55511d = new ConcurrentHashMap();

    /* renamed from: m9.a$a */
    public static class a {
        /* renamed from: a */
        public static boolean m61116a(String str, String str2) {
            return C20107b.m64478h().m64483e(str, str2, Boolean.TRUE, null);
        }

        /* renamed from: b */
        public static void m61117b(String str, String str2, String str3, String str4) {
            m61118c(str, str2, null, str3, str4);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00ed  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m61118c(java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p413m9.AbstractC19057a.a.m61118c(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
        }

        /* renamed from: d */
        public static void m61119d(String str, String str2) {
            m61120e(str, str2, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00c2  */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m61120e(java.lang.String r18, java.lang.String r19, java.lang.String r20) {
            /*
                Method dump skipped, instructions count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p413m9.AbstractC19057a.a.m61120e(java.lang.String, java.lang.String, java.lang.String):void");
        }

        /* renamed from: f */
        public static void m61121f(int i11) {
            C20107b.m64478h().m64493p(EventType.ALARM, i11);
        }

        /* renamed from: g */
        public static void m61122g(int i11) {
            EventType eventType = EventType.ALARM;
            eventType.setStatisticsInterval(i11);
            AbstractC19057a.m61113m(eventType, i11);
        }
    }

    /* renamed from: m9.a$b */
    public static class b {
        /* renamed from: a */
        public static boolean m61123a(String str, String str2) {
            return C20107b.m64478h().m64484f(EventType.COUNTER, str, str2);
        }

        /* renamed from: b */
        public static void m61124b(String str, String str2, double d11) {
            m61125c(str, str2, null, d11);
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m61125c(java.lang.String r18, java.lang.String r19, java.lang.String r20, double r21) {
            /*
                Method dump skipped, instructions count: 266
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p413m9.AbstractC19057a.b.m61125c(java.lang.String, java.lang.String, java.lang.String, double):void");
        }

        /* renamed from: d */
        public static void m61126d(int i11) {
            C20107b.m64478h().m64493p(EventType.COUNTER, i11);
        }

        /* renamed from: e */
        public static void m61127e(int i11) {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i11);
            AbstractC19057a.m61113m(eventType, i11);
        }
    }

    /* renamed from: m9.a$c */
    public static class c {
        /* renamed from: a */
        public static boolean m61128a(String str, String str2) {
            return C20107b.m64478h().m64484f(EventType.COUNTER, str, str2);
        }

        /* renamed from: b */
        public static void m61129b(String str, String str2, double d11) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    if (AbstractC19057a.f55510c && C23156d.m73326K()) {
                        EventType eventType = EventType.COUNTER;
                        if (eventType.isOpen() && (AbstractC19057a.f55508a || C20107b.m64478h().m64484f(eventType, str, str2))) {
                            AbstractC17461k.m57049f("commitOffLineCount", "module", str, "monitorPoint", str2, "value", Double.valueOf(d11));
                            C4262e.m17964s().m17976l(eventType.getEventId(), str, str2, null, d11);
                            return;
                        }
                    }
                    AbstractC17461k.m57049f("log discard !", "");
                    return;
                }
                AbstractC17461k.m57063t("AppMonitorDelegate", "module & monitorPoint must not null");
            } catch (Throwable th2) {
                ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }

        /* renamed from: c */
        public static void m61130c(int i11) {
            C20107b.m64478h().m64493p(EventType.COUNTER, i11);
        }

        /* renamed from: d */
        public static void m61131d(int i11) {
            EventType eventType = EventType.COUNTER;
            eventType.setStatisticsInterval(i11);
            AbstractC19057a.m61113m(eventType, i11);
        }
    }

    /* renamed from: m9.a$d */
    public static class d {
        /* renamed from: a */
        public static void m61132a(String str, String str2, String str3) {
            try {
                if (AbstractC19057a.f55510c && C23156d.m73326K()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen() && (AbstractC19057a.f55508a || C20107b.m64478h().m64484f(eventType, str, str2))) {
                        AbstractC17461k.m57049f("AppMonitorDelegate", "statEvent begin. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                        C4262e.m17964s().m17969e(Integer.valueOf(eventType.getEventId()), str, str2, str3);
                        return;
                    }
                }
                AbstractC17461k.m57049f("log discard !", "");
            } catch (Throwable th2) {
                ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }

        /* renamed from: b */
        public static boolean m61133b(String str, String str2) {
            return C20107b.m64478h().m64484f(EventType.STAT, str, str2);
        }

        /* renamed from: c */
        public static void m61134c(String str, String str2, double d11) {
            m61135d(str, str2, null, d11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
        
            if (p489p9.C20107b.m64478h().m64485g(r0, r6, r7, r8 != null ? r8.getMap() : null) != false) goto L16;
         */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m61135d(java.lang.String r6, java.lang.String r7, com.alibaba.mtl.appmonitor.model.DimensionValueSet r8, double r9) {
            /*
                boolean r0 = p413m9.AbstractC19057a.f55510c     // Catch: java.lang.Throwable -> L84
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L78
                boolean r0 = p773y8.C23156d.m73326K()     // Catch: java.lang.Throwable -> L84
                if (r0 == 0) goto L78
                com.alibaba.appmonitor.event.EventType r0 = com.alibaba.appmonitor.event.EventType.STAT     // Catch: java.lang.Throwable -> L84
                boolean r3 = r0.isOpen()     // Catch: java.lang.Throwable -> L84
                if (r3 == 0) goto L78
                boolean r3 = p413m9.AbstractC19057a.f55508a     // Catch: java.lang.Throwable -> L84
                if (r3 != 0) goto L2a
                p9.b r3 = p489p9.C20107b.m64478h()     // Catch: java.lang.Throwable -> L84
                if (r8 == 0) goto L23
                java.util.Map r4 = r8.getMap()     // Catch: java.lang.Throwable -> L84
                goto L24
            L23:
                r4 = 0
            L24:
                boolean r0 = r3.m64485g(r0, r6, r7, r4)     // Catch: java.lang.Throwable -> L84
                if (r0 == 0) goto L78
            L2a:
                java.lang.String r0 = "AppMonitorDelegate"
                r3 = 4
                java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L84
                java.lang.String r4 = "statEvent commit. module: "
                r3[r2] = r4     // Catch: java.lang.Throwable -> L84
                r3[r1] = r6     // Catch: java.lang.Throwable -> L84
                java.lang.String r4 = " monitorPoint: "
                r5 = 2
                r3[r5] = r4     // Catch: java.lang.Throwable -> L84
                r4 = 3
                r3[r4] = r7     // Catch: java.lang.Throwable -> L84
                p326j9.AbstractC17461k.m57049f(r0, r3)     // Catch: java.lang.Throwable -> L84
                com.alibaba.appmonitor.model.MetricRepo r0 = com.alibaba.appmonitor.model.MetricRepo.getRepo()     // Catch: java.lang.Throwable -> L84
                com.alibaba.appmonitor.model.Metric r0 = r0.getMetric(r6, r7)     // Catch: java.lang.Throwable -> L84
                if (r0 == 0) goto L77
                com.alibaba.mtl.appmonitor.model.MeasureSet r0 = r0.getMeasureSet()     // Catch: java.lang.Throwable -> L84
                java.util.List r0 = r0.getMeasures()     // Catch: java.lang.Throwable -> L84
                int r3 = r0.size()     // Catch: java.lang.Throwable -> L84
                if (r3 != r1) goto L77
                java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L84
                com.alibaba.mtl.appmonitor.model.Measure r0 = (com.alibaba.mtl.appmonitor.model.Measure) r0     // Catch: java.lang.Throwable -> L84
                java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L84
                o9.a r1 = p453o9.C19606a.m62617a()     // Catch: java.lang.Throwable -> L84
                java.lang.Class<com.alibaba.mtl.appmonitor.model.MeasureValueSet> r3 = com.alibaba.mtl.appmonitor.model.MeasureValueSet.class
                java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L84
                o9.b r1 = r1.m62620d(r3, r2)     // Catch: java.lang.Throwable -> L84
                com.alibaba.mtl.appmonitor.model.MeasureValueSet r1 = (com.alibaba.mtl.appmonitor.model.MeasureValueSet) r1     // Catch: java.lang.Throwable -> L84
                com.alibaba.mtl.appmonitor.model.MeasureValueSet r9 = r1.setValue(r0, r9)     // Catch: java.lang.Throwable -> L84
                m61136e(r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L84
            L77:
                return
            L78:
                java.lang.String r6 = "log discard !"
                java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L84
                java.lang.String r8 = ""
                r7[r2] = r8     // Catch: java.lang.Throwable -> L84
                p326j9.AbstractC17461k.m57049f(r6, r7)     // Catch: java.lang.Throwable -> L84
                return
            L84:
                r6 = move-exception
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder$ExceptionType r7 = com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.ExceptionType.AP
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.m17861a(r7, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p413m9.AbstractC19057a.d.m61135d(java.lang.String, java.lang.String, com.alibaba.mtl.appmonitor.model.DimensionValueSet, double):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        
            if (p489p9.C20107b.m64478h().m64485g(r0, r10, r11, r12 != null ? r12.getMap() : null) != false) goto L17;
         */
        /* renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m61136e(java.lang.String r10, java.lang.String r11, com.alibaba.mtl.appmonitor.model.DimensionValueSet r12, com.alibaba.mtl.appmonitor.model.MeasureValueSet r13) {
            /*
                boolean r0 = p413m9.AbstractC19057a.f55510c     // Catch: java.lang.Throwable -> Lb2
                r1 = 3
                r2 = 2
                r3 = 1
                r4 = 0
                r5 = 4
                java.lang.String r6 = "monitorPoint"
                java.lang.String r7 = "module"
                if (r0 == 0) goto La2
                boolean r0 = p773y8.C23156d.m73326K()     // Catch: java.lang.Throwable -> Lb2
                if (r0 == 0) goto La2
                com.alibaba.appmonitor.event.EventType r0 = com.alibaba.appmonitor.event.EventType.STAT     // Catch: java.lang.Throwable -> Lb2
                boolean r8 = r0.isOpen()     // Catch: java.lang.Throwable -> Lb2
                if (r8 == 0) goto La2
                boolean r8 = p413m9.AbstractC19057a.f55508a     // Catch: java.lang.Throwable -> Lb2
                if (r8 != 0) goto L31
                p9.b r8 = p489p9.C20107b.m64478h()     // Catch: java.lang.Throwable -> Lb2
                if (r12 == 0) goto L2a
                java.util.Map r9 = r12.getMap()     // Catch: java.lang.Throwable -> Lb2
                goto L2b
            L2a:
                r9 = 0
            L2b:
                boolean r8 = r8.m64485g(r0, r10, r11, r9)     // Catch: java.lang.Throwable -> Lb2
                if (r8 == 0) goto La2
            L31:
                java.lang.String r8 = "statEvent commit"
                java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lb2
                r5[r4] = r7     // Catch: java.lang.Throwable -> Lb2
                r5[r3] = r10     // Catch: java.lang.Throwable -> Lb2
                r5[r2] = r6     // Catch: java.lang.Throwable -> Lb2
                r5[r1] = r11     // Catch: java.lang.Throwable -> Lb2
                p326j9.AbstractC17461k.m57049f(r8, r5)     // Catch: java.lang.Throwable -> Lb2
                p9.b r1 = p489p9.C20107b.m64478h()     // Catch: java.lang.Throwable -> Lb2
                boolean r1 = r1.m64489l(r0, r10, r11)     // Catch: java.lang.Throwable -> Lb2
                if (r1 == 0) goto L6b
                y8.d r1 = p773y8.C23156d.m73331o()     // Catch: java.lang.Throwable -> Lb2
                android.content.Context r1 = r1.m73373k()     // Catch: java.lang.Throwable -> Lb2
                n9.d r2 = p428n9.C19406d.m62174x()     // Catch: java.lang.Throwable -> Lb2
                n9.e r3 = new n9.e     // Catch: java.lang.Throwable -> Lb2
                java.lang.String r8 = p212f9.AbstractC14458c.m50903c(r1)     // Catch: java.lang.Throwable -> Lb2
                java.lang.String r9 = p212f9.AbstractC14458c.m50904d(r1)     // Catch: java.lang.Throwable -> Lb2
                r4 = r10
                r5 = r11
                r6 = r12
                r7 = r13
                r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lb2
                r2.m62176i(r0, r3)     // Catch: java.lang.Throwable -> Lb2
                return
            L6b:
                r3 = r10
                r4 = r11
                r6 = r12
                r5 = r13
                com.alibaba.appmonitor.event.e r1 = com.alibaba.appmonitor.event.C4262e.m17964s()     // Catch: java.lang.Throwable -> Lb2
                int r2 = r0.getEventId()     // Catch: java.lang.Throwable -> Lb2
                r1.m17974j(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb2
                r10 = r3
                g9.e r11 = p244g9.C14787e.m51958b()     // Catch: java.lang.Throwable -> Lb2
                boolean r11 = r11.m51960d(r10, r4)     // Catch: java.lang.Throwable -> Lb2
                if (r11 == 0) goto La1
                com.alibaba.appmonitor.event.e r1 = com.alibaba.appmonitor.event.C4262e.m17964s()     // Catch: java.lang.Throwable -> Lb2
                int r2 = r0.getEventId()     // Catch: java.lang.Throwable -> Lb2
                java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
                r11.<init>()     // Catch: java.lang.Throwable -> Lb2
                r11.append(r10)     // Catch: java.lang.Throwable -> Lb2
                java.lang.String r10 = "_abtest"
                r11.append(r10)     // Catch: java.lang.Throwable -> Lb2
                java.lang.String r3 = r11.toString()     // Catch: java.lang.Throwable -> Lb2
                r1.m17974j(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lb2
            La1:
                return
            La2:
                java.lang.String r12 = "log discard !"
                java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lb2
                r13[r4] = r7     // Catch: java.lang.Throwable -> Lb2
                r13[r3] = r10     // Catch: java.lang.Throwable -> Lb2
                r13[r2] = r6     // Catch: java.lang.Throwable -> Lb2
                r13[r1] = r11     // Catch: java.lang.Throwable -> Lb2
                p326j9.AbstractC17461k.m57049f(r12, r13)     // Catch: java.lang.Throwable -> Lb2
                return
            Lb2:
                r0 = move-exception
                r10 = r0
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder$ExceptionType r11 = com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.ExceptionType.AP
                com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder.m17861a(r11, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p413m9.AbstractC19057a.d.m61136e(java.lang.String, java.lang.String, com.alibaba.mtl.appmonitor.model.DimensionValueSet, com.alibaba.mtl.appmonitor.model.MeasureValueSet):void");
        }

        /* renamed from: f */
        public static void m61137f(String str, String str2, String str3) {
            try {
                if (AbstractC19057a.f55510c && C23156d.m73326K()) {
                    EventType eventType = EventType.STAT;
                    if (eventType.isOpen() && (AbstractC19057a.f55508a || C20107b.m64478h().m64484f(eventType, str, str2))) {
                        AbstractC17461k.m57049f("statEvent end. module: ", str, " monitorPoint: ", str2, " measureName: ", str3);
                        C4262e.m17964s().m17978n(str, str2, str3);
                        return;
                    }
                }
                AbstractC17461k.m57049f("log discard !", " module ", str, "monitorPoint", str2, " measureName", str3);
            } catch (Throwable th2) {
                ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
            }
        }

        /* renamed from: g */
        public static void m61138g(int i11) {
            C20107b.m64478h().m64493p(EventType.STAT, i11);
        }

        /* renamed from: h */
        public static void m61139h(int i11) {
            EventType eventType = EventType.STAT;
            eventType.setStatisticsInterval(i11);
            AbstractC19057a.m61113m(eventType, i11);
        }
    }

    /* renamed from: a */
    public static synchronized void m61101a() {
        try {
            AbstractC17461k.m57049f("AppMonitorDelegate", "start destory");
            if (f55510c) {
                RunnableC19060d.m61147d();
                RunnableC19060d.m61144a();
                RunnableC19059c.m61142a();
                Application application = f55509b;
                if (application != null) {
                    AbstractC14458c.m50919s(application.getApplicationContext());
                }
                f55510c = false;
            }
        } finally {
        }
    }

    /* renamed from: b */
    public static void m61102b(boolean z11) {
        AbstractC17461k.m57049f("AppMonitorDelegate", "[enableLog]");
        AbstractC17461k.m57060q(z11);
    }

    /* renamed from: c */
    public static synchronized void m61103c(Application application) {
        AbstractC17461k.m57049f("AppMonitorDelegate", "start init");
        try {
            if (!f55510c) {
                f55509b = application;
                RunnableC19059c.m61143b();
                RunnableC19060d.m61145b();
                RunnableC19058b.m61140a(application);
                f55510c = true;
            }
        } catch (Throwable unused) {
            m61101a();
        }
    }

    /* renamed from: d */
    public static void m61104d(String str, String str2, MeasureSet measureSet) {
        m61105e(str, str2, measureSet, null);
    }

    /* renamed from: e */
    public static void m61105e(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet) {
        m61106f(str, str2, measureSet, dimensionSet, false);
    }

    /* renamed from: f */
    public static void m61106f(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z11) {
        try {
            if (f55510c) {
                if (AbstractC17472v.m57097e(str) || AbstractC17472v.m57097e(str2)) {
                    AbstractC17461k.m57049f("AppMonitorDelegate", "register stat event. module: ", str, " monitorPoint: ", str2);
                    if (f55508a) {
                        throw new AppMonitorException("register error. module and monitorPoint can't be null");
                    }
                    return;
                }
                Metric metric = new Metric(str, str2, measureSet, dimensionSet, z11);
                MetricRepo.getRepo().add(metric);
                C19406d.m62174x().m62177j(metric);
                MeasureSet measureSetM51959c = C14787e.m51958b().m51959c(str, str2);
                if (measureSetM51959c != null) {
                    MetricRepo.getRepo().add(new Metric(str + "_abtest", str2, measureSetM51959c, dimensionSet, false));
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    /* renamed from: g */
    public static void m61107g(String str, String str2, MeasureSet measureSet, boolean z11) {
        m61106f(str, str2, measureSet, null, z11);
    }

    /* renamed from: h */
    public static void m61108h(String str) {
        f55511d.remove(str);
    }

    /* renamed from: i */
    public static void m61109i(String str, String str2) {
        if (AbstractC17472v.m57098f(str) || str2 == null) {
            return;
        }
        f55511d.put(str, str2);
    }

    /* renamed from: j */
    public static void m61110j(boolean z11, boolean z12, String str, String str2) {
        C23156d.m73331o().m73357a0(z11 ? new UTSecurityThridRequestAuthentication(str, str2) : new UTBaseRequestAuthentication(str, str2, z12));
    }

    /* renamed from: k */
    public static void m61111k(int i11) {
        AbstractC17461k.m57049f("AppMonitorDelegate", "[setSampling]");
        for (EventType eventType : EventType.values()) {
            eventType.setDefaultSampling(i11);
            C20107b.m64478h().m64493p(eventType, i11);
        }
    }

    /* renamed from: l */
    public static void m61112l(int i11) {
        for (EventType eventType : EventType.values()) {
            eventType.setStatisticsInterval(i11);
            m61113m(eventType, i11);
        }
    }

    /* renamed from: m */
    public static void m61113m(EventType eventType, int i11) {
        try {
            if (!f55510c || eventType == null) {
                return;
            }
            RunnableC19060d.m61146c(eventType.getEventId(), i11);
            if (i11 > 0) {
                eventType.setOpen(true);
            } else {
                eventType.setOpen(false);
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    /* renamed from: n */
    public static synchronized void m61114n() {
        try {
            AbstractC17461k.m57049f("AppMonitorDelegate", "triggerUpload");
            if (f55510c && C23156d.m73326K()) {
                RunnableC19060d.m61147d();
            }
        } finally {
        }
    }

    /* renamed from: o */
    public static void m61115o(String str, String str2, String str3, double d11, double d12, double d13) {
        Metric metric;
        AbstractC17461k.m57049f("AppMonitorDelegate", "[updateMeasure]");
        try {
            if (!f55510c || AbstractC17472v.m57097e(str) || AbstractC17472v.m57097e(str2) || (metric = MetricRepo.getRepo().getMetric(str, str2)) == null || metric.getMeasureSet() == null) {
                return;
            }
            metric.getMeasureSet().upateMeasure(new Measure(str3, Double.valueOf(d13), Double.valueOf(d11), Double.valueOf(d12)));
        } catch (Exception unused) {
        }
    }
}
