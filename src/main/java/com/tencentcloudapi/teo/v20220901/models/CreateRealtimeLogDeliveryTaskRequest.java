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

public class CreateRealtimeLogDeliveryTaskRequest extends AbstractModel {

    /**
    * <p>Site ID.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Data delivery region. Valid values: <ul><li>mainland: within the Chinese mainland;</li><li>overseas: global (excluding the Chinese mainland).</li></ul></p>
    */
    @SerializedName("Area")
    @Expose
    private String Area;

    /**
    * <p>Data delivery type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: L4 proxy logs;</li><li>function: edge function runtime logs;</li><li>web-attack: managed rule logs;</li></ul>The following log types are merged into l7-access-logs and no longer support new additions:</p><ul><li>domain: site acceleration logs;</li><li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li><li>web-bot: Bot management logs.</li></ul>
    */
    @SerializedName("LogType")
    @Expose
    private String LogType;

    /**
    * <p>Name of the real-time log shipping task. It can contain digits, letters, hyphens (-), and underscores (_), and can contain up to 200 characters.</p>
    */
    @SerializedName("TaskName")
    @Expose
    private String TaskName;

    /**
    * <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: Push to Tencent Cloud CLS;</li><li>custom_endpoint: Push to a custom HTTP(S) endpoint;</li><li>s3: Push to an S3-compatible object storage endpoint (compatible with the SigV4 authentication algorithm). This task type is not supported when <code>LogType = web-attack</code>;</li><li>aws_s3: Push to an AWS S3 bucket endpoint, authorized through an IAM role without long-term credentials. This applies only to AWS native S3;</li><li>log_analysis: Push to EdgeOne log analysis. This is supported only when <code>LogType = l7-access-logs</code> or <code>web-attack</code>.</li></ul></p>
    */
    @SerializedName("TaskType")
    @Expose
    private String TaskType;

    /**
    * <p>List of entities corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com</li><li>L4 proxy instance: sid-2s69eb5wcms7</li><li>Edge function instance: test-zone-2mxigizoh9l9-1257626257</li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/103413?from_cn_redirect=1">DescribeL4Proxy</a></p>
    */
    @SerializedName("EntityList")
    @Expose
    private String [] EntityList;

    /**
    * <p>List of preset fields to deliver. For valid values, see: <ul><li><a href="https://www.tencentcloud.com/document/product/1552/105791?from_cn_redirect=1">L7 access logs (site acceleration logs)</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/105792?from_cn_redirect=1">L4 proxy logs</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/115585?from_cn_redirect=1">Edge function runtime logs</a></li></ul></p><p>For valid values, see DescribeLogFields</p>
    */
    @SerializedName("Fields")
    @Expose
    private String [] Fields;

    /**
    * <p>List of custom fields to deliver. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names cannot be duplicated. Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).</p>
    */
    @SerializedName("CustomFields")
    @Expose
    private CustomField [] CustomFields;

    /**
    * List of custom expression fields to deliver. You can customize the log field names and value expressions to deliver personalized real-time log content. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).
**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields prevails.</p>
    */
    @SerializedName("CustomExpressionFields")
    @Expose
    private CustomExpressionField [] CustomExpressionFields;

    /**
    * <p>Filter criteria for log delivery. If not specified, all logs are delivered.</p>
    */
    @SerializedName("DeliveryConditions")
    @Expose
    private DeliveryCondition [] DeliveryConditions;

    /**
    * <p>Sampling ratio in per mille. Valid values: 1-1000. For example, 605 indicates a sampling ratio of 60.5%. If not specified, the sampling ratio is 100%.</p>
    */
    @SerializedName("Sample")
    @Expose
    private Long Sample;

    /**
    * <p>Output format of log delivery. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If not specified, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3 or aws_s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass LogFormat.</p>
    */
    @SerializedName("LogFormat")
    @Expose
    private LogFormat LogFormat;

    /**
    * <p>CLS configuration. This parameter is required when TaskType is cls.</p>
    */
    @SerializedName("CLS")
    @Expose
    private CLSTopic CLS;

    /**
    * <p>Configuration of the custom HTTP service. This parameter is required when TaskType is custom_endpoint.</p>
    */
    @SerializedName("CustomEndpoint")
    @Expose
    private CustomEndpoint CustomEndpoint;

