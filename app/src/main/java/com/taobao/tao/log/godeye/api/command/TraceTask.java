package com.taobao.tao.log.godeye.api.command;

import com.alibaba.fastjson.JSONObject;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import com.taobao.android.tlog.protocol.model.GodeyeInfo;
import com.taobao.android.tlog.protocol.model.request.HeapDumpRequest;
import com.taobao.android.tlog.protocol.model.request.MethodTraceRequest;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.monitor.TLogStage;

/* loaded from: classes5.dex */
public class TraceTask extends GodeyeBaseTask {
    private static final long defaultAllocMemoryLevel = 104857600;
    private static final double defaultThreshold = 0.6d;
    public Long allocMemoryLevel;
    public Boolean allowForeground;
    public Integer bufferSize;
    public String filePath;
    public Integer maxTrys;
    public Integer numTrys;
    public String opCode;
    public String ossEndpoint;
    public String ossObjectKey;
    public String progress;
    public String requestId;
    public Long samplingInterval;
    public String sequence;
    public Double threshold;
    public String uploadId;

    public TraceTask(JSONObject jSONObject) {
        super(jSONObject);
        this.numTrys = 0;
        this.bufferSize = 0;
        this.maxTrys = 3;
        if (jSONObject.containsKey("samplingInterval")) {
            this.samplingInterval = jSONObject.getLong("samplingInterval");
        }
        if (jSONObject.containsKey("maxTrys")) {
            this.maxTrys = jSONObject.getInteger("maxTrys");
        }
        if (jSONObject.containsKey("uploadId")) {
            this.uploadId = jSONObject.getString("uploadId");
        }
        this.progress = TraceProgress.NOT_STARTED.name();
        this.filePath = null;
    }

    public TraceProgress getProgress() {
        return TraceProgress.fromName(this.progress);
    }

    @Override // com.taobao.tao.log.godeye.api.command.GodeyeBaseTask
    public boolean isEmptyTask() {
        return this.start == null;
    }

    public void toTraceTask(GodeyeInfo godeyeInfo) {
        CommandInfo commandInfo = godeyeInfo.commandInfo;
        if (commandInfo == null) {
            return;
        }
        this.opCode = godeyeInfo.commandInfo.opCode;
        this.requestId = godeyeInfo.commandInfo.requestId;
        this.uploadId = godeyeInfo.uploadId;
        if (!commandInfo.opCode.equals("RDWP_METHOD_TRACE_DUMP")) {
            if (commandInfo.opCode.equals("RDWP_HEAP_DUMP")) {
                HeapDumpRequest heapDumpRequest = new HeapDumpRequest();
                try {
                    heapDumpRequest.parse(commandInfo.data, commandInfo);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, "TLOG.TraceTask", e11);
                }
                if (heapDumpRequest.start != null) {
                    this.start = heapDumpRequest.start;
                }
                if (heapDumpRequest.heapSizeThreshold != null) {
                    this.threshold = Double.valueOf(r7.intValue());
                } else {
                    this.threshold = Double.valueOf(defaultThreshold);
                }
                this.allocMemoryLevel = 104857600L;
                return;
            }
            return;
        }
        MethodTraceRequest methodTraceRequest = new MethodTraceRequest();
        try {
            methodTraceRequest.parse(commandInfo.data, commandInfo);
        } catch (Exception e12) {
            e12.printStackTrace();
            TLogInitializer.getInstance().gettLogMonitor().stageError(TLogStage.MSG_HANDLE, "TLOG.TraceTask", e12);
        }
        if (methodTraceRequest.start != null) {
            this.start = methodTraceRequest.start;
        }
        if (methodTraceRequest.stop != null) {
            this.stop = methodTraceRequest.stop;
        }
        this.sequence = godeyeInfo.commandInfo.requestId;
        this.numTrys = 0;
        if (methodTraceRequest.maxTrys != null) {
            this.maxTrys = methodTraceRequest.maxTrys;
        } else {
            this.maxTrys = 0;
        }
        if (methodTraceRequest.samplingInterval != null) {
            this.samplingInterval = methodTraceRequest.samplingInterval;
        }
        this.numTrys = 0;
        if (this.maxTrys.intValue() == 0) {
            this.maxTrys = 3;
        }
        this.filePath = godeyeInfo.filePath;
        if (godeyeInfo.progress != null) {
            this.progress = godeyeInfo.progress;
        }
        if (this.progress == null) {
            this.progress = TraceProgress.NOT_STARTED.name();
        }
        if (godeyeInfo.bufferSize != null) {
            this.bufferSize = godeyeInfo.bufferSize;
        }
        if (this.bufferSize.intValue() == 0) {
            this.bufferSize = Integer.valueOf(UCCore.VERIFY_POLICY_WITH_SHA256);
        }
        if (this.samplingInterval == null) {
            this.samplingInterval = 10000L;
        }
    }

    public TraceTask() {
        this.numTrys = 0;
        this.bufferSize = 0;
        this.maxTrys = 3;
    }
}
