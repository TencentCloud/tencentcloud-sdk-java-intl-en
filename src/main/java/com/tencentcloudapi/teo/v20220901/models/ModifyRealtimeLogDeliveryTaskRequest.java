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

public class ModifyRealtimeLogDeliveryTaskRequest extends AbstractModel {

    /**
    * <p>Zone ID.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the real-time log shipping task.</p>
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * <p>Name of the real-time log shipping task. It can contain up to 200 characters, including digits, letters, hyphens (-), and underscores (_). If this parameter is not specified, the original configuration is retained.</p>
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>Status of the real-time log shipping task. Valid values:</p><li>enabled: enabled;</li><li>disabled: disabled.</li>If this parameter is not specified, the original configuration is retained.
    */
    @SerializedName("DeliveryStatus")
    @Expose
    private String DeliveryStatus;

    /**
    * <p>List of entities (L7 domain names or L4 proxy instances) corresponding to a real-time log shipping task. Valid value examples:</p><li>L7 domain name: domain.example.com;</li><li>L4 proxy instance: sid-2s69eb5wcms7.</li>If this parameter is not specified, the original configuration is retained.<p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/80690?from_cn_redirect=1">DescribeApplicationProxies</a></p>
    */
    @SerializedName("EntityList")
    @Expose
    private String [] EntityList;

    /**
    * <p>List of preset fields to ship. If this parameter is not specified, the original configuration is retained.</p><p>For valid values, see DescribeLogFields</p>
    */
    @SerializedName("Fields")
    @Expose
    private String [] Fields;

    /**
    * <p>List of custom fields to ship. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names must be unique. Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).</p>
    */
    @SerializedName("CustomFields")
    @Expose
    private CustomField [] CustomFields;

    /**
    * <p>List of custom expression fields to ship. You can customize the field name and value expression for log push to implement personalized real-time log content push. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).<br>**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields takes precedence.</p>
    */
    @SerializedName("CustomExpressionFields")
    @Expose
    private CustomExpressionField [] CustomExpressionFields;

    /**
    * <p>Filter criteria for log shipping. If this parameter is not specified, all logs are shipped.</p>
    */
    @SerializedName("DeliveryConditions")
    @Expose
    private DeliveryCondition [] DeliveryConditions;

    /**
    * <p>Sampling rate in per mille. Valid range: 1-1000. For example, 605 indicates a sampling rate of 60.5%. If this parameter is not specified, the original configuration is retained.</p>
    */
    @SerializedName("Sample")
    @Expose
    private Long Sample;

    /**
    * <p>Output format of log shipping. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If this parameter is not specified, the default format is used. The default format logic is as follows:<ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass in LogFormat.</p>
    */
    @SerializedName("LogFormat")
    @Expose
    private LogFormat LogFormat;

    /**
    * <p>Configuration information of the custom HTTP service. If this parameter is not specified, the original configuration is retained.</p>
    */
    @SerializedName("CustomEndpoint")
    @Expose
    private CustomEndpoint CustomEndpoint;

    /**
    * <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). If this parameter is not specified, the original configuration is retained.</p>
    */
    @SerializedName("S3")
    @Expose
    private S3 S3;

    /**
    * <p>Configuration information of the AWS S3 object storage. If this parameter is not specified, the original configuration is retained.</p>
    */
    @SerializedName("AWSS3")
    @Expose
    private AWSS3 AWSS3;

