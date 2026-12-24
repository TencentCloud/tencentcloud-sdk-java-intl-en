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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExportAIGWCustomGuardrailHitsRequest extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Export start time, Unix timestamp in seconds.</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>Export end time, Unix timestamp in seconds.</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Filter conditions for audit records.</p>
    */
    @SerializedName("Filters")
    @Expose
    private CustomGuardrailHitFilter [] Filters;

    /**
    * <p>Export format: csv or json. Default value: csv.</p>
    */
    @SerializedName("Format")
    @Expose
    private String Format;

    /**
     * Get <p>Gateway instance ID.</p> 
     * @return GatewayId <p>Gateway instance ID.</p>
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set <p>Gateway instance ID.</p>
     * @param GatewayId <p>Gateway instance ID.</p>
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get <p>Export start time, Unix timestamp in seconds.</p> 
     * @return StartTime <p>Export start time, Unix timestamp in seconds.</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Export start time, Unix timestamp in seconds.</p>
     * @param StartTime <p>Export start time, Unix timestamp in seconds.</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>Export end time, Unix timestamp in seconds.</p> 
     * @return EndTime <p>Export end time, Unix timestamp in seconds.</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Export end time, Unix timestamp in seconds.</p>
     * @param EndTime <p>Export end time, Unix timestamp in seconds.</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Filter conditions for audit records.</p> 
     * @return Filters <p>Filter conditions for audit records.</p>
     */
    public CustomGuardrailHitFilter [] getFilters() {
        return this.Filters;
    }

    /**
     * Set <p>Filter conditions for audit records.</p>
     * @param Filters <p>Filter conditions for audit records.</p>
     */
    public void setFilters(CustomGuardrailHitFilter [] Filters) {
        this.Filters = Filters;
    }

    /**
     * Get <p>Export format: csv or json. Default value: csv.</p> 
     * @return Format <p>Export format: csv or json. Default value: csv.</p>
     */
    public String getFormat() {
        return this.Format;
    }

    /**
     * Set <p>Export format: csv or json. Default value: csv.</p>
     * @param Format <p>Export format: csv or json. Default value: csv.</p>
     */
    public void setFormat(String Format) {
        this.Format = Format;
    }

    public ExportAIGWCustomGuardrailHitsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportAIGWCustomGuardrailHitsRequest(ExportAIGWCustomGuardrailHitsRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Filters != null) {
            this.Filters = new CustomGuardrailHitFilter[source.Filters.length];
            for (int i = 0; i < source.Filters.length; i++) {
                this.Filters[i] = new CustomGuardrailHitFilter(source.Filters[i]);
            }
        }
        if (source.Format != null) {
            this.Format = new String(source.Format);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamArrayObj(map, prefix + "Filters.", this.Filters);
        this.setParamSimple(map, prefix + "Format", this.Format);

    }
}

