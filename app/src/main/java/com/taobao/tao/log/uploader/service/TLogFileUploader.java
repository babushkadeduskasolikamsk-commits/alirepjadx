package com.taobao.tao.log.uploader.service;

/* loaded from: classes5.dex */
public interface TLogFileUploader {
    void executeUploadTask(TLogUploadMsg tLogUploadMsg, TLogFileUploaderCallBack tLogFileUploaderCallBack);

    String getBizCode();
}
