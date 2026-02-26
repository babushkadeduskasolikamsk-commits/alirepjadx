package com.aliexpress.module.suggestion.aer;

import android.content.Context;
import com.aliexpress.module.suggestion.aer.dto.AddAttachmentResponseData;
import com.aliexpress.module.suggestion.aer.dto.AddFeedbackResponseData;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.module.suggestion.aer.a */
/* loaded from: classes4.dex */
public interface InterfaceC8095a {

    /* renamed from: com.aliexpress.module.suggestion.aer.a$a */
    public static abstract class a {

        /* renamed from: com.aliexpress.module.suggestion.aer.a$a$a, reason: collision with other inner class name */
        public static final class C23678a extends a {

            /* renamed from: a */
            public final AddAttachmentResponseData f24901a;

            public C23678a(AddAttachmentResponseData addAttachmentResponseData) {
                super(null);
                this.f24901a = addAttachmentResponseData;
            }

            /* renamed from: a */
            public final AddAttachmentResponseData m30385a() {
                return this.f24901a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C23678a) && Intrinsics.areEqual(this.f24901a, ((C23678a) obj).f24901a);
            }

            public int hashCode() {
                AddAttachmentResponseData addAttachmentResponseData = this.f24901a;
                if (addAttachmentResponseData == null) {
                    return 0;
                }
                return addAttachmentResponseData.hashCode();
            }

            public String toString() {
                return "AttachmentSuccess(data=" + this.f24901a + ")";
            }
        }

        /* renamed from: com.aliexpress.module.suggestion.aer.a$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final int f24902a;

            /* renamed from: b */
            public final String f24903b;

            public b(int i11, String str) {
                super(null);
                this.f24902a = i11;
                this.f24903b = str;
            }
        }

        /* renamed from: com.aliexpress.module.suggestion.aer.a$a$c */
        public static final class c extends a {

            /* renamed from: a */
            public final AddFeedbackResponseData f24904a;

            public c(AddFeedbackResponseData addFeedbackResponseData) {
                super(null);
                this.f24904a = addFeedbackResponseData;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && Intrinsics.areEqual(this.f24904a, ((c) obj).f24904a);
            }

            public int hashCode() {
                AddFeedbackResponseData addFeedbackResponseData = this.f24904a;
                if (addFeedbackResponseData == null) {
                    return 0;
                }
                return addFeedbackResponseData.hashCode();
            }

            public String toString() {
                return "FeedbackSuccess(data=" + this.f24904a + ")";
            }
        }

        /* renamed from: com.aliexpress.module.suggestion.aer.a$a$d */
        public static final class d extends a {

            /* renamed from: a */
            public final Exception f24905a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Exception exception) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f24905a = exception;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.areEqual(this.f24905a, ((d) obj).f24905a);
            }

            public int hashCode() {
                return this.f24905a.hashCode();
            }

            public String toString() {
                return "NetworkUnavailable(exception=" + this.f24905a + ")";
            }
        }

        /* renamed from: com.aliexpress.module.suggestion.aer.a$a$e */
        public static final class e extends a {

            /* renamed from: a */
            public final Exception f24906a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Exception exception) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f24906a = exception;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof e) && Intrinsics.areEqual(this.f24906a, ((e) obj).f24906a);
            }

            public int hashCode() {
                return this.f24906a.hashCode();
            }

            public String toString() {
                return "RequestFailed(exception=" + this.f24906a + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    Object mo30372a(String str, Continuation continuation);

    /* renamed from: b */
    Object mo30373b(Context context, String str, String str2, String str3, List list, Continuation continuation);
}