    /**
     * Get <p>Zone ID.</p> 
     * @return ZoneId <p>Zone ID.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Zone ID.</p>
     * @param ZoneId <p>Zone ID.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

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
     * Get <p>Name of the real-time log shipping task. It can contain up to 200 characters, including digits, letters, hyphens (-), and underscores (_). If this parameter is not specified, the original configuration is retained.</p> 
     * @return TaskName <p>Name of the real-time log shipping task. It can contain up to 200 characters, including digits, letters, hyphens (-), and underscores (_). If this parameter is not specified, the original configuration is retained.</p>
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>Name of the real-time log shipping task. It can contain up to 200 characters, including digits, letters, hyphens (-), and underscores (_). If this parameter is not specified, the original configuration is retained.</p>
     * @param TaskName <p>Name of the real-time log shipping task. It can contain up to 200 characters, including digits, letters, hyphens (-), and underscores (_). If this parameter is not specified, the original configuration is retained.</p>
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>Status of the real-time log shipping task. Valid values:</p><li>enabled: enabled;</li><li>disabled: disabled.</li>If this parameter is not specified, the original configuration is retained. 
     * @return DeliveryStatus <p>Status of the real-time log shipping task. Valid values:</p><li>enabled: enabled;</li><li>disabled: disabled.</li>If this parameter is not specified, the original configuration is retained.
     */
    public String getDeliveryStatus() {
        return this.DeliveryStatus;
    }

    /**
     * Set <p>Status of the real-time log shipping task. Valid values:</p><li>enabled: enabled;</li><li>disabled: disabled.</li>If this parameter is not specified, the original configuration is retained.
     * @param DeliveryStatus <p>Status of the real-time log shipping task. Valid values:</p><li>enabled: enabled;</li><li>disabled: disabled.</li>If this parameter is not specified, the original configuration is retained.
     */
    public void setDeliveryStatus(String DeliveryStatus) {
        this.DeliveryStatus = DeliveryStatus;
    }

    /**
     * Get <p>List of entities (L7 domain names or L4 proxy instances) corresponding to a real-time log shipping task. Valid value examples:</p><li>L7 domain name: domain.example.com;</li><li>L4 proxy instance: sid-2s69eb5wcms7.</li>If this parameter is not specified, the original configuration is retained.<p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/80690?from_cn_redirect=1">DescribeApplicationProxies</a></p> 
     * @return EntityList <p>List of entities (L7 domain names or L4 proxy instances) corresponding to a real-time log shipping task. Valid value examples:</p><li>L7 domain name: domain.example.com;</li><li>L4 proxy instance: sid-2s69eb5wcms7.</li>If this parameter is not specified, the original configuration is retained.<p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/80690?from_cn_redirect=1">DescribeApplicationProxies</a></p>
     */
    public String [] getEntityList() {
        return this.EntityList;
    }

    /**
     * Set <p>List of entities (L7 domain names or L4 proxy instances) corresponding to a real-time log shipping task. Valid value examples:</p><li>L7 domain name: domain.example.com;</li><li>L4 proxy instance: sid-2s69eb5wcms7.</li>If this parameter is not specified, the original configuration is retained.<p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/80690?from_cn_redirect=1">DescribeApplicationProxies</a></p>
     * @param EntityList <p>List of entities (L7 domain names or L4 proxy instances) corresponding to a real-time log shipping task. Valid value examples:</p><li>L7 domain name: domain.example.com;</li><li>L4 proxy instance: sid-2s69eb5wcms7.</li>If this parameter is not specified, the original configuration is retained.<p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/80690?from_cn_redirect=1">DescribeApplicationProxies</a></p>
     */
    public void setEntityList(String [] EntityList) {
        this.EntityList = EntityList;
    }

    /**
     * Get <p>List of preset fields to ship. If this parameter is not specified, the original configuration is retained.</p><p>For valid values, see DescribeLogFields</p> 
     * @return Fields <p>List of preset fields to ship. If this parameter is not specified, the original configuration is retained.</p><p>For valid values, see DescribeLogFields</p>
     */
    public String [] getFields() {
        return this.Fields;
    }

    /**
     * Set <p>List of preset fields to ship. If this parameter is not specified, the original configuration is retained.</p><p>For valid values, see DescribeLogFields</p>
     * @param Fields <p>List of preset fields to ship. If this parameter is not specified, the original configuration is retained.</p><p>For valid values, see DescribeLogFields</p>
     */
    public void setFields(String [] Fields) {
        this.Fields = Fields;
    }

