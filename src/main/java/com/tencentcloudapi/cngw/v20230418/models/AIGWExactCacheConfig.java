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

public class AIGWExactCacheConfig extends AbstractModel {

    /**
    * <p>Enable precise cache.</p>
    */
    @SerializedName("Enable")
    @Expose
    private Boolean Enable;

    /**
    * <p>Cache timeout period.</p>
    */
    @SerializedName("TTL")
    @Expose
    private Long TTL;

    /**
    * <p>Cache policy.</p>
    */
    @SerializedName("CacheKeyStrategy")
    @Expose
    private String CacheKeyStrategy;

    /**
    * <p>Cache dimension.</p><p>Valid values:</p><ul><li>OnlyMessage: Message only</li><li>MessageWithTool: Message and tool</li></ul>
    */
    @SerializedName("CacheKeyDimension")
    @Expose
    private String CacheKeyDimension;

    /**
    * <p>Maximum conversation depth.</p>
    */
    @SerializedName("MaxChainDepth")
    @Expose
    private Long MaxChainDepth;

    /**
    * <p>redis configuration.</p>
    */
    @SerializedName("RedisConfig")
    @Expose
    private AIGWRedisConfig RedisConfig;

    /**
     * Get <p>Enable precise cache.</p> 
     * @return Enable <p>Enable precise cache.</p>
     */
    public Boolean getEnable() {
        return this.Enable;
    }

    /**
     * Set <p>Enable precise cache.</p>
     * @param Enable <p>Enable precise cache.</p>
     */
    public void setEnable(Boolean Enable) {
        this.Enable = Enable;
    }

    /**
     * Get <p>Cache timeout period.</p> 
     * @return TTL <p>Cache timeout period.</p>
     */
    public Long getTTL() {
        return this.TTL;
    }

    /**
     * Set <p>Cache timeout period.</p>
     * @param TTL <p>Cache timeout period.</p>
     */
    public void setTTL(Long TTL) {
        this.TTL = TTL;
    }

    /**
     * Get <p>Cache policy.</p> 
     * @return CacheKeyStrategy <p>Cache policy.</p>
     */
    public String getCacheKeyStrategy() {
        return this.CacheKeyStrategy;
    }

    /**
     * Set <p>Cache policy.</p>
     * @param CacheKeyStrategy <p>Cache policy.</p>
     */
    public void setCacheKeyStrategy(String CacheKeyStrategy) {
        this.CacheKeyStrategy = CacheKeyStrategy;
    }

    /**
     * Get <p>Cache dimension.</p><p>Valid values:</p><ul><li>OnlyMessage: Message only</li><li>MessageWithTool: Message and tool</li></ul> 
     * @return CacheKeyDimension <p>Cache dimension.</p><p>Valid values:</p><ul><li>OnlyMessage: Message only</li><li>MessageWithTool: Message and tool</li></ul>
     */
    public String getCacheKeyDimension() {
        return this.CacheKeyDimension;
    }

    /**
     * Set <p>Cache dimension.</p><p>Valid values:</p><ul><li>OnlyMessage: Message only</li><li>MessageWithTool: Message and tool</li></ul>
     * @param CacheKeyDimension <p>Cache dimension.</p><p>Valid values:</p><ul><li>OnlyMessage: Message only</li><li>MessageWithTool: Message and tool</li></ul>
     */
    public void setCacheKeyDimension(String CacheKeyDimension) {
        this.CacheKeyDimension = CacheKeyDimension;
    }

    /**
     * Get <p>Maximum conversation depth.</p> 
     * @return MaxChainDepth <p>Maximum conversation depth.</p>
     */
    public Long getMaxChainDepth() {
        return this.MaxChainDepth;
    }

    /**
     * Set <p>Maximum conversation depth.</p>
     * @param MaxChainDepth <p>Maximum conversation depth.</p>
     */
    public void setMaxChainDepth(Long MaxChainDepth) {
        this.MaxChainDepth = MaxChainDepth;
    }

    /**
     * Get <p>redis configuration.</p> 
     * @return RedisConfig <p>redis configuration.</p>
     */
    public AIGWRedisConfig getRedisConfig() {
        return this.RedisConfig;
    }

    /**
     * Set <p>redis configuration.</p>
     * @param RedisConfig <p>redis configuration.</p>
     */
    public void setRedisConfig(AIGWRedisConfig RedisConfig) {
        this.RedisConfig = RedisConfig;
    }

    public AIGWExactCacheConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWExactCacheConfig(AIGWExactCacheConfig source) {
        if (source.Enable != null) {
            this.Enable = new Boolean(source.Enable);
        }
        if (source.TTL != null) {
            this.TTL = new Long(source.TTL);
        }
        if (source.CacheKeyStrategy != null) {
            this.CacheKeyStrategy = new String(source.CacheKeyStrategy);
        }
        if (source.CacheKeyDimension != null) {
            this.CacheKeyDimension = new String(source.CacheKeyDimension);
        }
        if (source.MaxChainDepth != null) {
            this.MaxChainDepth = new Long(source.MaxChainDepth);
        }
        if (source.RedisConfig != null) {
            this.RedisConfig = new AIGWRedisConfig(source.RedisConfig);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enable", this.Enable);
        this.setParamSimple(map, prefix + "TTL", this.TTL);
        this.setParamSimple(map, prefix + "CacheKeyStrategy", this.CacheKeyStrategy);
        this.setParamSimple(map, prefix + "CacheKeyDimension", this.CacheKeyDimension);
        this.setParamSimple(map, prefix + "MaxChainDepth", this.MaxChainDepth);
        this.setParamObj(map, prefix + "RedisConfig.", this.RedisConfig);

    }
}

