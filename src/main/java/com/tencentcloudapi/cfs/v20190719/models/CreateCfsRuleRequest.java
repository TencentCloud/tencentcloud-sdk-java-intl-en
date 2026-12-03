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

public class CreateCfsRuleRequest extends AbstractModel {

    /**
    * Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
    */
    @SerializedName("PGroupId")
    @Expose
    private String PGroupId;

    /**
    * Enter a single IP or IP range, such as 10.1.10.11 or 10.10.1.0/24. The default address is *, indicating that all IPs are allowed. Be sure to enter the CVM instance's private network IP.
    */
    @SerializedName("AuthClientIp")
    @Expose
    private String AuthClientIp;

    /**
    * Rule priority. The parameter range is 1–100. "1" indicates the highest and "100" indicates the lowest.
    */
    @SerializedName("Priority")
    @Expose
    private Long Priority;

    /**
    * Read-write permissions. The value can be RO or RW. Wherein, "RO" indicates read-only and "RW" indicates read-write. It is read-only by default if not specified.
    */
    @SerializedName("RWPermission")
    @Expose
    private String RWPermission;

    /**
    * User permissions. Valid values: all_squash, no_all_squash, root_squash, and no_root_squash. The default value is root_squash
all_squash: All access users (including root) are mapped to anonymous users or user groups.
no_all_squash: All access users (including root) retain their original UID/GID information.
root_squash: Maps the root user to an anonymous user or user group, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as no_all_squash. All access users (including root) retain their original UID/GID information.

    */
    @SerializedName("UserPermission")
    @Expose
    private String UserPermission;

    /**
     * Get Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1). 
     * @return PGroupId Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     */
    public String getPGroupId() {
        return this.PGroupId;
    }

    /**
     * Set Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     * @param PGroupId Permission group ID, which can be obtained through the [DescribeCfsPGroups API](https://www.tencentcloud.com/document/api/582/38157?from_cn_redirect=1).
     */
    public void setPGroupId(String PGroupId) {
        this.PGroupId = PGroupId;
    }

    /**
     * Get Enter a single IP or IP range, such as 10.1.10.11 or 10.10.1.0/24. The default address is *, indicating that all IPs are allowed. Be sure to enter the CVM instance's private network IP. 
     * @return AuthClientIp Enter a single IP or IP range, such as 10.1.10.11 or 10.10.1.0/24. The default address is *, indicating that all IPs are allowed. Be sure to enter the CVM instance's private network IP.
     */
    public String getAuthClientIp() {
        return this.AuthClientIp;
    }

    /**
     * Set Enter a single IP or IP range, such as 10.1.10.11 or 10.10.1.0/24. The default address is *, indicating that all IPs are allowed. Be sure to enter the CVM instance's private network IP.
     * @param AuthClientIp Enter a single IP or IP range, such as 10.1.10.11 or 10.10.1.0/24. The default address is *, indicating that all IPs are allowed. Be sure to enter the CVM instance's private network IP.
     */
    public void setAuthClientIp(String AuthClientIp) {
        this.AuthClientIp = AuthClientIp;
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

    /**
     * Get Read-write permissions. The value can be RO or RW. Wherein, "RO" indicates read-only and "RW" indicates read-write. It is read-only by default if not specified. 
     * @return RWPermission Read-write permissions. The value can be RO or RW. Wherein, "RO" indicates read-only and "RW" indicates read-write. It is read-only by default if not specified.
     */
    public String getRWPermission() {
        return this.RWPermission;
    }

    /**
     * Set Read-write permissions. The value can be RO or RW. Wherein, "RO" indicates read-only and "RW" indicates read-write. It is read-only by default if not specified.
     * @param RWPermission Read-write permissions. The value can be RO or RW. Wherein, "RO" indicates read-only and "RW" indicates read-write. It is read-only by default if not specified.
     */
    public void setRWPermission(String RWPermission) {
        this.RWPermission = RWPermission;
    }

    /**
     * Get User permissions. Valid values: all_squash, no_all_squash, root_squash, and no_root_squash. The default value is root_squash
all_squash: All access users (including root) are mapped to anonymous users or user groups.
no_all_squash: All access users (including root) retain their original UID/GID information.
root_squash: Maps the root user to an anonymous user or user group, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as no_all_squash. All access users (including root) retain their original UID/GID information.
 
     * @return UserPermission User permissions. Valid values: all_squash, no_all_squash, root_squash, and no_root_squash. The default value is root_squash
all_squash: All access users (including root) are mapped to anonymous users or user groups.
no_all_squash: All access users (including root) retain their original UID/GID information.
root_squash: Maps the root user to an anonymous user or user group, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as no_all_squash. All access users (including root) retain their original UID/GID information.

     */
    public String getUserPermission() {
        return this.UserPermission;
    }

    /**
     * Set User permissions. Valid values: all_squash, no_all_squash, root_squash, and no_root_squash. The default value is root_squash
all_squash: All access users (including root) are mapped to anonymous users or user groups.
no_all_squash: All access users (including root) retain their original UID/GID information.
root_squash: Maps the root user to an anonymous user or user group, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as no_all_squash. All access users (including root) retain their original UID/GID information.

     * @param UserPermission User permissions. Valid values: all_squash, no_all_squash, root_squash, and no_root_squash. The default value is root_squash
all_squash: All access users (including root) are mapped to anonymous users or user groups.
no_all_squash: All access users (including root) retain their original UID/GID information.
root_squash: Maps the root user to an anonymous user or user group, while non-root users retain their original UID/GID information.
no_root_squash: The effect is the same as no_all_squash. All access users (including root) retain their original UID/GID information.

     */
    public void setUserPermission(String UserPermission) {
        this.UserPermission = UserPermission;
    }

    public CreateCfsRuleRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateCfsRuleRequest(CreateCfsRuleRequest source) {
        if (source.PGroupId != null) {
            this.PGroupId = new String(source.PGroupId);
        }
        if (source.AuthClientIp != null) {
            this.AuthClientIp = new String(source.AuthClientIp);
        }
        if (source.Priority != null) {
            this.Priority = new Long(source.Priority);
        }
        if (source.RWPermission != null) {
            this.RWPermission = new String(source.RWPermission);
        }
        if (source.UserPermission != null) {
            this.UserPermission = new String(source.UserPermission);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PGroupId", this.PGroupId);
        this.setParamSimple(map, prefix + "AuthClientIp", this.AuthClientIp);
        this.setParamSimple(map, prefix + "Priority", this.Priority);
        this.setParamSimple(map, prefix + "RWPermission", this.RWPermission);
        this.setParamSimple(map, prefix + "UserPermission", this.UserPermission);

    }
}