    /**
    * <p>Configuration of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). This parameter is required when TaskType is s3.</p>
    */
    @SerializedName("S3")
    @Expose
    private S3 S3;

    /**
    * <p>Configuration of the AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3. This parameter is required when TaskType is aws_s3.</p>
    */
    @SerializedName("AWSS3")
    @Expose
    private AWSS3 AWSS3;

    /**
    * <p>Configuration for delivering logs to the EdgeOne log store, which serves as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>. This parameter is required when <code>TaskType</code> = <code>edgeone_logstore</code>.<br>The specified log store can be the log store of any site under the current account for which you have permissions. Cross-site log store delivery is allowed.<br>You can query the log stores you own through <code>DescribeLogStores</code>. Only log stores with the same <code>LogType</code> + <code>Area</code> as the current delivery task can be selected as the delivery target.<br>If no log store is available, create one through the <code>CreateLogStore</code> API first.</p>
    */
    @SerializedName("LogStoreDeliveryInfo")
    @Expose
    private LogStoreDeliveryInfo LogStoreDeliveryInfo;

    /**
     * Get <p>Site ID.</p> 
     * @return ZoneId <p>Site ID.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Site ID.</p>
     * @param ZoneId <p>Site ID.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Data delivery region. Valid values: <ul><li>mainland: within the Chinese mainland;</li><li>overseas: global (excluding the Chinese mainland).</li></ul></p> 
     * @return Area <p>Data delivery region. Valid values: <ul><li>mainland: within the Chinese mainland;</li><li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     */
    public String getArea() {
        return this.Area;
    }

    /**
     * Set <p>Data delivery region. Valid values: <ul><li>mainland: within the Chinese mainland;</li><li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     * @param Area <p>Data delivery region. Valid values: <ul><li>mainland: within the Chinese mainland;</li><li>overseas: global (excluding the Chinese mainland).</li></ul></p>
     */
    public void setArea(String Area) {
        this.Area = Area;
    }

    /**
     * Get <p>Data delivery type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: L4 proxy logs;</li><li>function: edge function runtime logs;</li><li>web-attack: managed rule logs;</li></ul>The following log types are merged into l7-access-logs and no longer support new additions:</p><ul><li>domain: site acceleration logs;</li><li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li><li>web-bot: Bot management logs.</li></ul> 
     * @return LogType <p>Data delivery type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: L4 proxy logs;</li><li>function: edge function runtime logs;</li><li>web-attack: managed rule logs;</li></ul>The following log types are merged into l7-access-logs and no longer support new additions:</p><ul><li>domain: site acceleration logs;</li><li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li><li>web-bot: Bot management logs.</li></ul>
     */
    public String getLogType() {
        return this.LogType;
    }

    /**
     * Set <p>Data delivery type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: L4 proxy logs;</li><li>function: edge function runtime logs;</li><li>web-attack: managed rule logs;</li></ul>The following log types are merged into l7-access-logs and no longer support new additions:</p><ul><li>domain: site acceleration logs;</li><li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li><li>web-bot: Bot management logs.</li></ul>
     * @param LogType <p>Data delivery type. Valid values: <ul><li>l7-access-logs: L7 access logs;</li><li>application: L4 proxy logs;</li><li>function: edge function runtime logs;</li><li>web-attack: managed rule logs;</li></ul>The following log types are merged into l7-access-logs and no longer support new additions:</p><ul><li>domain: site acceleration logs;</li><li>web-rateLiming: rate limiting and CC attack defense logs;</li><li>web-rule: custom rule logs;</li><li>web-bot: Bot management logs.</li></ul>
     */
    public void setLogType(String LogType) {
        this.LogType = LogType;
    }

    /**
     * Get <p>Name of the real-time log shipping task. It can contain digits, letters, hyphens (-), and underscores (_), and can contain up to 200 characters.</p> 
     * @return TaskName <p>Name of the real-time log shipping task. It can contain digits, letters, hyphens (-), and underscores (_), and can contain up to 200 characters.</p>
     */
    public String getTaskName() {
        return this.TaskName;
    }

