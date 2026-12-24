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

public class AIGWLLMCacheConfig extends AbstractModel {

    /**
    * <p>Gateway instance ID.</p>
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
    */
    @SerializedName("ResourceType")
    @Expose
    private String ResourceType;

    /**
    * <p>Resource ID.</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>Resource name.</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>Whether to enable.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Precise cache configuration.</p>
    */
    @SerializedName("ExactCache")
    @Expose
    private AIGWExactCacheConfig ExactCache;

    /**
    * <p>Semantic cache configuration.</p>
    */
    @SerializedName("SemanticCache")
    @Expose
    private AIGWSemanticCacheConfig SemanticCache;

    /**
    * <p>Enable cache isolation.</p>
    */
    @SerializedName("EnableCacheIsolation")
    @Expose
    private Boolean EnableCacheIsolation;

    /**
    * <p>Cache isolation dimension.</p>
    */
    @SerializedName("CacheIsolationDimension")
    @Expose
    private String CacheIsolationDimension;

    /**
    * <p>Cache only successful requests.</p>
    */
    @SerializedName("CacheOnlySuccess")
    @Expose
    private Boolean CacheOnlySuccess;

    /**
    * <p>Cache header identifier.</p>
    */
    @SerializedName("CacheHeaderIndicator")
    @Expose
    private Boolean CacheHeaderIndicator;

    /**
    * <p>List of cache types.</p>
    */
    @SerializedName("CacheTypes")
    @Expose
    private String [] CacheTypes;

    /**
    * <p>Creation time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>Modification time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
    */
    @SerializedName("ModifyTime")
    @Expose
    private String ModifyTime;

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
     * Get <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul> 
     * @return ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     */
    public String getResourceType() {
        return this.ResourceType;
    }

    /**
     * Set <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     * @param ResourceType <p>Resource type.</p><p>Enumeration values:</p><ul><li>ModelAPI: model API</li></ul>
     */
    public void setResourceType(String ResourceType) {
        this.ResourceType = ResourceType;
    }

    /**
     * Get <p>Resource ID.</p> 
     * @return ResourceId <p>Resource ID.</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>Resource ID.</p>
     * @param ResourceId <p>Resource ID.</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>Resource name.</p> 
     * @return ResourceName <p>Resource name.</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>Resource name.</p>
     * @param ResourceName <p>Resource name.</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>Whether to enable.</p> 
     * @return Enable <p>Whether to enable.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Whether to enable.</p>
     * @param Enable <p>Whether to enable.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Precise cache configuration.</p> 
     * @return ExactCache <p>Precise cache configuration.</p>
     */
    public AIGWExactCacheConfig getExactCache() {
        return this.ExactCache;
    }

    /**
     * Set <p>Precise cache configuration.</p>
     * @param ExactCache <p>Precise cache configuration.</p>
     */
    public void setExactCache(AIGWExactCacheConfig ExactCache) {
        this.ExactCache = ExactCache;
    }

    /**
     * Get <p>Semantic cache configuration.</p> 
     * @return SemanticCache <p>Semantic cache configuration.</p>
     */
    public AIGWSemanticCacheConfig getSemanticCache() {
        return this.SemanticCache;
    }

    /**
     * Set <p>Semantic cache configuration.</p>
     * @param SemanticCache <p>Semantic cache configuration.</p>
     */
    public void setSemanticCache(AIGWSemanticCacheConfig SemanticCache) {
        this.SemanticCache = SemanticCache;
    }

    /**
     * Get <p>Enable cache isolation.</p> 
     * @return EnableCacheIsolation <p>Enable cache isolation.</p>
     */
    public Boolean getEnableCacheIsolation() {
        return this.EnableCacheIsolation;
    }

    /**
     * Set <p>Enable cache isolation.</p>
     * @param EnableCacheIsolation <p>Enable cache isolation.</p>
     */
    public void setEnableCacheIsolation(Boolean EnableCacheIsolation) {
        this.EnableCacheIsolation = EnableCacheIsolation;
    }

    /**
     * Get <p>Cache isolation dimension.</p> 
     * @return CacheIsolationDimension <p>Cache isolation dimension.</p>
     */
    public String getCacheIsolationDimension() {
        return this.CacheIsolationDimension;
    }

