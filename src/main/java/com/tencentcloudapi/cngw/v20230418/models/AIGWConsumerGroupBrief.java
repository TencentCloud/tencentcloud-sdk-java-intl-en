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

public class AIGWConsumerGroupBrief extends AbstractModel {

    /**
    * <p>Consumer group name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Consumer group Id.</p>
    */
    @SerializedName("ConsumerGroupId")
    @Expose
    private String ConsumerGroupId;

    /**
    * <p>Current display path of the consumer group (organization node). Optional. When the gateway version is 3.9.8 or later, TokenUsageList is populated from the current directory of Kong CP to display the location of the group to which the consumer directly belongs. A deterministic path is used for multiple parent nodes. This parameter can be omitted for earlier versions, when no path is available, or for APIs that do not populate this metadata. The frontend falls back to Name when this parameter is absent.</p>
    */
    @SerializedName("ConsumerGroupPath")
    @Expose
    private String ConsumerGroupPath;

    /**
     * Get <p>Consumer group name.</p> 
     * @return Name <p>Consumer group name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Consumer group name.</p>
     * @param Name <p>Consumer group name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Consumer group Id.</p> 
     * @return ConsumerGroupId <p>Consumer group Id.</p>
     */
    public String getConsumerGroupId() {
        return this.ConsumerGroupId;
    }

    /**
     * Set <p>Consumer group Id.</p>
     * @param ConsumerGroupId <p>Consumer group Id.</p>
     */
    public void setConsumerGroupId(String ConsumerGroupId) {
        this.ConsumerGroupId = ConsumerGroupId;
    }

    /**
     * Get <p>Current display path of the consumer group (organization node). Optional. When the gateway version is 3.9.8 or later, TokenUsageList is populated from the current directory of Kong CP to display the location of the group to which the consumer directly belongs. A deterministic path is used for multiple parent nodes. This parameter can be omitted for earlier versions, when no path is available, or for APIs that do not populate this metadata. The frontend falls back to Name when this parameter is absent.</p> 
     * @return ConsumerGroupPath <p>Current display path of the consumer group (organization node). Optional. When the gateway version is 3.9.8 or later, TokenUsageList is populated from the current directory of Kong CP to display the location of the group to which the consumer directly belongs. A deterministic path is used for multiple parent nodes. This parameter can be omitted for earlier versions, when no path is available, or for APIs that do not populate this metadata. The frontend falls back to Name when this parameter is absent.</p>
     */
    public String getConsumerGroupPath() {
        return this.ConsumerGroupPath;
    }

    /**
     * Set <p>Current display path of the consumer group (organization node). Optional. When the gateway version is 3.9.8 or later, TokenUsageList is populated from the current directory of Kong CP to display the location of the group to which the consumer directly belongs. A deterministic path is used for multiple parent nodes. This parameter can be omitted for earlier versions, when no path is available, or for APIs that do not populate this metadata. The frontend falls back to Name when this parameter is absent.</p>
     * @param ConsumerGroupPath <p>Current display path of the consumer group (organization node). Optional. When the gateway version is 3.9.8 or later, TokenUsageList is populated from the current directory of Kong CP to display the location of the group to which the consumer directly belongs. A deterministic path is used for multiple parent nodes. This parameter can be omitted for earlier versions, when no path is available, or for APIs that do not populate this metadata. The frontend falls back to Name when this parameter is absent.</p>
     */
    public void setConsumerGroupPath(String ConsumerGroupPath) {
        this.ConsumerGroupPath = ConsumerGroupPath;
    }

    public AIGWConsumerGroupBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerGroupBrief(AIGWConsumerGroupBrief source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ConsumerGroupId != null) {
            this.ConsumerGroupId = new String(source.ConsumerGroupId);
        }
        if (source.ConsumerGroupPath != null) {
            this.ConsumerGroupPath = new String(source.ConsumerGroupPath);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ConsumerGroupId", this.ConsumerGroupId);
        this.setParamSimple(map, prefix + "ConsumerGroupPath", this.ConsumerGroupPath);

    }
}