    /**
     * Set <p>Name of the real-time log shipping task. It can contain digits, letters, hyphens (-), and underscores (_), and can contain up to 200 characters.</p>
     * @param TaskName <p>Name of the real-time log shipping task. It can contain digits, letters, hyphens (-), and underscores (_), and can contain up to 200 characters.</p>
     */
    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    /**
     * Get <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: Push to Tencent Cloud CLS;</li><li>custom_endpoint: Push to a custom HTTP(S) endpoint;</li><li>s3: Push to an S3-compatible object storage endpoint (compatible with the SigV4 authentication algorithm). This task type is not supported when <code>LogType = web-attack</code>;</li><li>aws_s3: Push to an AWS S3 bucket endpoint, authorized through an IAM role without long-term credentials. This applies only to AWS native S3;</li><li>log_analysis: Push to EdgeOne log analysis. This is supported only when <code>LogType = l7-access-logs</code> or <code>web-attack</code>.</li></ul></p> 
     * @return TaskType <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: Push to Tencent Cloud CLS;</li><li>custom_endpoint: Push to a custom HTTP(S) endpoint;</li><li>s3: Push to an S3-compatible object storage endpoint (compatible with the SigV4 authentication algorithm). This task type is not supported when <code>LogType = web-attack</code>;</li><li>aws_s3: Push to an AWS S3 bucket endpoint, authorized through an IAM role without long-term credentials. This applies only to AWS native S3;</li><li>log_analysis: Push to EdgeOne log analysis. This is supported only when <code>LogType = l7-access-logs</code> or <code>web-attack</code>.</li></ul></p>
     */
    public String getTaskType() {
        return this.TaskType;
    }

    /**
     * Set <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: Push to Tencent Cloud CLS;</li><li>custom_endpoint: Push to a custom HTTP(S) endpoint;</li><li>s3: Push to an S3-compatible object storage endpoint (compatible with the SigV4 authentication algorithm). This task type is not supported when <code>LogType = web-attack</code>;</li><li>aws_s3: Push to an AWS S3 bucket endpoint, authorized through an IAM role without long-term credentials. This applies only to AWS native S3;</li><li>log_analysis: Push to EdgeOne log analysis. This is supported only when <code>LogType = l7-access-logs</code> or <code>web-attack</code>.</li></ul></p>
     * @param TaskType <p>Type of the real-time log shipping task. Valid values: <ul><li>cls: Push to Tencent Cloud CLS;</li><li>custom_endpoint: Push to a custom HTTP(S) endpoint;</li><li>s3: Push to an S3-compatible object storage endpoint (compatible with the SigV4 authentication algorithm). This task type is not supported when <code>LogType = web-attack</code>;</li><li>aws_s3: Push to an AWS S3 bucket endpoint, authorized through an IAM role without long-term credentials. This applies only to AWS native S3;</li><li>log_analysis: Push to EdgeOne log analysis. This is supported only when <code>LogType = l7-access-logs</code> or <code>web-attack</code>.</li></ul></p>
     */
    public void setTaskType(String TaskType) {
        this.TaskType = TaskType;
    }

    /**
     * Get <p>List of entities corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com</li><li>L4 proxy instance: sid-2s69eb5wcms7</li><li>Edge function instance: test-zone-2mxigizoh9l9-1257626257</li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/103413?from_cn_redirect=1">DescribeL4Proxy</a></p> 
     * @return EntityList <p>List of entities corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com</li><li>L4 proxy instance: sid-2s69eb5wcms7</li><li>Edge function instance: test-zone-2mxigizoh9l9-1257626257</li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/103413?from_cn_redirect=1">DescribeL4Proxy</a></p>
     */
    public String [] getEntityList() {
        return this.EntityList;
    }

    /**
     * Set <p>List of entities corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com</li><li>L4 proxy instance: sid-2s69eb5wcms7</li><li>Edge function instance: test-zone-2mxigizoh9l9-1257626257</li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/103413?from_cn_redirect=1">DescribeL4Proxy</a></p>
     * @param EntityList <p>List of entities corresponding to the real-time log shipping task. Valid value examples: <ul><li>L7 domain name: domain.example.com</li><li>L4 proxy instance: sid-2s69eb5wcms7</li><li>Edge function instance: test-zone-2mxigizoh9l9-1257626257</li></ul></p><p>For valid values, see <a href="https://www.tencentcloud.com/document/api/1552/103413?from_cn_redirect=1">DescribeL4Proxy</a></p>
     */
    public void setEntityList(String [] EntityList) {
        this.EntityList = EntityList;
    }

