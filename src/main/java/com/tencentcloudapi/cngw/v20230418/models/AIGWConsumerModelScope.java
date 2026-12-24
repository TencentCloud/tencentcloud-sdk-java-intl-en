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

public class AIGWConsumerModelScope extends AbstractModel {

    /**
    * <p>Effective model scope type of the consumer.</p><p>Enumeration values:</p><ul><li>INHERIT: Inherits the effective model scope of the consumer group.</li><li>ALLOWLIST: Custom allowlist, which must be a subset of the effective model set of the group for this resource.</li></ul>
    */
    @SerializedName("ScopeType")
    @Expose
    private String ScopeType;

    /**
    * <p>Model authorization allowlist.</p>
    */
    @SerializedName("AllowList")
    @Expose
    private String [] AllowList;

    /**
    * <p>Model and provider details.</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

    /**
     * Get <p>Effective model scope type of the consumer.</p><p>Enumeration values:</p><ul><li>INHERIT: Inherits the effective model scope of the consumer group.</li><li>ALLOWLIST: Custom allowlist, which must be a subset of the effective model set of the group for this resource.</li></ul> 
     * @return ScopeType <p>Effective model scope type of the consumer.</p><p>Enumeration values:</p><ul><li>INHERIT: Inherits the effective model scope of the consumer group.</li><li>ALLOWLIST: Custom allowlist, which must be a subset of the effective model set of the group for this resource.</li></ul>
     */
    public String getScopeType() {
        return this.ScopeType;
    }

    /**
     * Set <p>Effective model scope type of the consumer.</p><p>Enumeration values:</p><ul><li>INHERIT: Inherits the effective model scope of the consumer group.</li><li>ALLOWLIST: Custom allowlist, which must be a subset of the effective model set of the group for this resource.</li></ul>
     * @param ScopeType <p>Effective model scope type of the consumer.</p><p>Enumeration values:</p><ul><li>INHERIT: Inherits the effective model scope of the consumer group.</li><li>ALLOWLIST: Custom allowlist, which must be a subset of the effective model set of the group for this resource.</li></ul>
     */
    public void setScopeType(String ScopeType) {
        this.ScopeType = ScopeType;
    }

    /**
     * Get <p>Model authorization allowlist.</p> 
     * @return AllowList <p>Model authorization allowlist.</p>
     */
    public String [] getAllowList() {
        return this.AllowList;
    }

    /**
     * Set <p>Model authorization allowlist.</p>
     * @param AllowList <p>Model authorization allowlist.</p>
     */
    public void setAllowList(String [] AllowList) {
        this.AllowList = AllowList;
    }

    /**
     * Get <p>Model and provider details.</p> 
     * @return AllowedModels <p>Model and provider details.</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>Model and provider details.</p>
     * @param AllowedModels <p>Model and provider details.</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    public AIGWConsumerModelScope() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWConsumerModelScope(AIGWConsumerModelScope source) {
        if (source.ScopeType != null) {
            this.ScopeType = new String(source.ScopeType);
        }
        if (source.AllowList != null) {
            this.AllowList = new String[source.AllowList.length];
            for (int i = 0; i < source.AllowList.length; i++) {
                this.AllowList[i] = new String(source.AllowList[i]);
            }
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new AIGWAllowedModel[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new AIGWAllowedModel(source.AllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScopeType", this.ScopeType);
        this.setParamArraySimple(map, prefix + "AllowList.", this.AllowList);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);

    }
}