    /**
     * Set <p>Cache isolation dimension.</p>
     * @param CacheIsolationDimension <p>Cache isolation dimension.</p>
     */
    public void setCacheIsolationDimension(String CacheIsolationDimension) {
        this.CacheIsolationDimension = CacheIsolationDimension;
    }

    /**
     * Get <p>Cache only successful requests.</p> 
     * @return CacheOnlySuccess <p>Cache only successful requests.</p>
     */
    public Boolean getCacheOnlySuccess() {
        return this.CacheOnlySuccess;
    }

    /**
     * Set <p>Cache only successful requests.</p>
     * @param CacheOnlySuccess <p>Cache only successful requests.</p>
     */
    public void setCacheOnlySuccess(Boolean CacheOnlySuccess) {
        this.CacheOnlySuccess = CacheOnlySuccess;
    }

    /**
     * Get <p>Cache header identifier.</p> 
     * @return CacheHeaderIndicator <p>Cache header identifier.</p>
     */
    public Boolean getCacheHeaderIndicator() {
        return this.CacheHeaderIndicator;
    }

    /**
     * Set <p>Cache header identifier.</p>
     * @param CacheHeaderIndicator <p>Cache header identifier.</p>
     */
    public void setCacheHeaderIndicator(Boolean CacheHeaderIndicator) {
        this.CacheHeaderIndicator = CacheHeaderIndicator;
    }

    /**
     * Get <p>List of cache types.</p> 
     * @return CacheTypes <p>List of cache types.</p>
     */
    public String [] getCacheTypes() {
        return this.CacheTypes;
    }

    /**
     * Set <p>List of cache types.</p>
     * @param CacheTypes <p>List of cache types.</p>
     */
    public void setCacheTypes(String [] CacheTypes) {
        this.CacheTypes = CacheTypes;
    }

    /**
     * Get <p>Creation time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p> 
     * @return CreateTime <p>Creation time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>Creation time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     * @param CreateTime <p>Creation time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>Modification time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p> 
     * @return ModifyTime <p>Modification time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     */
    public String getModifyTime() {
        return this.ModifyTime;
    }

    /**
     * Set <p>Modification time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     * @param ModifyTime <p>Modification time.</p><p>Format: yyyy-MM-dd HH-mm-ss.</p>
     */
    public void setModifyTime(String ModifyTime) {
        this.ModifyTime = ModifyTime;
    }

    public AIGWLLMCacheConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWLLMCacheConfig(AIGWLLMCacheConfig source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.ResourceType != null) {
            this.ResourceType = new String(source.ResourceType);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.ExactCache != null) {
            this.ExactCache = new AIGWExactCacheConfig(source.ExactCache);
        }
        if (source.SemanticCache != null) {
            this.SemanticCache = new AIGWSemanticCacheConfig(source.SemanticCache);
        }
        if (source.EnableCacheIsolation != null) {
            this.EnableCacheIsolation = new Boolean(source.EnableCacheIsolation);
        }
        if (source.CacheIsolationDimension != null) {
            this.CacheIsolationDimension = new String(source.CacheIsolationDimension);
        }
        if (source.CacheOnlySuccess != null) {
            this.CacheOnlySuccess = new Boolean(source.CacheOnlySuccess);
        }
        if (source.CacheHeaderIndicator != null) {
            this.CacheHeaderIndicator = new Boolean(source.CacheHeaderIndicator);
        }
        if (source.CacheTypes != null) {
            this.CacheTypes = new String[source.CacheTypes.length];
            for (int i = 0; i < source.CacheTypes.length; i++) {
                this.CacheTypes[i] = new String(source.CacheTypes[i]);
            }
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.ModifyTime != null) {
            this.ModifyTime = new String(source.ModifyTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "ResourceType", this.ResourceType);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamObj(map, prefix + "ExactCache.", this.ExactCache);
        this.setParamObj(map, prefix + "SemanticCache.", this.SemanticCache);
        this.setParamSimple(map, prefix + "EnableCacheIsolation", this.EnableCacheIsolation);
        this.setParamSimple(map, prefix + "CacheIsolationDimension", this.CacheIsolationDimension);
        this.setParamSimple(map, prefix + "CacheOnlySuccess", this.CacheOnlySuccess);
        this.setParamSimple(map, prefix + "CacheHeaderIndicator", this.CacheHeaderIndicator);
        this.setParamArraySimple(map, prefix + "CacheTypes.", this.CacheTypes);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "ModifyTime", this.ModifyTime);

    }
}