    /**
     * Get <p>List of preset fields to deliver. For valid values, see: <ul><li><a href="https://www.tencentcloud.com/document/product/1552/105791?from_cn_redirect=1">L7 access logs (site acceleration logs)</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/105792?from_cn_redirect=1">L4 proxy logs</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/115585?from_cn_redirect=1">Edge function runtime logs</a></li></ul></p><p>For valid values, see DescribeLogFields</p> 
     * @return Fields <p>List of preset fields to deliver. For valid values, see: <ul><li><a href="https://www.tencentcloud.com/document/product/1552/105791?from_cn_redirect=1">L7 access logs (site acceleration logs)</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/105792?from_cn_redirect=1">L4 proxy logs</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/115585?from_cn_redirect=1">Edge function runtime logs</a></li></ul></p><p>For valid values, see DescribeLogFields</p>
     */
    public String [] getFields() {
        return this.Fields;
    }

    /**
     * Set <p>List of preset fields to deliver. For valid values, see: <ul><li><a href="https://www.tencentcloud.com/document/product/1552/105791?from_cn_redirect=1">L7 access logs (site acceleration logs)</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/105792?from_cn_redirect=1">L4 proxy logs</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/115585?from_cn_redirect=1">Edge function runtime logs</a></li></ul></p><p>For valid values, see DescribeLogFields</p>
     * @param Fields <p>List of preset fields to deliver. For valid values, see: <ul><li><a href="https://www.tencentcloud.com/document/product/1552/105791?from_cn_redirect=1">L7 access logs (site acceleration logs)</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/105792?from_cn_redirect=1">L4 proxy logs</a></li><li><a href="https://www.tencentcloud.com/document/product/1552/115585?from_cn_redirect=1">Edge function runtime logs</a></li></ul></p><p>For valid values, see DescribeLogFields</p>
     */
    public void setFields(String [] Fields) {
        this.Fields = Fields;
    }

    /**
     * Get <p>List of custom fields to deliver. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names cannot be duplicated. Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).</p> 
     * @return CustomFields <p>List of custom fields to deliver. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names cannot be duplicated. Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).</p>
     */
    public CustomField [] getCustomFields() {
        return this.CustomFields;
    }

    /**
     * Set <p>List of custom fields to deliver. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names cannot be duplicated. Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).</p>
     * @param CustomFields <p>List of custom fields to deliver. You can extract specified content from HTTP request headers, response headers, cookies, and request bodies.<br>Custom field names cannot be duplicated. Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).</p>
     */
    public void setCustomFields(CustomField [] CustomFields) {
        this.CustomFields = CustomFields;
    }

    /**
     * Get List of custom expression fields to deliver. You can customize the log field names and value expressions to deliver personalized real-time log content. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).
**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields prevails.</p> 
     * @return CustomExpressionFields List of custom expression fields to deliver. You can customize the log field names and value expressions to deliver personalized real-time log content. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).
**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields prevails.</p>
     */
    public CustomExpressionField [] getCustomExpressionFields() {
        return this.CustomExpressionFields;
    }

    /**
     * Set List of custom expression fields to deliver. You can customize the log field names and value expressions to deliver personalized real-time log content. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).
**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields prevails.</p>
     * @param CustomExpressionFields List of custom expression fields to deliver. You can customize the log field names and value expressions to deliver personalized real-time log content. For details, see [Custom log field expressions](https://www.tencentcloud.com/document/product/1552/105794?from_cn_redirect=1).<br>Custom fields can be added only for L7 access logs (LogType= l7-access-logs or domain).<br>The number of custom fields that can be configured is subject to quota limits. If the quota is insufficient, [contact us](https://www.tencentcloud.com/zh/contact-us).
**Note**: If a field in CustomExpressionFields has the same name as a field in Fields or CustomFields, the value in CustomExpressionFields prevails.</p>
     */
    public void setCustomExpressionFields(CustomExpressionField [] CustomExpressionFields) {
        this.CustomExpressionFields = CustomExpressionFields;
    }

    /**
     * Get <p>Filter criteria for log delivery. If not specified, all logs are delivered.</p> 
     * @return DeliveryConditions <p>Filter criteria for log delivery. If not specified, all logs are delivered.</p>
     */
    public DeliveryCondition [] getDeliveryConditions() {
        return this.DeliveryConditions;
    }

