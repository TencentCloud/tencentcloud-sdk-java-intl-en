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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyLogAnalysisSplunkDeliveryConfigRequest extends AbstractModel {

    /**
    * <p>SPLUNK delivery access configuration</p>
    */
    @SerializedName("SPLUNKConfig")
    @Expose
    private LogAnalysisSplunkConfig SPLUNKConfig;

    /**
    * <p>Delivery configuration details</p>
    */
    @SerializedName("DeliveryConfigs")
    @Expose
    private LogAnalysisDeliveryConfig [] DeliveryConfigs;

    /**
    * <p>Member id of the organization account</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>List of member AppIds from which data is collected in multi-account scenarios</p>
    */
    @SerializedName("SourceAppIds")
    @Expose
    private Long [] SourceAppIds;

    /**
     * Get <p>SPLUNK delivery access configuration</p> 
     * @return SPLUNKConfig <p>SPLUNK delivery access configuration</p>
     */
    public LogAnalysisSplunkConfig getSPLUNKConfig() {
        return this.SPLUNKConfig;
    }

    /**
     * Set <p>SPLUNK delivery access configuration</p>
     * @param SPLUNKConfig <p>SPLUNK delivery access configuration</p>
     */
    public void setSPLUNKConfig(LogAnalysisSplunkConfig SPLUNKConfig) {
        this.SPLUNKConfig = SPLUNKConfig;
    }

    /**
     * Get <p>Delivery configuration details</p> 
     * @return DeliveryConfigs <p>Delivery configuration details</p>
     */
    public LogAnalysisDeliveryConfig [] getDeliveryConfigs() {
        return this.DeliveryConfigs;
    }

    /**
     * Set <p>Delivery configuration details</p>
     * @param DeliveryConfigs <p>Delivery configuration details</p>
     */
    public void setDeliveryConfigs(LogAnalysisDeliveryConfig [] DeliveryConfigs) {
        this.DeliveryConfigs = DeliveryConfigs;
    }

    /**
     * Get <p>Member id of the organization account</p> 
     * @return MemberId <p>Member id of the organization account</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account</p>
     * @param MemberId <p>Member id of the organization account</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>List of member AppIds from which data is collected in multi-account scenarios</p> 
     * @return SourceAppIds <p>List of member AppIds from which data is collected in multi-account scenarios</p>
     */
    public Long [] getSourceAppIds() {
        return this.SourceAppIds;
    }

    /**
     * Set <p>List of member AppIds from which data is collected in multi-account scenarios</p>
     * @param SourceAppIds <p>List of member AppIds from which data is collected in multi-account scenarios</p>
     */
    public void setSourceAppIds(Long [] SourceAppIds) {
        this.SourceAppIds = SourceAppIds;
    }

    public ModifyLogAnalysisSplunkDeliveryConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisSplunkDeliveryConfigRequest(ModifyLogAnalysisSplunkDeliveryConfigRequest source) {
        if (source.SPLUNKConfig != null) {
            this.SPLUNKConfig = new LogAnalysisSplunkConfig(source.SPLUNKConfig);
        }
        if (source.DeliveryConfigs != null) {
            this.DeliveryConfigs = new LogAnalysisDeliveryConfig[source.DeliveryConfigs.length];
            for (int i = 0; i < source.DeliveryConfigs.length; i++) {
                this.DeliveryConfigs[i] = new LogAnalysisDeliveryConfig(source.DeliveryConfigs[i]);
            }
        }
        if (source.MemberId != null) {
            this.MemberId = new String[source.MemberId.length];
            for (int i = 0; i < source.MemberId.length; i++) {
                this.MemberId[i] = new String(source.MemberId[i]);
            }
        }
        if (source.SourceAppIds != null) {
            this.SourceAppIds = new Long[source.SourceAppIds.length];
            for (int i = 0; i < source.SourceAppIds.length; i++) {
                this.SourceAppIds[i] = new Long(source.SourceAppIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SPLUNKConfig.", this.SPLUNKConfig);
        this.setParamArrayObj(map, prefix + "DeliveryConfigs.", this.DeliveryConfigs);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "SourceAppIds.", this.SourceAppIds);

    }
}

