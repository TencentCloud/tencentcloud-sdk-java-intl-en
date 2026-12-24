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

public class AIGWModelScope extends AbstractModel {

    /**
    * <p>Scope type.</p><p>Enumeration values:</p><ul><li>ALL: Allow all access</li><li>ALLOWLIST: List of models allowed to access</li><li>MAG: Model access group</li></ul>
    */
    @SerializedName("ScopeType")
    @Expose
    private String ScopeType;

    /**
    * <p>List of models allowed to access. Set this parameter when ScopeType=ALLOWLIST.</p>
    */
    @SerializedName("AllowList")
    @Expose
    private String [] AllowList;

    /**
    * <p>Model access group. Set this parameter when ScopeType=MAG.</p>
    */
    @SerializedName("MagRefs")
    @Expose
    private String [] MagRefs;

    /**
    * <p>List of models and providers allowed to access. If set, this list is used as the model scope.</p>
    */
    @SerializedName("AllowedModels")
    @Expose
    private AIGWAllowedModel [] AllowedModels;

    /**
    * <p>Unified time window for the ALL or MAG scope. This parameter is mutually exclusive with ModelTimeWindows.</p>
    */
    @SerializedName("TimeWindow")
    @Expose
    private AIGWTimeWindowConfig TimeWindow;

    /**
    * <p>Time window for each model and provider combination within the ALLOWLIST scope.</p>
    */
    @SerializedName("ModelTimeWindows")
    @Expose
    private AIGWModelTimeWindow [] ModelTimeWindows;

    /**
     * Get <p>Scope type.</p><p>Enumeration values:</p><ul><li>ALL: Allow all access</li><li>ALLOWLIST: List of models allowed to access</li><li>MAG: Model access group</li></ul> 
     * @return ScopeType <p>Scope type.</p><p>Enumeration values:</p><ul><li>ALL: Allow all access</li><li>ALLOWLIST: List of models allowed to access</li><li>MAG: Model access group</li></ul>
     */
    public String getScopeType() {
        return this.ScopeType;
    }

    /**
     * Set <p>Scope type.</p><p>Enumeration values:</p><ul><li>ALL: Allow all access</li><li>ALLOWLIST: List of models allowed to access</li><li>MAG: Model access group</li></ul>
     * @param ScopeType <p>Scope type.</p><p>Enumeration values:</p><ul><li>ALL: Allow all access</li><li>ALLOWLIST: List of models allowed to access</li><li>MAG: Model access group</li></ul>
     */
    public void setScopeType(String ScopeType) {
        this.ScopeType = ScopeType;
    }

    /**
     * Get <p>List of models allowed to access. Set this parameter when ScopeType=ALLOWLIST.</p> 
     * @return AllowList <p>List of models allowed to access. Set this parameter when ScopeType=ALLOWLIST.</p>
     */
    public String [] getAllowList() {
        return this.AllowList;
    }

    /**
     * Set <p>List of models allowed to access. Set this parameter when ScopeType=ALLOWLIST.</p>
     * @param AllowList <p>List of models allowed to access. Set this parameter when ScopeType=ALLOWLIST.</p>
     */
    public void setAllowList(String [] AllowList) {
        this.AllowList = AllowList;
    }

    /**
     * Get <p>Model access group. Set this parameter when ScopeType=MAG.</p> 
     * @return MagRefs <p>Model access group. Set this parameter when ScopeType=MAG.</p>
     */
    public String [] getMagRefs() {
        return this.MagRefs;
    }

    /**
     * Set <p>Model access group. Set this parameter when ScopeType=MAG.</p>
     * @param MagRefs <p>Model access group. Set this parameter when ScopeType=MAG.</p>
     */
    public void setMagRefs(String [] MagRefs) {
        this.MagRefs = MagRefs;
    }

    /**
     * Get <p>List of models and providers allowed to access. If set, this list is used as the model scope.</p> 
     * @return AllowedModels <p>List of models and providers allowed to access. If set, this list is used as the model scope.</p>
     */
    public AIGWAllowedModel [] getAllowedModels() {
        return this.AllowedModels;
    }