    /**
     * Get <p>List of custom fields to ship. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names must be unique. Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).</p> 
     * @return CustomFields <p>List of custom fields to ship. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names must be unique. Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).</p>
     */
    public CustomField [] getCustomFields() {
        return this.CustomFields;
    }

    /**
     * Set <p>List of custom fields to ship. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names must be unique. Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).</p>
     * @param CustomFields <p>List of custom fields to ship. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names must be unique. Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).</p>
     */
    public void setCustomFields(CustomField [] CustomFields) {
        this.CustomFields = CustomFields;
    }

    /**
     * Get <p>List of custom expression fields to ship. You can customize the field name and value expression for log push to implement personalized real-time log content push. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).<br>**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields takes precedence.</p> 
     * @return CustomExpressionFields <p>List of custom expression fields to ship. You can customize the field name and value expression for log push to implement personalized real-time log content push. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).<br>**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields takes precedence.</p>
     */
    public CustomExpressionField [] getCustomExpressionFields() {
        return this.CustomExpressionFields;
    }

    /**
     * Set <p>List of custom expression fields to ship. You can customize the field name and value expression for log push to implement personalized real-time log content push. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).<br>**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields takes precedence.</p>
     * @param CustomExpressionFields <p>List of custom expression fields to ship. You can customize the field name and value expression for log push to implement personalized real-time log content push. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType=l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to a quota limit. If the quota is insufficient, please [contact us](https://www.tencentcloud.com/online?from_cn_redirect=1-service?from=sales&amp;source=PRESALE).<br>**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields takes precedence.</p>
     */
    public void setCustomExpressionFields(CustomExpressionField [] CustomExpressionFields) {
        this.CustomExpressionFields = CustomExpressionFields;
    }

    /**
     * Get <p>Filter criteria for log shipping. If this parameter is not specified, all logs are shipped.</p> 
     * @return DeliveryConditions <p>Filter criteria for log shipping. If this parameter is not specified, all logs are shipped.</p>
     */
    public DeliveryCondition [] getDeliveryConditions() {
        return this.DeliveryConditions;
    }

    /**
     * Set <p>Filter criteria for log shipping. If this parameter is not specified, all logs are shipped.</p>
     * @param DeliveryConditions <p>Filter criteria for log shipping. If this parameter is not specified, all logs are shipped.</p>
     */
    public void setDeliveryConditions(DeliveryCondition [] DeliveryConditions) {
        this.DeliveryConditions = DeliveryConditions;
    }

    /**
     * Get <p>Sampling rate in per mille. Valid range: 1-1000. For example, 605 indicates a sampling rate of 60.5%. If this parameter is not specified, the original configuration is retained.</p> 
     * @return Sample <p>Sampling rate in per mille. Valid range: 1-1000. For example, 605 indicates a sampling rate of 60.5%. If this parameter is not specified, the original configuration is retained.</p>
     */
    public Long getSample() {
        return this.Sample;
    }

    /**
     * Set <p>Sampling rate in per mille. Valid range: 1-1000. For example, 605 indicates a sampling rate of 60.5%. If this parameter is not specified, the original configuration is retained.</p>
     * @param Sample <p>Sampling rate in per mille. Valid range: 1-1000. For example, 605 indicates a sampling rate of 60.5%. If this parameter is not specified, the original configuration is retained.</p>
     */
    public void setSample(Long Sample) {
        this.Sample = Sample;
    }

    /**
     * Get <p>Output format of log shipping. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If this parameter is not specified, the default format is used. The default format logic is as follows:<ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass in LogFormat.</p> 
     * @return LogFormat <p>Output format of log shipping. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If this parameter is not specified, the default format is used. The default format logic is as follows:<ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass in LogFormat.</p>
     */
    public LogFormat getLogFormat() {
        return this.LogFormat;
    }

    /**
     * Set <p>Output format of log shipping. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If this parameter is not specified, the default format is used. The default format logic is as follows:<ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass in LogFormat.</p>
     * @param LogFormat <p>Output format of log shipping. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If this parameter is not specified, the default format is used. The default format logic is as follows:<ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass in LogFormat.</p>
     */
    public void setLogFormat(LogFormat LogFormat) {
        this.LogFormat = LogFormat;
    }

