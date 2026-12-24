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

public class AIGWMCPRouteCheckResult extends AbstractModel {

    /**
    * <p>Conflicting route ID.</p>
    */
    @SerializedName("ConflictRouteId")
    @Expose
    private String ConflictRouteId;

    /**
    * <p>Whether there is a conflict.</p><p>Enumeration values:</p><ul><li>true: Conflict</li><li>false: No conflict</li></ul>
    */
    @SerializedName("IsConflict")
    @Expose
    private Boolean IsConflict;

    /**
    * <p>Reason for the conflict.</p>
    */
    @SerializedName("Reason")
    @Expose
    private String Reason;

    /**
     * Get <p>Conflicting route ID.</p> 
     * @return ConflictRouteId <p>Conflicting route ID.</p>
     */
    public String getConflictRouteId() {
        return this.ConflictRouteId;
    }

    /**
     * Set <p>Conflicting route ID.</p>
     * @param ConflictRouteId <p>Conflicting route ID.</p>
     */
    public void setConflictRouteId(String ConflictRouteId) {
        this.ConflictRouteId = ConflictRouteId;
    }

    /**
     * Get <p>Whether there is a conflict.</p><p>Enumeration values:</p><ul><li>true: Conflict</li><li>false: No conflict</li></ul> 
     * @return IsConflict <p>Whether there is a conflict.</p><p>Enumeration values:</p><ul><li>true: Conflict</li><li>false: No conflict</li></ul>
     */
    public Boolean getIsConflict() {
        return this.IsConflict;
    }

    /**
     * Set <p>Whether there is a conflict.</p><p>Enumeration values:</p><ul><li>true: Conflict</li><li>false: No conflict</li></ul>
     * @param IsConflict <p>Whether there is a conflict.</p><p>Enumeration values:</p><ul><li>true: Conflict</li><li>false: No conflict</li></ul>
     */
    public void setIsConflict(Boolean IsConflict) {
        this.IsConflict = IsConflict;
    }

    /**
     * Get <p>Reason for the conflict.</p> 
     * @return Reason <p>Reason for the conflict.</p>
     */
    public String getReason() {
        return this.Reason;
    }

    /**
     * Set <p>Reason for the conflict.</p>
     * @param Reason <p>Reason for the conflict.</p>
     */
    public void setReason(String Reason) {
        this.Reason = Reason;
    }

    public AIGWMCPRouteCheckResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWMCPRouteCheckResult(AIGWMCPRouteCheckResult source) {
        if (source.ConflictRouteId != null) {
            this.ConflictRouteId = new String(source.ConflictRouteId);
        }
        if (source.IsConflict != null) {
            this.IsConflict = new Boolean(source.IsConflict);
        }
        if (source.Reason != null) {
            this.Reason = new String(source.Reason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ConflictRouteId", this.ConflictRouteId);
        this.setParamSimple(map, prefix + "IsConflict", this.IsConflict);
        this.setParamSimple(map, prefix + "Reason", this.Reason);

    }
}

