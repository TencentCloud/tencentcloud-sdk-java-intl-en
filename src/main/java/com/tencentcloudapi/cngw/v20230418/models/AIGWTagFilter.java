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

public class AIGWTagFilter extends AbstractModel {

    /**
    * <p>Matching policy.</p><p>Enumeration values:</p><ul><li>AND</li><li>OR</li></ul>
    */
    @SerializedName("MatchStrategy")
    @Expose
    private String MatchStrategy;

    /**
    * <p>Tag.</p>
    */
    @SerializedName("Tags")
    @Expose
    private String [] Tags;

    /**
     * Get <p>Matching policy.</p><p>Enumeration values:</p><ul><li>AND</li><li>OR</li></ul> 
     * @return MatchStrategy <p>Matching policy.</p><p>Enumeration values:</p><ul><li>AND</li><li>OR</li></ul>
     */
    public String getMatchStrategy() {
        return this.MatchStrategy;
    }

    /**
     * Set <p>Matching policy.</p><p>Enumeration values:</p><ul><li>AND</li><li>OR</li></ul>
     * @param MatchStrategy <p>Matching policy.</p><p>Enumeration values:</p><ul><li>AND</li><li>OR</li></ul>
     */
    public void setMatchStrategy(String MatchStrategy) {
        this.MatchStrategy = MatchStrategy;
    }

    /**
     * Get <p>Tag.</p> 
     * @return Tags <p>Tag.</p>
     */
    public String [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag.</p>
     * @param Tags <p>Tag.</p>
     */
    public void setTags(String [] Tags) {
        this.Tags = Tags;
    }

    public AIGWTagFilter() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWTagFilter(AIGWTagFilter source) {
        if (source.MatchStrategy != null) {
            this.MatchStrategy = new String(source.MatchStrategy);
        }
        if (source.Tags != null) {
            this.Tags = new String[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new String(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "MatchStrategy", this.MatchStrategy);
        this.setParamArraySimple(map, prefix + "Tags.", this.Tags);

    }
}

