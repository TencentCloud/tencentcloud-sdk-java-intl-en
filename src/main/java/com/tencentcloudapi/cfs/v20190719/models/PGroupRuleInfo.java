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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PGroupRuleInfo extends AbstractModel {

    /**
    * Rule ID
    */
    @SerializedName("RuleId")
    @Expose
    private String RuleId;

    /**
    * Accessible Client IP
    */
    @SerializedName("AuthClientIp")
    @Expose
    private String AuthClientIp;

    /**
    * Read-write permissions. Wherein, "RO" indicates read-only and "RW" indicates read-write.
    */
    @SerializedName("RWPermission")
    @Expose
    private String RWPermission;

    /**
    * all_squash: All access users (including root users) are mapped to anonymous users or groups.
no_all_squash: All access users (including root users) retain their original UID/GID information.
root_squash: Maps root users to anonymous users or groups, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as that of no_all_squash. All access users (including root users) retain their original UID/GID information.

    */
    @SerializedName("UserPermission")
    @Expose
    private String UserPermission;

    /**
    * Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest.
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
     * Get Rule ID 
     * @return RuleId Rule ID
     */
    public String getRuleId() {
        return this.RuleId;
    }

    /**
     * Set Rule ID
     * @param RuleId Rule ID
     */
    public void setRuleId(String RuleId) {
        this.RuleId = RuleId;
    }

    /**
     * Get Accessible Client IP 
     * @return AuthClientIp Accessible Client IP
     */
    public String getAuthClientIp() {
        return this.AuthClientIp;
    }

    /**
     * Set Accessible Client IP
     * @param AuthClientIp Accessible Client IP
     */
    public void setAuthClientIp(String AuthClientIp) {
        this.AuthClientIp = AuthClientIp;
    }

    /**
     * Get Read-write permissions. Wherein, "RO" indicates read-only and "RW" indicates read-write. 
     * @return RWPermission Read-write permissions. Wherein, "RO" indicates read-only and "RW" indicates read-write.
     */
    public String getRWPermission() {
        return this.RWPermission;
    }

    /**
     * Set Read-write permissions. Wherein, "RO" indicates read-only and "RW" indicates read-write.
     * @param RWPermission Read-write permissions. Wherein, "RO" indicates read-only and "RW" indicates read-write.
     */
    public void setRWPermission(String RWPermission) {
        this.RWPermission = RWPermission;
    }

    /**
     * Get all_squash: All access users (including root users) are mapped to anonymous users or groups.
no_all_squash: All access users (including root users) retain their original UID/GID information.
root_squash: Maps root users to anonymous users or groups, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as that of no_all_squash. All access users (including root users) retain their original UID/GID information.
 
     * @return UserPermission all_squash: All access users (including root users) are mapped to anonymous users or groups.
no_all_squash: All access users (including root users) retain their original UID/GID information.
root_squash: Maps root users to anonymous users or groups, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as that of no_all_squash. All access users (including root users) retain their original UID/GID information.

     */
    public String getUserPermission() {
        return this.UserPermission;
    }

    /**
     * Set all_squash: All access users (including root users) are mapped to anonymous users or groups.
no_all_squash: All access users (including root users) retain their original UID/GID information.
root_squash: Maps root users to anonymous users or groups, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as that of no_all_squash. All access users (including root users) retain their original UID/GID information.

     * @param UserPermission all_squash: All access users (including root users) are mapped to anonymous users or groups.
no_all_squash: All access users (including root users) retain their original UID/GID information.
root_squash: Maps root users to anonymous users or groups, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as that of no_all_squash. All access users (including root users) retain their original UID/GID information.

     */
    public void setUserPermission(String UserPermission) {
        this.UserPermission = UserPermission;
    }

    /**
     * Get Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest. 
     * @return Priority Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest.
     */
    public Long getPriority() {
        return this.Priority;
    }

    /**
     * Set Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest.
     * @param Priority Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest.
     */
    public void setPriority(Long Priority) {
        this.Priority = Priority;
    }

    public PGroupRuleInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PGroupRuleInfo(PGroupRuleInfo source) {
        if (source.RuleId != null) {
            this.RuleId = new String(source.RuleId);
        }
        if (source.AuthClientIp != null) {
            this.AuthClientIp = new String(source.AuthClientIp);
        }
        if (source.RWPermission != null) {
            this.RWPermission = new String(source.RWPermission);
        }
        if (source.UserPermission != null) {
            this.UserPermission = new String(source.UserPermission);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RuleId", this.RuleId);
        this.setParamSimple(map, prefix + "AuthClientIp", this.AuthClientIp);
        this.setParamSimple(map, prefix + "RWPermission", this.RWPermission);
        this.setParamSimple(map, prefix + "UserPermission", this.UserPermission);
        this.setParamSimple(map, prefix + "Priority", this.Priority);

    }
}

