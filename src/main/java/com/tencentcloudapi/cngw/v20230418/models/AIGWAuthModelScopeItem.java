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

public class AIGWAuthModelScopeItem extends AbstractModel {

    /**
    * <p>Authorized subject ID, such as consumer group or consumer.</p>
    */
    @SerializedName("PrincipalId")
    @Expose
    private String PrincipalId;

    /**
    * <p>Authorized subject name, such as consumer group or consumer.</p>
    */
    @SerializedName("PrincipalName")
    @Expose
    private String PrincipalName;

    /**
    * <p>Original configuration of model scope.</p>
    */
    @SerializedName("ModelScope")
    @Expose
    private AIGWModelScope ModelScope;

    /**
    * <p>List of available model names after MAG expansion and order-preserving deduplication.</p>
    */
    @SerializedName("EffectiveModelNames")
    @Expose
    private String [] EffectiveModelNames;

    /**
    * <p>Final effective model and provider details.</p>
    */
    @SerializedName("EffectiveAllowedModels")
    @Expose
    private AIGWAllowedModel [] EffectiveAllowedModels;

    /**
     * Get <p>Authorized subject ID, such as consumer group or consumer.</p> 
     * @return PrincipalId <p>Authorized subject ID, such as consumer group or consumer.</p>
     */
    public String getPrincipalId() {
        return this.PrincipalId;
    }

    /**
     * Set <p>Authorized subject ID, such as consumer group or consumer.</p>
     * @param PrincipalId <p>Authorized subject ID, such as consumer group or consumer.</p>
     */
    public void setPrincipalId(String PrincipalId) {
        this.PrincipalId = PrincipalId;
    }

    /**
     * Get <p>Authorized subject name, such as consumer group or consumer.</p> 
     * @return PrincipalName <p>Authorized subject name, such as consumer group or consumer.</p>
     */
    public String getPrincipalName() {
        return this.PrincipalName;
    }

    /**
     * Set <p>Authorized subject name, such as consumer group or consumer.</p>
     * @param PrincipalName <p>Authorized subject name, such as consumer group or consumer.</p>
     */
    public void setPrincipalName(String PrincipalName) {
        this.PrincipalName = PrincipalName;
    }

    /**
     * Get <p>Original configuration of model scope.</p> 
     * @return ModelScope <p>Original configuration of model scope.</p>
     */
    public AIGWModelScope getModelScope() {
        return this.ModelScope;
    }

    /**
     * Set <p>Original configuration of model scope.</p>
     * @param ModelScope <p>Original configuration of model scope.</p>
     */
    public void setModelScope(AIGWModelScope ModelScope) {
        this.ModelScope = ModelScope;
    }

    /**
     * Get <p>List of available model names after MAG expansion and order-preserving deduplication.</p> 
     * @return EffectiveModelNames <p>List of available model names after MAG expansion and order-preserving deduplication.</p>
     */
    public String [] getEffectiveModelNames() {
        return this.EffectiveModelNames;
    }

    /**
     * Set <p>List of available model names after MAG expansion and order-preserving deduplication.</p>
     * @param EffectiveModelNames <p>List of available model names after MAG expansion and order-preserving deduplication.</p>
     */
    public void setEffectiveModelNames(String [] EffectiveModelNames) {
        this.EffectiveModelNames = EffectiveModelNames;
    }

    /**
     * Get <p>Final effective model and provider details.</p> 
     * @return EffectiveAllowedModels <p>Final effective model and provider details.</p>
     */
    public AIGWAllowedModel [] getEffectiveAllowedModels() {
        return this.EffectiveAllowedModels;
    }

    /**
     * Set <p>Final effective model and provider details.</p>
     * @param EffectiveAllowedModels <p>Final effective model and provider details.</p>
     */
    public void setEffectiveAllowedModels(AIGWAllowedModel [] EffectiveAllowedModels) {
        this.EffectiveAllowedModels = EffectiveAllowedModels;
    }

    public AIGWAuthModelScopeItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAuthModelScopeItem(AIGWAuthModelScopeItem source) {
        if (source.PrincipalId != null) {
            this.PrincipalId = new String(source.PrincipalId);
        }
        if (source.PrincipalName != null) {
            this.PrincipalName = new String(source.PrincipalName);
        }
        if (source.ModelScope != null) {
            this.ModelScope = new AIGWModelScope(source.ModelScope);
        }
        if (source.EffectiveModelNames != null) {
            this.EffectiveModelNames = new String[source.EffectiveModelNames.length];
            for (int i = 0; i < source.EffectiveModelNames.length; i++) {
                this.EffectiveModelNames[i] = new String(source.EffectiveModelNames[i]);
            }
        }
        if (source.EffectiveAllowedModels != null) {
            this.EffectiveAllowedModels = new AIGWAllowedModel[source.EffectiveAllowedModels.length];
            for (int i = 0; i < source.EffectiveAllowedModels.length; i++) {
                this.EffectiveAllowedModels[i] = new AIGWAllowedModel(source.EffectiveAllowedModels[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrincipalId", this.PrincipalId);
        this.setParamSimple(map, prefix + "PrincipalName", this.PrincipalName);
        this.setParamObj(map, prefix + "ModelScope.", this.ModelScope);
        this.setParamArraySimple(map, prefix + "EffectiveModelNames.", this.EffectiveModelNames);
        this.setParamArrayObj(map, prefix + "EffectiveAllowedModels.", this.EffectiveAllowedModels);

    }
}

