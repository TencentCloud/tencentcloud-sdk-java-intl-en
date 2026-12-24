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

public class AIGWHeaderRule extends AbstractModel {

    /**
    * <p>Header Key.</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Header matching rule.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
    */
    @SerializedName("MatchType")
    @Expose
    private String MatchType;

    /**
    * <p>Value to match for the Header.</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
     * Get <p>Header Key.</p> 
     * @return Key <p>Header Key.</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>Header Key.</p>
     * @param Key <p>Header Key.</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Header matching rule.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul> 
     * @return MatchType <p>Header matching rule.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     */
    public String getMatchType() {
        return this.MatchType;
    }

    /**
     * Set <p>Header matching rule.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     * @param MatchType <p>Header matching rule.</p><p>Enumeration values:</p><ul><li>Exact</li><li>Prefix</li><li>Regex</li></ul>
     */
    public void setMatchType(String MatchType) {
        this.MatchType = MatchType;
    }

    /**
     * Get <p>Value to match for the Header.</p> 
     * @return Value <p>Value to match for the Header.</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>Value to match for the Header.</p>
     * @param Value <p>Value to match for the Header.</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    public AIGWHeaderRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWHeaderRule(AIGWHeaderRule source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.MatchType != null) {
            this.MatchType = new String(source.MatchType);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "MatchType", this.MatchType);
        this.setParamSimple(map, prefix + "Value", this.Value);

    }
}

