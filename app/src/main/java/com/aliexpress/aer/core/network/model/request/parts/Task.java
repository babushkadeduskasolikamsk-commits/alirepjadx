package com.aliexpress.aer.core.network.model.request.parts;

import com.aliexpress.aer.core.network.model.request.parts.DataType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u000e2\u00020\u0001:\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "getData", "()Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "Get", "Post", "Put", "Delete", "Patch", "Options", "Companion", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Delete;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Get;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Options;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Patch;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Post;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task$Put;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class Task {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final DataType data;

    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Companion;", "", "<init>", "()V", "jsonOrEmptyDataType", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", AgooConstants.MESSAGE_BODY, "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Task.kt\ncom/aliexpress/aer/core/network/model/request/parts/Task$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DataType jsonOrEmptyDataType(@Nullable Object body) {
            return body != null ? new DataType.Json(body) : DataType.EmptyBody.INSTANCE;
        }

        private Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\b\u0016\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Delete;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", AgooConstants.MESSAGE_BODY, "", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class Delete extends Task {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Delete(@NotNull DataType data) {
            super(data, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Delete(@Nullable Object obj, @NotNull DataType data) {
            this(data);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Delete(Object obj, DataType dataType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            obj = (i11 & 1) != 0 ? null : obj;
            this(obj, (i11 & 2) != 0 ? Task.INSTANCE.jsonOrEmptyDataType(obj) : dataType);
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Get;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Get extends Task {
        public Get() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ Get(DataType dataType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? DataType.EmptyBody.INSTANCE : dataType);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Get(@NotNull DataType data) {
            super(data, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }
    }

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Options;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final /* data */ class Options extends Task {

        @NotNull
        public static final Options INSTANCE = new Options();

        private Options() {
            super(DataType.EmptyBody.INSTANCE, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Options);
        }

        public int hashCode() {
            return 1488710055;
        }

        @NotNull
        public String toString() {
            return "Options";
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Patch;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", AgooConstants.MESSAGE_BODY, "", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class Patch extends Task {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Patch(@NotNull DataType data) {
            super(data, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Patch(@NotNull Object body, @NotNull DataType data) {
            this(data);
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        public /* synthetic */ Patch(Object obj, DataType dataType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i11 & 2) != 0 ? new DataType.Json(obj) : dataType);
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Post;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", AgooConstants.MESSAGE_BODY, "", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Post extends Task {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Post(@NotNull DataType data) {
            super(data, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Post(@NotNull Object body, @NotNull DataType data) {
            this(data);
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        public /* synthetic */ Post(Object obj, DataType dataType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i11 & 2) != 0 ? new DataType.Json(obj) : dataType);
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Task$Put;", "Lcom/aliexpress/aer/core/network/model/request/parts/Task;", "data", "Lcom/aliexpress/aer/core/network/model/request/parts/DataType;", "<init>", "(Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", AgooConstants.MESSAGE_BODY, "", "(Ljava/lang/Object;Lcom/aliexpress/aer/core/network/model/request/parts/DataType;)V", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class Put extends Task {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Put(@NotNull DataType data) {
            super(data, null);
            Intrinsics.checkNotNullParameter(data, "data");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Put(@NotNull Object body, @NotNull DataType data) {
            this(data);
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        public /* synthetic */ Put(Object obj, DataType dataType, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i11 & 2) != 0 ? new DataType.Json(obj) : dataType);
        }
    }

    public /* synthetic */ Task(DataType dataType, DefaultConstructorMarker defaultConstructorMarker) {
        this(dataType);
    }

    @NotNull
    public final DataType getData() {
        return this.data;
    }

    private Task(DataType dataType) {
        this.data = dataType;
    }
}
