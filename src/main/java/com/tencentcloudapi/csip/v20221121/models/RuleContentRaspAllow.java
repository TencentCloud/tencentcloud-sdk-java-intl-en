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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RuleContentRaspAllow extends AbstractModel {

    /**
    * <p>Allowlist method</p><p>Valid values:</p><ul><li>0: Allowlist by malicious signature</li><li>1: Allowlist by request URL</li><li>2: IP/URL blocking (not supported yet)</li></ul>
    */
    @SerializedName("FilterType")
    @Expose
    private Long FilterType;

    /**
    * <p>Match mode</p><p>Valid values:</p><ul><li>0: Exact match</li><li>1: Prefix match</li><li>2: Suffix match</li><li>4: Any match</li><li>5: Partial match</li><li>6: Regex match</li></ul>
    */
    @SerializedName("MatchMode")
    @Expose
    private Long MatchMode;

    /**
    * <p>Match content.</p>
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * <p>Attack type id.</p>
    */
    @SerializedName("AttackType")
    @Expose
    private String AttackType;

    /**
    * <p>Source IP or IP/IP range. Supports ipv4. Separate multiple entries with semicolons (;).</p>
    */
    @SerializedName("IP")
    @Expose
    private String IP;

    /**
     * Get <p>Allowlist method</p><p>Valid values:</p><ul><li>0: Allowlist by malicious signature</li><li>1: Allowlist by request URL</li><li>2: IP/URL blocking (not supported yet)</li></ul> 
     * @return FilterType <p>Allowlist method</p><p>Valid values:</p><ul><li>0: Allowlist by malicious signature</li><li>1: Allowlist by request URL</li><li>2: IP/URL blocking (not supported yet)</li></ul>
     */
    public Long getFilterType() {
        return this.FilterType;
    }

    /**
     * Set <p>Allowlist method</p><p>Valid values:</p><ul><li>0: Allowlist by malicious signature</li><li>1: Allowlist by request URL</li><li>2: IP/URL blocking (not supported yet)</li></ul>
     * @param FilterType <p>Allowlist method</p><p>Valid values:</p><ul><li>0: Allowlist by malicious signature</li><li>1: Allowlist by request URL</li><li>2: IP/URL blocking (not supported yet)</li></ul>
     */
    public void setFilterType(Long FilterType) {
        this.FilterType = FilterType;
    }

    /**
     * Get <p>Match mode</p><p>Valid values:</p><ul><li>0: Exact match</li><li>1: Prefix match</li><li>2: Suffix match</li><li>4: Any match</li><li>5: Partial match</li><li>6: Regex match</li></ul> 
     * @return MatchMode <p>Match mode</p><p>Valid values:</p><ul><li>0: Exact match</li><li>1: Prefix match</li><li>2: Suffix match</li><li>4: Any match</li><li>5: Partial match</li><li>6: Regex match</li></ul>
     */
    public Long getMatchMode() {
        return this.MatchMode;
    }

    /**
     * Set <p>Match mode</p><p>Valid values:</p><ul><li>0: Exact match</li><li>1: Prefix match</li><li>2: Suffix match</li><li>4: Any match</li><li>5: Partial match</li><li>6: Regex match</li></ul>
     * @param MatchMode <p>Match mode</p><p>Valid values:</p><ul><li>0: Exact match</li><li>1: Prefix match</li><li>2: Suffix match</li><li>4: Any match</li><li>5: Partial match</li><li>6: Regex match</li></ul>
     */
    public void setMatchMode(Long MatchMode) {
        this.MatchMode = MatchMode;
    }

    /**
     * Get <p>Match content.</p> 
     * @return Content <p>Match content.</p>
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set <p>Match content.</p>
     * @param Content <p>Match content.</p>
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get <p>Attack type id.</p> 
     * @return AttackType <p>Attack type id.</p>
     */
    public String getAttackType() {
        return this.AttackType;
    }

    /**
     * Set <p>Attack type id.</p>
     * @param AttackType <p>Attack type id.</p>
     */
    public void setAttackType(String AttackType) {
        this.AttackType = AttackType;
    }

    /**
     * Get <p>Source IP or IP/IP range. Supports ipv4. Separate multiple entries with semicolons (;).</p> 
     * @return IP <p>Source IP or IP/IP range. Supports ipv4. Separate multiple entries with semicolons (;).</p>
     */
    public String getIP() {
        return this.IP;
    }

    /**
     * Set <p>Source IP or IP/IP range. Supports ipv4. Separate multiple entries with semicolons (;).</p>
     * @param IP <p>Source IP or IP/IP range. Supports ipv4. Separate multiple entries with semicolons (;).</p>
     */
    public void setIP(String IP) {
        this.IP = IP;
    }

    public RuleContentRaspAllow() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleContentRaspAllow(RuleContentRaspAllow source) {
        if (source.FilterType != null) {
            this.FilterType = new Long(source.FilterType);
        }
        if (source.MatchMode != null) {
            this.MatchMode = new Long(source.MatchMode);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.AttackType != null) {
            this.AttackType = new String(source.AttackType);
        }
        if (source.IP != null) {
            this.IP = new String(source.IP);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FilterType", this.FilterType);
        this.setParamSimple(map, prefix + "MatchMode", this.MatchMode);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "AttackType", this.AttackType);
        this.setParamSimple(map, prefix + "IP", this.IP);

    }
}