    /**
     * Set <p>List of models and providers allowed to access. If set, this list is used as the model scope.</p>
     * @param AllowedModels <p>List of models and providers allowed to access. If set, this list is used as the model scope.</p>
     */
    public void setAllowedModels(AIGWAllowedModel [] AllowedModels) {
        this.AllowedModels = AllowedModels;
    }

    /**
     * Get <p>Unified time window for the ALL or MAG scope. This parameter is mutually exclusive with ModelTimeWindows.</p> 
     * @return TimeWindow <p>Unified time window for the ALL or MAG scope. This parameter is mutually exclusive with ModelTimeWindows.</p>
     */
    public AIGWTimeWindowConfig getTimeWindow() {
        return this.TimeWindow;
    }

    /**
     * Set <p>Unified time window for the ALL or MAG scope. This parameter is mutually exclusive with ModelTimeWindows.</p>
     * @param TimeWindow <p>Unified time window for the ALL or MAG scope. This parameter is mutually exclusive with ModelTimeWindows.</p>
     */
    public void setTimeWindow(AIGWTimeWindowConfig TimeWindow) {
        this.TimeWindow = TimeWindow;
    }

    /**
     * Get <p>Time window for each model and provider combination within the ALLOWLIST scope.</p> 
     * @return ModelTimeWindows <p>Time window for each model and provider combination within the ALLOWLIST scope.</p>
     */
    public AIGWModelTimeWindow [] getModelTimeWindows() {
        return this.ModelTimeWindows;
    }

    /**
     * Set <p>Time window for each model and provider combination within the ALLOWLIST scope.</p>
     * @param ModelTimeWindows <p>Time window for each model and provider combination within the ALLOWLIST scope.</p>
     */
    public void setModelTimeWindows(AIGWModelTimeWindow [] ModelTimeWindows) {
        this.ModelTimeWindows = ModelTimeWindows;
    }

    public AIGWModelScope() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWModelScope(AIGWModelScope source) {
        if (source.ScopeType != null) {
            this.ScopeType = new String(source.ScopeType);
        }
        if (source.AllowList != null) {
            this.AllowList = new String[source.AllowList.length];
            for (int i = 0; i < source.AllowList.length; i++) {
                this.AllowList[i] = new String(source.AllowList[i]);
            }
        }
        if (source.MagRefs != null) {
            this.MagRefs = new String[source.MagRefs.length];
            for (int i = 0; i < source.MagRefs.length; i++) {
                this.MagRefs[i] = new String(source.MagRefs[i]);
            }
        }
        if (source.AllowedModels != null) {
            this.AllowedModels = new AIGWAllowedModel[source.AllowedModels.length];
            for (int i = 0; i < source.AllowedModels.length; i++) {
                this.AllowedModels[i] = new AIGWAllowedModel(source.AllowedModels[i]);
            }
        }
        if (source.TimeWindow != null) {
            this.TimeWindow = new AIGWTimeWindowConfig(source.TimeWindow);
        }
        if (source.ModelTimeWindows != null) {
            this.ModelTimeWindows = new AIGWModelTimeWindow[source.ModelTimeWindows.length];
            for (int i = 0; i < source.ModelTimeWindows.length; i++) {
                this.ModelTimeWindows[i] = new AIGWModelTimeWindow(source.ModelTimeWindows[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ScopeType", this.ScopeType);
        this.setParamArraySimple(map, prefix + "AllowList.", this.AllowList);
        this.setParamArraySimple(map, prefix + "MagRefs.", this.MagRefs);
        this.setParamArrayObj(map, prefix + "AllowedModels.", this.AllowedModels);
        this.setParamObj(map, prefix + "TimeWindow.", this.TimeWindow);
        this.setParamArrayObj(map, prefix + "ModelTimeWindows.", this.ModelTimeWindows);

    }
}