    /**
     * Set <p>Filter criteria for log delivery. If not specified, all logs are delivered.</p>
     * @param DeliveryConditions <p>Filter criteria for log delivery. If not specified, all logs are delivered.</p>
     */
    public void setDeliveryConditions(DeliveryCondition [] DeliveryConditions) {
        this.DeliveryConditions = DeliveryConditions;
    }

    /**
     * Get <p>Sampling ratio in per mille. Valid values: 1-1000. For example, 605 indicates a sampling ratio of 60.5%. If not specified, the sampling ratio is 100%.</p> 
     * @return Sample <p>Sampling ratio in per mille. Valid values: 1-1000. For example, 605 indicates a sampling ratio of 60.5%. If not specified, the sampling ratio is 100%.</p>
     */
    public Long getSample() {
        return this.Sample;
    }

    /**
     * Set <p>Sampling ratio in per mille. Valid values: 1-1000. For example, 605 indicates a sampling ratio of 60.5%. If not specified, the sampling ratio is 100%.</p>
     * @param Sample <p>Sampling ratio in per mille. Valid values: 1-1000. For example, 605 indicates a sampling ratio of 60.5%. If not specified, the sampling ratio is 100%.</p>
     */
    public void setSample(Long Sample) {
        this.Sample = Sample;
    }

    /**
     * Get <p>Output format of log delivery. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If not specified, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3 or aws_s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass LogFormat.</p> 
     * @return LogFormat <p>Output format of log delivery. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If not specified, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3 or aws_s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass LogFormat.</p>
     */
    public LogFormat getLogFormat() {
        return this.LogFormat;
    }

    /**
     * Set <p>Output format of log delivery. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If not specified, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3 or aws_s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass LogFormat.</p>
     * @param LogFormat <p>Output format of log delivery. For details, see <a href="https://www.tencentcloud.com/document/product/1552/110448?from_cn_redirect=1">Custom log output format</a>. If not specified, the default format is used. The default format logic is as follows: <ul><li>When TaskType is custom_endpoint, the default format is an array of multiple JSON objects, each of which is a log;</li><li>When TaskType is s3 or aws_s3, the default format is JSON Lines;</li></ul>In particular, when TaskType is cls or log_analysis, the value of LogFormat.FormatType can only be json, and other parameters in LogFormat will be ignored. It is recommended not to pass LogFormat.</p>
     */
    public void setLogFormat(LogFormat LogFormat) {
        this.LogFormat = LogFormat;
    }

    /**
     * Get <p>CLS configuration. This parameter is required when TaskType is cls.</p> 
     * @return CLS <p>CLS configuration. This parameter is required when TaskType is cls.</p>
     */
    public CLSTopic getCLS() {
        return this.CLS;
    }

    /**
     * Set <p>CLS configuration. This parameter is required when TaskType is cls.</p>
     * @param CLS <p>CLS configuration. This parameter is required when TaskType is cls.</p>
     */
    public void setCLS(CLSTopic CLS) {
        this.CLS = CLS;
    }

    /**
     * Get <p>Configuration of the custom HTTP service. This parameter is required when TaskType is custom_endpoint.</p> 
     * @return CustomEndpoint <p>Configuration of the custom HTTP service. This parameter is required when TaskType is custom_endpoint.</p>
     */
    public CustomEndpoint getCustomEndpoint() {
        return this.CustomEndpoint;
    }

    /**
     * Set <p>Configuration of the custom HTTP service. This parameter is required when TaskType is custom_endpoint.</p>
     * @param CustomEndpoint <p>Configuration of the custom HTTP service. This parameter is required when TaskType is custom_endpoint.</p>
     */
    public void setCustomEndpoint(CustomEndpoint CustomEndpoint) {
        this.CustomEndpoint = CustomEndpoint;
    }

    /**
     * Get <p>Configuration of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). This parameter is required when TaskType is s3.</p> 
     * @return S3 <p>Configuration of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). This parameter is required when TaskType is s3.</p>
     */
    public S3 getS3() {
        return this.S3;
    }

    /**
     * Set <p>Configuration of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). This parameter is required when TaskType is s3.</p>
     * @param S3 <p>Configuration of the S3-compatible object storage (compatible with the SigV4 authentication algorithm). This parameter is required when TaskType is s3.</p>
     */
    public void setS3(S3 S3) {
        this.S3 = S3;
    }

