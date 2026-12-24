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

public class ModifyLogAnalysisKafkaDeliveryConfigRequest extends AbstractModel {

    /**
    * <p>kafka access configuration</p>
    */
    @SerializedName("KafkaConfig")
    @Expose
    private KafkaConfigDetailV2 KafkaConfig;

    /**
    * <p>Member id of the organization account.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String [] MemberId;

    /**
    * <p>List of member AppIds from which data is collected in multi-account scenarios.</p>
    */
    @SerializedName("SourceAppIds")
    @Expose
    private Long [] SourceAppIds;

    /**
     * Get <p>kafka access configuration</p> 
     * @return KafkaConfig <p>kafka access configuration</p>
     */
    public KafkaConfigDetailV2 getKafkaConfig() {
        return this.KafkaConfig;
    }

    /**
     * Set <p>kafka access configuration</p>
     * @param KafkaConfig <p>kafka access configuration</p>
     */
    public void setKafkaConfig(KafkaConfigDetailV2 KafkaConfig) {
        this.KafkaConfig = KafkaConfig;
    }

    /**
     * Get <p>Member id of the organization account.</p> 
     * @return MemberId <p>Member id of the organization account.</p>
     */
    public String [] getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>Member id of the organization account.</p>
     * @param MemberId <p>Member id of the organization account.</p>
     */
    public void setMemberId(String [] MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>List of member AppIds from which data is collected in multi-account scenarios.</p> 
     * @return SourceAppIds <p>List of member AppIds from which data is collected in multi-account scenarios.</p>
     */
    public Long [] getSourceAppIds() {
        return this.SourceAppIds;
    }

    /**
     * Set <p>List of member AppIds from which data is collected in multi-account scenarios.</p>
     * @param SourceAppIds <p>List of member AppIds from which data is collected in multi-account scenarios.</p>
     */
    public void setSourceAppIds(Long [] SourceAppIds) {
        this.SourceAppIds = SourceAppIds;
    }

    public ModifyLogAnalysisKafkaDeliveryConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyLogAnalysisKafkaDeliveryConfigRequest(ModifyLogAnalysisKafkaDeliveryConfigRequest source) {
        if (source.KafkaConfig != null) {
            this.KafkaConfig = new KafkaConfigDetailV2(source.KafkaConfig);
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
        this.setParamObj(map, prefix + "KafkaConfig.", this.KafkaConfig);
        this.setParamArraySimple(map, prefix + "MemberId.", this.MemberId);
        this.setParamArraySimple(map, prefix + "SourceAppIds.", this.SourceAppIds);

    }
}