    /**
     * Get <p>Configuration information of the custom HTTP service. If this parameter is not specified, the original configuration is retained.</p> 
     * @return CustomEndpoint <p>Configuration information of the custom HTTP service. If this parameter is not specified, the original configuration is retained.</p>
     */
    public CustomEndpoint getCustomEndpoint() {
        return this.CustomEndpoint;
    }

    /**
     * Set <p>Configuration information of the custom HTTP service. If this parameter is not specified, the original configuration is retained.</p>
     * @param CustomEndpoint <p>Configuration information of the custom HTTP service. If this parameter is not specified, the original configuration is retained.</p>
     */
    public void setCustomEndpoint(CustomEndpoint CustomEndpoint) {
        this.CustomEndpoint = CustomEndpoint;
    }

    /**
     * Get <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). If this parameter is not specified, the original configuration is retained.</p> 
     * @return S3 <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). If this parameter is not specified, the original configuration is retained.</p>
     */
    public S3 getS3() {
        return this.S3;
    }

    /**
     * Set <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). If this parameter is not specified, the original configuration is retained.</p>
     * @param S3 <p>Configuration information of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). If this parameter is not specified, the original configuration is retained.</p>
     */
    public void setS3(S3 S3) {
        this.S3 = S3;
    }

    /**
     * Get <p>Configuration information of the AWS S3 object storage. If this parameter is not specified, the original configuration is retained.</p> 
     * @return AWSS3 <p>Configuration information of the AWS S3 object storage. If this parameter is not specified, the original configuration is retained.</p>
     */
    public AWSS3 getAWSS3() {
        return this.AWSS3;
    }

    /**
     * Set <p>Configuration information of the AWS S3 object storage. If this parameter is not specified, the original configuration is retained.</p>
     * @param AWSS3 <p>Configuration information of the AWS S3 object storage. If this parameter is not specified, the original configuration is retained.</p>
     */
    public void setAWSS3(AWSS3 AWSS3) {
        this.AWSS3 = AWSS3;
    }

    public ModifyRealtimeLogDeliveryTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyRealtimeLogDeliveryTaskRequest(ModifyRealtimeLogDeliveryTaskRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
        }
        if (source.DeliveryStatus != null) {
            this.DeliveryStatus = new String(source.DeliveryStatus);
        }
        if (source.EntityList != null) {
            this.EntityList = new String[source.EntityList.length];
            for (int i = 0; i < source.EntityList.length; i++) {
                this.EntityList[i] = new String(source.EntityList[i]);
            }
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
        if (source.CustomEndpoint != null) {
            this.CustomEndpoint = new CustomEndpoint(source.CustomEndpoint);
        }
        if (source.S3 != null) {
            this.S3 = new S3(source.S3);
        }
        if (source.AWSS3 != null) {
            this.AWSS3 = new AWSS3(source.AWSS3);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "DeliveryStatus", this.DeliveryStatus);
        this.setParamArraySimple(map, prefix + "EntityList.", this.EntityList);
        this.setParamArraySimple(map, prefix + "Fields.", this.Fields);
        this.setParamArrayObj(map, prefix + "CustomFields.", this.CustomFields);
        this.setParamArrayObj(map, prefix + "CustomExpressionFields.", this.CustomExpressionFields);
        this.setParamArrayObj(map, prefix + "DeliveryConditions.", this.DeliveryConditions);
        this.setParamSimple(map, prefix + "Sample", this.Sample);
        this.setParamObj(map, prefix + "LogFormat.", this.LogFormat);
        this.setParamObj(map, prefix + "CustomEndpoint.", this.CustomEndpoint);
        this.setParamObj(map, prefix + "S3.", this.S3);
        this.setParamObj(map, prefix + "AWSS3.", this.AWSS3);

    }
}

