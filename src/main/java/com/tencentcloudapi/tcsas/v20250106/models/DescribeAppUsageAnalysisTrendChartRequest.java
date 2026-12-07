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
package com.tencentcloudapi.tcsas.v20250106.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeAppUsageAnalysisTrendChartRequest extends AbstractModel {

    /**
    * <p>Report ID.</p><p>Set this parameter to mnp_data_analysis.</p>
    */
    @SerializedName("ReportId")
    @Expose
    private String ReportId;

    /**
    * <p>IDs of the metrics to query.</p><p>Valid values:</p><ul><li>app_active_device_num_v2: Number of active devices</li><li>app_new_device_num_v2: Number of new devices</li><li>app_open_num: Number of mini program and mini game launches</li><li>app_avg_user_visit_duration: Average usage duration per user</li></ul><p>You can specify only one metric ID per request.</p>
    */
    @SerializedName("IndexIds")
    @Expose
    private String [] IndexIds;

    /**
    * <p>Query conditions. Convert the query conditions from JSON format to a Base64-encoded string before you pass them in.</p><p>Example of the query conditions before Base64 encoding: {&quot;BeginDate&quot;:&quot;20261027&quot;,&quot;EndDate&quot;:&quot;20261102&quot;,&quot;MNPEngineType&quot;:100,&quot;DataType&quot;:1}</p>
    */
    @SerializedName("QueryData")
    @Expose
    private String QueryData;

    /**
    * <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
    */
    @SerializedName("ApplicationIds")
    @Expose
    private String [] ApplicationIds;

    /**
    * <p>Platform ID.</p>
    */
    @SerializedName("PlatformId")
    @Expose
    private String PlatformId;

    /**
     * Get <p>Report ID.</p><p>Set this parameter to mnp_data_analysis.</p> 
     * @return ReportId <p>Report ID.</p><p>Set this parameter to mnp_data_analysis.</p>
     */
    public String getReportId() {
        return this.ReportId;
    }

    /**
     * Set <p>Report ID.</p><p>Set this parameter to mnp_data_analysis.</p>
     * @param ReportId <p>Report ID.</p><p>Set this parameter to mnp_data_analysis.</p>
     */
    public void setReportId(String ReportId) {
        this.ReportId = ReportId;
    }

    /**
     * Get <p>IDs of the metrics to query.</p><p>Valid values:</p><ul><li>app_active_device_num_v2: Number of active devices</li><li>app_new_device_num_v2: Number of new devices</li><li>app_open_num: Number of mini program and mini game launches</li><li>app_avg_user_visit_duration: Average usage duration per user</li></ul><p>You can specify only one metric ID per request.</p> 
     * @return IndexIds <p>IDs of the metrics to query.</p><p>Valid values:</p><ul><li>app_active_device_num_v2: Number of active devices</li><li>app_new_device_num_v2: Number of new devices</li><li>app_open_num: Number of mini program and mini game launches</li><li>app_avg_user_visit_duration: Average usage duration per user</li></ul><p>You can specify only one metric ID per request.</p>
     */
    public String [] getIndexIds() {
        return this.IndexIds;
    }

    /**
     * Set <p>IDs of the metrics to query.</p><p>Valid values:</p><ul><li>app_active_device_num_v2: Number of active devices</li><li>app_new_device_num_v2: Number of new devices</li><li>app_open_num: Number of mini program and mini game launches</li><li>app_avg_user_visit_duration: Average usage duration per user</li></ul><p>You can specify only one metric ID per request.</p>
     * @param IndexIds <p>IDs of the metrics to query.</p><p>Valid values:</p><ul><li>app_active_device_num_v2: Number of active devices</li><li>app_new_device_num_v2: Number of new devices</li><li>app_open_num: Number of mini program and mini game launches</li><li>app_avg_user_visit_duration: Average usage duration per user</li></ul><p>You can specify only one metric ID per request.</p>
     */
    public void setIndexIds(String [] IndexIds) {
        this.IndexIds = IndexIds;
    }

    /**
     * Get <p>Query conditions. Convert the query conditions from JSON format to a Base64-encoded string before you pass them in.</p><p>Example of the query conditions before Base64 encoding: {&quot;BeginDate&quot;:&quot;20261027&quot;,&quot;EndDate&quot;:&quot;20261102&quot;,&quot;MNPEngineType&quot;:100,&quot;DataType&quot;:1}</p> 
     * @return QueryData <p>Query conditions. Convert the query conditions from JSON format to a Base64-encoded string before you pass them in.</p><p>Example of the query conditions before Base64 encoding: {&quot;BeginDate&quot;:&quot;20261027&quot;,&quot;EndDate&quot;:&quot;20261102&quot;,&quot;MNPEngineType&quot;:100,&quot;DataType&quot;:1}</p>
     */
    public String getQueryData() {
        return this.QueryData;
    }

    /**
     * Set <p>Query conditions. Convert the query conditions from JSON format to a Base64-encoded string before you pass them in.</p><p>Example of the query conditions before Base64 encoding: {&quot;BeginDate&quot;:&quot;20261027&quot;,&quot;EndDate&quot;:&quot;20261102&quot;,&quot;MNPEngineType&quot;:100,&quot;DataType&quot;:1}</p>
     * @param QueryData <p>Query conditions. Convert the query conditions from JSON format to a Base64-encoded string before you pass them in.</p><p>Example of the query conditions before Base64 encoding: {&quot;BeginDate&quot;:&quot;20261027&quot;,&quot;EndDate&quot;:&quot;20261102&quot;,&quot;MNPEngineType&quot;:100,&quot;DataType&quot;:1}</p>
     */
    public void setQueryData(String QueryData) {
        this.QueryData = QueryData;
    }

    /**
     * Get <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p> 
     * @return ApplicationIds <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     */
    public String [] getApplicationIds() {
        return this.ApplicationIds;
    }

    /**
     * Set <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     * @param ApplicationIds <p>Superapp IDs.</p><p>You can specify only one superapp ID per request.</p>
     */
    public void setApplicationIds(String [] ApplicationIds) {
        this.ApplicationIds = ApplicationIds;
    }

    /**
     * Get <p>Platform ID.</p> 
     * @return PlatformId <p>Platform ID.</p>
     */
    public String getPlatformId() {
        return this.PlatformId;
    }

    /**
     * Set <p>Platform ID.</p>
     * @param PlatformId <p>Platform ID.</p>
     */
    public void setPlatformId(String PlatformId) {
        this.PlatformId = PlatformId;
    }

    public DescribeAppUsageAnalysisTrendChartRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAppUsageAnalysisTrendChartRequest(DescribeAppUsageAnalysisTrendChartRequest source) {
        if (source.ReportId != null) {
            this.ReportId = new String(source.ReportId);
        }
        if (source.IndexIds != null) {
            this.IndexIds = new String[source.IndexIds.length];
            for (int i = 0; i < source.IndexIds.length; i++) {
                this.IndexIds[i] = new String(source.IndexIds[i]);
            }
        }
        if (source.QueryData != null) {
            this.QueryData = new String(source.QueryData);
        }
        if (source.ApplicationIds != null) {
            this.ApplicationIds = new String[source.ApplicationIds.length];
            for (int i = 0; i < source.ApplicationIds.length; i++) {
                this.ApplicationIds[i] = new String(source.ApplicationIds[i]);
            }
        }
        if (source.PlatformId != null) {
            this.PlatformId = new String(source.PlatformId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ReportId", this.ReportId);
        this.setParamArraySimple(map, prefix + "IndexIds.", this.IndexIds);
        this.setParamSimple(map, prefix + "QueryData", this.QueryData);
        this.setParamArraySimple(map, prefix + "ApplicationIds.", this.ApplicationIds);
        this.setParamSimple(map, prefix + "PlatformId", this.PlatformId);

    }
}

