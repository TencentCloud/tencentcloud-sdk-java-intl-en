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

public class AIGWMCPServerACLResult extends AbstractModel {

    /**
    * <p>Allowlist/blocklist authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>Allow: Allowlist.</li><li>Deny: Blocklist.</li></ul>
    */
    @SerializedName("ACLType")
    @Expose
    private String ACLType;

    /**
    * <p>List of associated consumer IDs.</p>
    */
    @SerializedName("ACLConsumers")
    @Expose
    private AIGWACLSubject [] ACLConsumers;

    /**
    * <p>List of associated consumer group IDs.</p>
    */
    @SerializedName("ACLConsumerGroups")
    @Expose
    private AIGWACLSubject [] ACLConsumerGroups;

    /**
    * <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
    */
    @SerializedName("AuthType")
    @Expose
    private String AuthType;

    /**
     * Get <p>Allowlist/blocklist authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>Allow: Allowlist.</li><li>Deny: Blocklist.</li></ul> 
     * @return ACLType <p>Allowlist/blocklist authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>Allow: Allowlist.</li><li>Deny: Blocklist.</li></ul>
     */
    public String getACLType() {
        return this.ACLType;
    }

    /**
     * Set <p>Allowlist/blocklist authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>Allow: Allowlist.</li><li>Deny: Blocklist.</li></ul>
     * @param ACLType <p>Allowlist/blocklist authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>Allow: Allowlist.</li><li>Deny: Blocklist.</li></ul>
     */
    public void setACLType(String ACLType) {
        this.ACLType = ACLType;
    }

    /**
     * Get <p>List of associated consumer IDs.</p> 
     * @return ACLConsumers <p>List of associated consumer IDs.</p>
     */
    public AIGWACLSubject [] getACLConsumers() {
        return this.ACLConsumers;
    }

    /**
     * Set <p>List of associated consumer IDs.</p>
     * @param ACLConsumers <p>List of associated consumer IDs.</p>
     */
    public void setACLConsumers(AIGWACLSubject [] ACLConsumers) {
        this.ACLConsumers = ACLConsumers;
    }

    /**
     * Get <p>List of associated consumer group IDs.</p> 
     * @return ACLConsumerGroups <p>List of associated consumer group IDs.</p>
     */
    public AIGWACLSubject [] getACLConsumerGroups() {
        return this.ACLConsumerGroups;
    }

    /**
     * Set <p>List of associated consumer group IDs.</p>
     * @param ACLConsumerGroups <p>List of associated consumer group IDs.</p>
     */
    public void setACLConsumerGroups(AIGWACLSubject [] ACLConsumerGroups) {
        this.ACLConsumerGroups = ACLConsumerGroups;
    }

    /**
     * Get <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul> 
     * @return AuthType <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     */
    public String getAuthType() {
        return this.AuthType;
    }

    /**
     * Set <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     * @param AuthType <p>Authentication type.</p><p>Valid values:</p><ul><li>None: No authentication.</li><li>ApiKey: API Key authentication.</li></ul>
     */
    public void setAuthType(String AuthType) {
        this.AuthType = AuthType;
    }

    public AIGWMCPServerACLResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPServerACLResult(AIGWMCPServerACLResult source) {
        if (source.ACLType != null) {
            this.ACLType = new String(source.ACLType);
        }
        if (source.ACLConsumers != null) {
            this.ACLConsumers = new AIGWACLSubject[source.ACLConsumers.length];
            for (int i = 0; i < source.ACLConsumers.length; i++) {
                this.ACLConsumers[i] = new AIGWACLSubject(source.ACLConsumers[i]);
            }
        }
        if (source.ACLConsumerGroups != null) {
            this.ACLConsumerGroups = new AIGWACLSubject[source.ACLConsumerGroups.length];
            for (int i = 0; i < source.ACLConsumerGroups.length; i++) {
                this.ACLConsumerGroups[i] = new AIGWACLSubject(source.ACLConsumerGroups[i]);
            }
        }
        if (source.AuthType != null) {
            this.AuthType = new String(source.AuthType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ACLType", this.ACLType);
        this.setParamArrayObj(map, prefix + "ACLConsumers.", this.ACLConsumers);
        this.setParamArrayObj(map, prefix + "ACLConsumerGroups.", this.ACLConsumerGroups);
        this.setParamSimple(map, prefix + "AuthType", this.AuthType);

    }
}

