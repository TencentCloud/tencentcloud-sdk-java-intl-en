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

public class AIGWSemanticCacheConfig extends AbstractModel {

    /**
    * <p>Enable semantic cache.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Semantic similarity.</p>
    */
    @SerializedName("SimilarityThreshold")
    @Expose
    private Float SimilarityThreshold;

    /**
    * <p>Maximum token distance.</p>
    */
    @SerializedName("MaxTokenDistance")
    @Expose
    private Long MaxTokenDistance;

    /**
    * <p>Cache timeout period.</p><p>Unit: second.</p>
    */
    @SerializedName("TTL")
    @Expose
    private Long TTL;

    /**
    * <p>vdb configuration.</p>
    */
    @SerializedName("VDBConfig")
    @Expose
    private AIGWVDBConfig VDBConfig;

    /**
    * <p>Semantic cache configuration type.</p><p>Valid values:</p><ul><li>ES: ES</li><li>VDB: VDB</li></ul>
    */
    @SerializedName("VectorStoreType")
    @Expose
    private String VectorStoreType;

    /**
    * <p>ES configuration information.</p>
    */
    @SerializedName("ESConfig")
    @Expose
    private AIGWESConfig ESConfig;

    /**
     * Get <p>Enable semantic cache.</p> 
     * @return Enable <p>Enable semantic cache.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Enable semantic cache.</p>
     * @param Enable <p>Enable semantic cache.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Semantic similarity.</p> 
     * @return SimilarityThreshold <p>Semantic similarity.</p>
     */
    public Float getSimilarityThreshold() {
        return this.SimilarityThreshold;
    }

    /**
     * Set <p>Semantic similarity.</p>
     * @param SimilarityThreshold <p>Semantic similarity.</p>
     */
    public void setSimilarityThreshold(Float SimilarityThreshold) {
        this.SimilarityThreshold = SimilarityThreshold;
    }

    /**
     * Get <p>Maximum token distance.</p> 
     * @return MaxTokenDistance <p>Maximum token distance.</p>
     */
    public Long getMaxTokenDistance() {
        return this.MaxTokenDistance;
    }

    /**
     * Set <p>Maximum token distance.</p>
     * @param MaxTokenDistance <p>Maximum token distance.</p>
     */
    public void setMaxTokenDistance(Long MaxTokenDistance) {
        this.MaxTokenDistance = MaxTokenDistance;
    }

    /**
     * Get <p>Cache timeout period.</p><p>Unit: second.</p> 
     * @return TTL <p>Cache timeout period.</p><p>Unit: second.</p>
     */
    public Long getTTL() {
        return this.TTL;
    }

    /**
     * Set <p>Cache timeout period.</p><p>Unit: second.</p>
     * @param TTL <p>Cache timeout period.</p><p>Unit: second.</p>
     */
    public void setTTL(Long TTL) {
        this.TTL = TTL;
    }

    /**
     * Get <p>vdb configuration.</p> 
     * @return VDBConfig <p>vdb configuration.</p>
     */
    public AIGWVDBConfig getVDBConfig() {
        return this.VDBConfig;
    }

    /**
     * Set <p>vdb configuration.</p>
     * @param VDBConfig <p>vdb configuration.</p>
     */
    public void setVDBConfig(AIGWVDBConfig VDBConfig) {
        this.VDBConfig = VDBConfig;
    }

    /**
     * Get <p>Semantic cache configuration type.</p><p>Valid values:</p><ul><li>ES: ES</li><li>VDB: VDB</li></ul> 
     * @return VectorStoreType <p>Semantic cache configuration type.</p><p>Valid values:</p><ul><li>ES: ES</li><li>VDB: VDB</li></ul>
     */
    public String getVectorStoreType() {
        return this.VectorStoreType;
    }

    /**
     * Set <p>Semantic cache configuration type.</p><p>Valid values:</p><ul><li>ES: ES</li><li>VDB: VDB</li></ul>
     * @param VectorStoreType <p>Semantic cache configuration type.</p><p>Valid values:</p><ul><li>ES: ES</li><li>VDB: VDB</li></ul>
     */
    public void setVectorStoreType(String VectorStoreType) {
        this.VectorStoreType = VectorStoreType;
    }

    /**
     * Get <p>ES configuration information.</p> 
     * @return ESConfig <p>ES configuration information.</p>
     */
    public AIGWESConfig getESConfig() {
        return this.ESConfig;
    }

    /**
     * Set <p>ES configuration information.</p>
     * @param ESConfig <p>ES configuration information.</p>
     */
    public void setESConfig(AIGWESConfig ESConfig) {
        this.ESConfig = ESConfig;
    }

    public AIGWSemanticCacheConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWSemanticCacheConfig(AIGWSemanticCacheConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.SimilarityThreshold != null) {
            this.SimilarityThreshold = new Float(source.SimilarityThreshold);
        }
        if (source.MaxTokenDistance != null) {
            this.MaxTokenDistance = new Long(source.MaxTokenDistance);
        }
        if (source.TTL != null) {
            this.TTL = new Long(source.TTL);
        }
        if (source.VDBConfig != null) {
            this.VDBConfig = new AIGWVDBConfig(source.VDBConfig);
        }
        if (source.VectorStoreType != null) {
            this.VectorStoreType = new String(source.VectorStoreType);
        }
        if (source.ESConfig != null) {
            this.ESConfig = new AIGWESConfig(source.ESConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "SimilarityThreshold", this.SimilarityThreshold);
        this.setParamSimple(map, prefix + "MaxTokenDistance", this.MaxTokenDistance);
        this.setParamSimple(map, prefix + "TTL", this.TTL);
        this.setParamObj(map, prefix + "VDBConfig.", this.VDBConfig);
        this.setParamSimple(map, prefix + "VectorStoreType", this.VectorStoreType);
        this.setParamObj(map, prefix + "ESConfig.", this.ESConfig);

    }
}

