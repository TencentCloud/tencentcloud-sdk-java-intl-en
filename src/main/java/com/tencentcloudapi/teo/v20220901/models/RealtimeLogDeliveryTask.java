/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RealtimeLogDeliveryTask extends AbstractModel {

    /**
    * <p>ID of the real-time log shipping task.</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Name of the real-time log shipping task.</p>
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>Status of the real-time log shipping task. Valid values: <ul><li>enabled: enabled;</li> <li>disabled: disabled;</li><li>deleted: deleted abnormally. Check whether the push destination can still receive logs normally.</li></ul></p>
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private String DeliveryStatus;

    /**
    * <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: push to Tencent Cloud CLS;</li> <li>custom_endpoint: push to a custom HTTP(S) address;</li> <li>s3: push to an S3-compatible (compatible with the SigV4 authentication algorithm) object storage address;</li><li>aws_s3: push to an AWS S3 bucket address;</li><li>edgeone_logstore: push to the EdgeOne log store as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>.</li><li>log_analysis: push to EdgeOne log analysis.</li></ul></p>
    */
    @SerializedName("TaskType")
    @Expose
    private String TaskType;

    /**
    * <p>List of entities (L7 domain names or layer-4 proxy instances) corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com;</li> <li>Layer-4 proxy instance: sid-2s69eb5wcms7.</li></ul></p>
    */
    @SerializedName("EntityList")
    @Expose
    private String [] EntityList;

    /**
    * <p>Data shipping type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: Layer-4 proxy logs;</li> <li>function: edge function execution logs;</li> <li>web-attack: managed rule logs;</li> <li>domain: site acceleration logs;</li> <li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li> <li>web-bot: Bot management logs.</li></ul></p>
    */
    @SerializedName("LogType")
    @Expose
    private String LogType;

    /**
    * <p>Data shipping region. Valid values: <ul><li>mainland: within the Chinese mainland;</li> <li>overseas: global (excluding the Chinese mainland).</li></ul></p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>List of preset fields to ship.</p>
    */
    @SerializedName("Fields")
    @Expose
    private String [] Fields;

    /**
    * <p>List of custom fields to ship.</p>
    */
    @SerializedName("CustomFields")
    @Expose
    private CustomField [] CustomFields;

    /**
    * <p>List of custom expression fields to ship.</p>
    */
    @SerializedName("CustomExpressionFields")
    @Expose
    private CustomExpressionField [] CustomExpressionFields;

    /**
    * <p>Filter criteria for log shipping.</p>
    */
    @SerializedName("DeliveryConditions")
    @Expose
    private DeliveryCondition [] DeliveryConditions;

    /**
    * <p>Sampling ratio in per mille. Valid range: 1-1000. For example, 605 indicates a sampling ratio of 60.5%.</p>
    */
    @SerializedName("Sample")
    @Expose
    private Long Sample;

    /**
    * <p>Output format of log shipping. If the output parameter is null, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines.</li></ul></p>
    */
    @SerializedName("LogFormat")
    @Expose
    private LogFormat LogFormat;

    /**
    * <p>CLS configuration information.</p>
    */
    @SerializedName("CLS")
    @Expose
    private CLSTopic CLS;

    /**
    * <p>Configuration information of the custom HTTP service.</p>
    */
    @SerializedName("CustomEndpoint")
    @Expose
    private CustomEndpoint CustomEndpoint;

    /**
    * <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm).</p>
    */
    @SerializedName("S3")
    @Expose
    private S3 S3;

    /**
    * <p>Configuration information of AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3.</p>
    */
    @SerializedName("AWSS3")
    @Expose
    private AWSS3 AWSS3;

    /**
    * <p>Configuration information for shipping to the EdgeOne log store. Returned only for tasks with TaskType = edgeone_logstore or TaskType = log_analysis.</p>
    */
    @SerializedName("LogStoreDeliveryInfo")
    @Expose
    private LogStoreDeliveryInfo LogStoreDeliveryInfo;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Update time.</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>ID of the real-time log shipping task.</p> 
     * @return TaskId <p>ID of the real-time log shipping task.</p>
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set <p>ID of the real-time log shipping task.</p>
     * @param TaskId <p>ID of the real-time log shipping task.</p>
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get <p>Name of the real-time log shipping task.</p> 
     * @return TaskName <p>Name of the real-time log shipping task.</p>
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>Name of the real-time log shipping task.</p>
     * @param TaskName <p>Name of the real-time log shipping task.</p>
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>Status of the real-time log shipping task. Valid values: <ul><li>enabled: enabled;</li> <li>disabled: disabled;</li><li>deleted: deleted abnormally. Check whether the push destination can still receive logs normally.</li></ul></p> 
     * @return DeliveryStatus <p>Status of the real-time log shipping task. Valid values: <ul><li>enabled: enabled;</li> <li>disabled: disabled;</li><li>deleted: deleted abnormally. Check whether the push destination can still receive logs normally.</li></ul></p>
     */
    public String getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>Status of the real-time log shipping task. Valid values: <ul><li>enabled: enabled;</li> <li>disabled: disabled;</li><li>deleted: deleted abnormally. Check whether the push destination can still receive logs normally.</li></ul></p>
     * @param DeliveryStatus <p>Status of the real-time log shipping task. Valid values: <ul><li>enabled: enabled;</li> <li>disabled: disabled;</li><li>deleted: deleted abnormally. Check whether the push destination can still receive logs normally.</li></ul></p>
     */
    public void setDeliveryStatus(String DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: push to Tencent Cloud CLS;</li> <li>custom_endpoint: push to a custom HTTP(S) address;</li> <li>s3: push to an S3-compatible (compatible with the SigV4 authentication algorithm) object storage address;</li><li>aws_s3: push to an AWS S3 bucket address;</li><li>edgeone_logstore: push to the EdgeOne log store as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>.</li><li>log_analysis: push to EdgeOne log analysis.</li></ul></p> 
     * @return TaskType <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: push to Tencent Cloud CLS;</li> <li>custom_endpoint: push to a custom HTTP(S) address;</li> <li>s3: push to an S3-compatible (compatible with the SigV4 authentication algorithm) object storage address;</li><li>aws_s3: push to an AWS S3 bucket address;</li><li>edgeone_logstore: push to the EdgeOne log store as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>.</li><li>log_analysis: push to EdgeOne log analysis.</li></ul></p>
     */
    public String getTaskType() {
        return this.TaskType;
    }

    /**
     * Set <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: push to Tencent Cloud CLS;</li> <li>custom_endpoint: push to a custom HTTP(S) address;</li> <li>s3: push to an S3-compatible (compatible with the SigV4 authentication algorithm) object storage address;</li><li>aws_s3: push to an AWS S3 bucket address;</li><li>edgeone_logstore: push to the EdgeOne log store as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>.</li><li>log_analysis: push to EdgeOne log analysis.</li></ul></p>
     * @param TaskType <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: push to Tencent Cloud CLS;</li> <li>custom_endpoint: push to a custom HTTP(S) address;</li> <li>s3: push to an S3-compatible (compatible with the SigV4 authentication algorithm) object storage address;</li><li>aws_s3: push to an AWS S3 bucket address;</li><li>edgeone_logstore: push to the EdgeOne log store as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>.</li><li>log_analysis: push to EdgeOne log analysis.</li></ul></p>
     */
    public void setTaskType(String TaskType) {
        this.TaskType = TaskType;
    }

    /**
     * Get <p>List of entities (L7 domain names or layer-4 proxy instances) corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com;</li> <li>Layer-4 proxy instance: sid-2s69eb5wcms7.</li></ul></p> 
     * @return EntityList <p>List of entities (L7 domain names or layer-4 proxy instances) corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com;</li> <li>Layer-4 proxy instance: sid-2s69eb5wcms7.</li></ul></p>
     */
    public String [] getEntityList() {
        return this.EntityList;
    }

    /**
     * Set <p>List of entities (L7 domain names or layer-4 proxy instances) corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com;</li> <li>Layer-4 proxy instance: sid-2s69eb5wcms7.</li></ul></p>
     * @param EntityList <p>List of entities (L7 domain names or layer-4 proxy instances) corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com;</li> <li>Layer-4 proxy instance: sid-2s69eb5wcms7.</li></ul></p>
     */
    public void setEntityList(String [] EntityList) {
        this.EntityList = EntityList;
    }

    /**
     * Get <p>Data shipping type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: Layer-4 proxy logs;</li> <li>function: edge function execution logs;</li> <li>web-attack: managed rule logs;</li> <li>domain: site acceleration logs;</li> <li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li> <li>web-bot: Bot management logs.</li></ul></p> 
     * @return LogType <p>Data shipping type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: Layer-4 proxy logs;</li> <li>function: edge function execution logs;</li> <li>web-attack: managed rule logs;</li> <li>domain: site acceleration logs;</li> <li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li> <li>web-bot: Bot management logs.</li></ul></p>
     */
    public String getLogType() {
        return this.LogType;
    }

    /**
     * Set <p>Data shipping type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: Layer-4 proxy logs;</li> <li>function: edge function execution logs;</li> <li>web-attack: managed rule logs;</li> <li>domain: site acceleration logs;</li> <li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li> <li>web-bot: Bot management logs.</li></ul></p>
     * @param LogType <p>Data shipping type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: Layer-4 proxy logs;</li> <li>function: edge function execution logs;</li> <li>web-attack: managed rule logs;</li> <li>domain: site acceleration logs;</li> <li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li> <li>web-bot: Bot management logs.</li></ul></p>
     */
    public void setLogType(String LogType) {
        this.LogType = LogType;
    }

    /**
     * Get <p>Data shipping region. Valid values: <ul><li>mainland: within the Chinese mainland;</li> <li>overseas: global (excluding the Chinese mainland).</li></ul></p> 
     * @return Area <p>Data shipping region. Valid values: <ul><li>mainland: within the Chinese mainland;</li> <li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>Data shipping region. Valid values: <ul><li>mainland: within the Chinese mainland;</li> <li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     * @param Area <p>Data shipping region. Valid values: <ul><li>mainland: within the Chinese mainland;</li> <li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>List of preset fields to ship.</p> 
     * @return Fields <p>List of preset fields to ship.</p>
     */
    public String [] getFields() {
        return this.Fields;
    }

    /**
     * Set <p>List of preset fields to ship.</p>
     * @param Fields <p>List of preset fields to ship.</p>
     */
    public void setFields(String [] Fields) {
        this.Fields = Fields;
    }

    /**
     * Get <p>List of custom fields to ship.</p> 
     * @return CustomFields <p>List of custom fields to ship.</p>
     */
    public CustomField [] getCustomFields() {
        return this.CustomFields;
    }

    /**
     * Set <p>List of custom fields to ship.</p>
     * @param CustomFields <p>List of custom fields to ship.</p>
     */
    public void setCustomFields(CustomField [] CustomFields) {
        this.CustomFields = CustomFields;
    }

    /**
     * Get <p>List of custom expression fields to ship.</p> 
     * @return CustomExpressionFields <p>List of custom expression fields to ship.</p>
     */
    public CustomExpressionField [] getCustomExpressionFields() {
        return this.CustomExpressionFields;
    }

    /**
     * Set <p>List of custom expression fields to ship.</p>
     * @param CustomExpressionFields <p>List of custom expression fields to ship.</p>
     */
    public void setCustomExpressionFields(CustomExpressionField [] CustomExpressionFields) {
        this.CustomExpressionFields = CustomExpressionFields;
    }

    /**
     * Get <p>Filter criteria for log shipping.</p> 
     * @return DeliveryConditions <p>Filter criteria for log shipping.</p>
     */
    public DeliveryCondition [] getDeliveryConditions() {
        return this.DeliveryConditions;
    }

    /**
     * Set <p>Filter criteria for log shipping.</p>
     * @param DeliveryConditions <p>Filter criteria for log shipping.</p>
     */
    public void setDeliveryConditions(DeliveryCondition [] DeliveryConditions) {
        this.DeliveryConditions = DeliveryConditions;
    }

    /**
     * Get <p>Sampling ratio in per mille. Valid range: 1-1000. For example, 605 indicates a sampling ratio of 60.5%.</p> 
     * @return Sample <p>Sampling ratio in per mille. Valid range: 1-1000. For example, 605 indicates a sampling ratio of 60.5%.</p>
     */
    public Long getSample() {
        return this.Sample;
    }

    /**
     * Set <p>Sampling ratio in per mille. Valid range: 1-1000. For example, 605 indicates a sampling ratio of 60.5%.</p>
     * @param Sample <p>Sampling ratio in per mille. Valid range: 1-1000. For example, 605 indicates a sampling ratio of 60.5%.</p>
     */
    public void setSample(Long Sample) {
        this.Sample = Sample;
    }

    /**
     * Get <p>Output format of log shipping. If the output parameter is null, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines.</li></ul></p> 
     * @return LogFormat <p>Output format of log shipping. If the output parameter is null, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines.</li></ul></p>
     */
    public LogFormat getLogFormat() {
        return this.LogFormat;
    }

    /**
     * Set <p>Output format of log shipping. If the output parameter is null, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines.</li></ul></p>
     * @param LogFormat <p>Output format of log shipping. If the output parameter is null, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines.</li></ul></p>
     */
    public void setLogFormat(LogFormat LogFormat) {
        this.LogFormat = LogFormat;
    }

    /**
     * Get <p>CLS configuration information.</p> 
     * @return CLS <p>CLS configuration information.</p>
     */
    public CLSTopic getCLS() {
        return this.CLS;
    }

    /**
     * Set <p>CLS configuration information.</p>
     * @param CLS <p>CLS configuration information.</p>
     */
    public void setCLS(CLSTopic CLS) {
        this.CLS = CLS;
    }

    /**
     * Get <p>Configuration information of the custom HTTP service.</p> 
     * @return CustomEndpoint <p>Configuration information of the custom HTTP service.</p>
     */
    public CustomEndpoint getCustomEndpoint() {
        return this.CustomEndpoint;
    }

    /**
     * Set <p>Configuration information of the custom HTTP service.</p>
     * @param CustomEndpoint <p>Configuration information of the custom HTTP service.</p>
     */
    public void setCustomEndpoint(CustomEndpoint CustomEndpoint) {
        this.CustomEndpoint = CustomEndpoint;
    }

    /**
     * Get <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm).</p> 
     * @return S3 <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm).</p>
     */
    public S3 getS3() {
        return this.S3;
    }

    /**
     * Set <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm).</p>
     * @param S3 <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm).</p>
     */
    public void setS3(S3 S3) {
        this.S3 = S3;
    }

    /**
     * Get <p>Configuration information of AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3.</p> 
     * @return AWSS3 <p>Configuration information of AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3.</p>
     */
    public AWSS3 getAWSS3() {
        return this.AWSS3;
    }

    /**
     * Set <p>Configuration information of AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3.</p>
     * @param AWSS3 <p>Configuration information of AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3.</p>
     */
    public void setAWSS3(AWSS3 AWSS3) {
        this.AWSS3 = AWSS3;
    }

    /**
     * Get <p>Configuration information for shipping to the EdgeOne log store. Returned only for tasks with TaskType = edgeone_logstore or TaskType = log_analysis.</p> 
     * @return LogStoreDeliveryInfo <p>Configuration information for shipping to the EdgeOne log store. Returned only for tasks with TaskType = edgeone_logstore or TaskType = log_analysis.</p>
     */
    public LogStoreDeliveryInfo getLogStoreDeliveryInfo() {
        return this.LogStoreDeliveryInfo;
    }

    /**
     * Set <p>Configuration information for shipping to the EdgeOne log store. Returned only for tasks with TaskType = edgeone_logstore or TaskType = log_analysis.</p>
     * @param LogStoreDeliveryInfo <p>Configuration information for shipping to the EdgeOne log store. Returned only for tasks with TaskType = edgeone_logstore or TaskType = log_analysis.</p>
     */
    public void setLogStoreDeliveryInfo(LogStoreDeliveryInfo LogStoreDeliveryInfo) {
        this.LogStoreDeliveryInfo = LogStoreDeliveryInfo;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreateTime <p>Creation time.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreateTime <p>Creation time.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Update time.</p> 
     * @return UpdateTime <p>Update time.</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Update time.</p>
     * @param UpdateTime <p>Update time.</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public RealtimeLogDeliveryTask() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RealtimeLogDeliveryTask(RealtimeLogDeliveryTask source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new String(source.DeliveryStatus);
        }
        if (source.TaskType != null) {
            this.TaskType = new String(source.TaskType);
        }
        if (source.EntityList != null) {
            this.EntityList = new String[source.EntityList.length];
            for (int i = 0; i < source.EntityList.length; i++) {
                this.EntityList[i] = new String(source.EntityList[i]);
            }
        }
        if (source.LogType != null) {
            this.LogType = new String(source.LogType);
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.Fields != null) {
            this.Fields = new String[source.Fields.length];
            for (int i = 0; i < source.Fields.length; i++) {
                this.Fields[i] = new String(source.Fields[i]);
            }
        }
        if (source.CustomFields != null) {
            this.CustomFields = new CustomField[source.CustomFields.length];
            for (int i = 0; i < source.CustomFields.length; i++) {
                this.CustomFields[i] = new CustomField(source.CustomFields[i]);
            }
        }
        if (source.CustomExpressionFields != null) {
            this.CustomExpressionFields = new CustomExpressionField[source.CustomExpressionFields.length];
            for (int i = 0; i < source.CustomExpressionFields.length; i++) {
                this.CustomExpressionFields[i] = new CustomExpressionField(source.CustomExpressionFields[i]);
            }
        }
        if (source.DeliveryConditions != null) {
            this.DeliveryConditions = new DeliveryCondition[source.DeliveryConditions.length];
            for (int i = 0; i < source.DeliveryConditions.length; i++) {
                this.DeliveryConditions[i] = new DeliveryCondition(source.DeliveryConditions[i]);
            }
        }
        if (source.Sample != null) {
            this.Sample = new Long(source.Sample);
        }
        if (source.LogFormat != null) {
            this.LogFormat = new LogFormat(source.LogFormat);
        }
        if (source.CLS != null) {
            this.CLS = new CLSTopic(source.CLS);
        }
        if (source.CustomEndpoint != null) {
            this.CustomEndpoint = new CustomEndpoint(source.CustomEndpoint);
        }
        if (source.S3 != null) {
            this.S3 = new S3(source.S3);
        }
        if (source.AWSS3 != null) {
            this.AWSS3 = new AWSS3(source.AWSS3);
        }
        if (source.LogStoreDeliveryInfo != null) {
            this.LogStoreDeliveryInfo = new LogStoreDeliveryInfo(source.LogStoreDeliveryInfo);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamSimple(map, prefix + "TaskType", this.TaskType);
        this.setParamArraySimple(map, prefix + "EntityList.", this.EntityList);
        this.setParamSimple(map, prefix + "LogType", this.LogType);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamArraySimple(map, prefix + "Fields.", this.Fields);
        this.setParamArrayObj(map, prefix + "CustomFields.", this.CustomFields);
        this.setParamArrayObj(map, prefix + "CustomExpressionFields.", this.CustomExpressionFields);
        this.setParamArrayObj(map, prefix + "DeliveryConditions.", this.DeliveryConditions);
        this.setParamSimple(map, prefix + "Sample", this.Sample);
        this.setParamObj(map, prefix + "LogFormat.", this.LogFormat);
        this.setParamObj(map, prefix + "CLS.", this.CLS);
        this.setParamObj(map, prefix + "CustomEndpoint.", this.CustomEndpoint);
        this.setParamObj(map, prefix + "S3.", this.S3);
        this.setParamObj(map, prefix + "AWSS3.", this.AWSS3);
        this.setParamObj(map, prefix + "LogStoreDeliveryInfo.", this.LogStoreDeliveryInfo);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}

