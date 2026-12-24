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

public class AIGWRouteSessionAffinityConfig extends AbstractModel {

    /**
    * <p>Whether to enable session affinity.</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Boolean Enabled;

    /**
    * <p>Affinity parameter type.</p><p>Enumeration values:</p><ul><li>header: Request header</li><li>consumer: Consumer</li></ul>
    */
    @SerializedName("SessionKeySource")
    @Expose
    private String SessionKeySource;

    /**
    * <p>Affinity validity period.</p><p>Unit: seconds (s)</p>
    */
    @SerializedName("TTLSeconds")
    @Expose
    private Long TTLSeconds;

    /**
    * <p>Request header parameter name.</p>
    */
    @SerializedName("HeaderName")
    @Expose
    private String HeaderName;

    /**
     * Get <p>Whether to enable session affinity.</p> 
     * @return Enabled <p>Whether to enable session affinity.</p>
     */
    public Boolean getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>Whether to enable session affinity.</p>
     * @param Enabled <p>Whether to enable session affinity.</p>
     */
    public void setEnabled(Boolean Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>Affinity parameter type.</p><p>Enumeration values:</p><ul><li>header: Request header</li><li>consumer: Consumer</li></ul> 
     * @return SessionKeySource <p>Affinity parameter type.</p><p>Enumeration values:</p><ul><li>header: Request header</li><li>consumer: Consumer</li></ul>
     */
    public String getSessionKeySource() {
        return this.SessionKeySource;
    }

    /**
     * Set <p>Affinity parameter type.</p><p>Enumeration values:</p><ul><li>header: Request header</li><li>consumer: Consumer</li></ul>
     * @param SessionKeySource <p>Affinity parameter type.</p><p>Enumeration values:</p><ul><li>header: Request header</li><li>consumer: Consumer</li></ul>
     */
    public void setSessionKeySource(String SessionKeySource) {
        this.SessionKeySource = SessionKeySource;
    }

    /**
     * Get <p>Affinity validity period.</p><p>Unit: seconds (s)</p> 
     * @return TTLSeconds <p>Affinity validity period.</p><p>Unit: seconds (s)</p>
     */
    public Long getTTLSeconds() {
        return this.TTLSeconds;
    }

    /**
     * Set <p>Affinity validity period.</p><p>Unit: seconds (s)</p>
     * @param TTLSeconds <p>Affinity validity period.</p><p>Unit: seconds (s)</p>
     */
    public void setTTLSeconds(Long TTLSeconds) {
        this.TTLSeconds = TTLSeconds;
    }

    /**
     * Get <p>Request header parameter name.</p> 
     * @return HeaderName <p>Request header parameter name.</p>
     */
    public String getHeaderName() {
        return this.HeaderName;
    }

    /**
     * Set <p>Request header parameter name.</p>
     * @param HeaderName <p>Request header parameter name.</p>
     */
    public void setHeaderName(String HeaderName) {
        this.HeaderName = HeaderName;
    }

    public AIGWRouteSessionAffinityConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWRouteSessionAffinityConfig(AIGWRouteSessionAffinityConfig source) {
        if (source.Enabled != null) {
            this.Enabled = new Boolean(source.Enabled);
        }
        if (source.SessionKeySource != null) {
            this.SessionKeySource = new String(source.SessionKeySource);
        }
        if (source.TTLSeconds != null) {
            this.TTLSeconds = new Long(source.TTLSeconds);
        }
        if (source.HeaderName != null) {
            this.HeaderName = new String(source.HeaderName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "SessionKeySource", this.SessionKeySource);
        this.setParamSimple(map, prefix + "TTLSeconds", this.TTLSeconds);
        this.setParamSimple(map, prefix + "HeaderName", this.HeaderName);

    }
}