    /**
     * Get <p>Configuration of the AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3. This parameter is required when TaskType is aws_s3.</p> 
     * @return AWSS3 <p>Configuration of the AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3. This parameter is required when TaskType is aws_s3.</p>
     */
    public AWSS3 getAWSS3() {
        return this.AWSS3;
    }

    /**
     * Set <p>Configuration of the AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3. This parameter is required when TaskType is aws_s3.</p>
     * @param AWSS3 <p>Configuration of the AWS S3 object storage. IAM role authorization is used, eliminating the need for long-term keys. This applies only to AWS native S3. This parameter is required when TaskType is aws_s3.</p>
     */
    public void setAWSS3(AWSS3 AWSS3) {
        this.AWSS3 = AWSS3;
    }

    /**
     * Get <p>Configuration for delivering logs to the EdgeOne log store, which serves as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>. This parameter is required when <code>TaskType</code> = <code>edgeone_logstore</code>.<br>The specified log store can be the log store of any site under the current account for which you have permissions. Cross-site log store delivery is allowed.<br>You can query the log stores you own through <code>DescribeLogStores</code>. Only log stores with the same <code>LogType</code> + <code>Area</code> as the current delivery task can be selected as the delivery target.<br>If no log store is available, create one through the <code>CreateLogStore</code> API first.</p> 
     * @return LogStoreDeliveryInfo <p>Configuration for delivering logs to the EdgeOne log store, which serves as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>. This parameter is required when <code>TaskType</code> = <code>edgeone_logstore</code>.<br>The specified log store can be the log store of any site under the current account for which you have permissions. Cross-site log store delivery is allowed.<br>You can query the log stores you own through <code>DescribeLogStores</code>. Only log stores with the same <code>LogType</code> + <code>Area</code> as the current delivery task can be selected as the delivery target.<br>If no log store is available, create one through the <code>CreateLogStore</code> API first.</p>
     */
    public LogStoreDeliveryInfo getLogStoreDeliveryInfo() {
        return this.LogStoreDeliveryInfo;
    }

    /**
     * Set <p>Configuration for delivering logs to the EdgeOne log store, which serves as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>. This parameter is required when <code>TaskType</code> = <code>edgeone_logstore</code>.<br>The specified log store can be the log store of any site under the current account for which you have permissions. Cross-site log store delivery is allowed.<br>You can query the log stores you own through <code>DescribeLogStores</code>. Only log stores with the same <code>LogType</code> + <code>Area</code> as the current delivery task can be selected as the delivery target.<br>If no log store is available, create one through the <code>CreateLogStore</code> API first.</p>
     * @param LogStoreDeliveryInfo <p>Configuration for delivering logs to the EdgeOne log store, which serves as the data source for <a href="https://www.tencentcloud.com/document/product/1552/124661?from_cn_redirect=1">EdgeOne log analysis</a>. This parameter is required when <code>TaskType</code> = <code>edgeone_logstore</code>.<br>The specified log store can be the log store of any site under the current account for which you have permissions. Cross-site log store delivery is allowed.<br>You can query the log stores you own through <code>DescribeLogStores</code>. Only log stores with the same <code>LogType</code> + <code>Area</code> as the current delivery task can be selected as the delivery target.<br>If no log store is available, create one through the <code>CreateLogStore</code> API first.</p>
     */
    public void setLogStoreDeliveryInfo(LogStoreDeliveryInfo LogStoreDeliveryInfo) {
        this.LogStoreDeliveryInfo = LogStoreDeliveryInfo;
    }

    public CreateRealtimeLogDeliveryTaskRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateRealtimeLogDeliveryTaskRequest(CreateRealtimeLogDeliveryTaskRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Area != null) {
            this.Area = new String(source.Area);
        }
        if (source.LogType != null) {
            this.LogType = new String(source.LogType);
        }
        if (source.TaskName != null) {
            this.TaskName = new String(source.TaskName);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Area", this.Area);
        this.setParamSimple(map, prefix + "LogType", this.LogType);
        this.setParamSimple(map, prefix + "TaskName", this.TaskName);
        this.setParamSimple(map, prefix + "TaskType", this.TaskType);
        this.setParamArraySimple(map, prefix + "EntityList.", this.EntityList);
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

    }
}

