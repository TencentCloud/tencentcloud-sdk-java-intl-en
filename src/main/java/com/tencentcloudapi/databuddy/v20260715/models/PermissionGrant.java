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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class PermissionGrant extends AbstractModel {

    /**
    * User UIN or user group ID.
    */
    @SerializedName("PrincipalUin")
    @Expose
    private String PrincipalUin;

    /**
    * Reference: web_standard_enum.proto -> PrincipalType (User / Group / Owner).
    */
    @SerializedName("PrincipalType")
    @Expose
    private String PrincipalType;

    /**
    * Username or user group name.
    */
    @SerializedName("PrincipalName")
    @Expose
    private String PrincipalName;

    /**
    * Reference: web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE).
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * Indicates whether it is inherited from the parent.
    */
    @SerializedName("IsInherit")
    @Expose
    private Boolean IsInherit;

    /**
    * Indicates whether it is the entity owner.
    */
    @SerializedName("IsOwner")
    @Expose
    private Boolean IsOwner;

    /**
    * Indicates whether it is a system administrator.
    */
    @SerializedName("IsAdmin")
    @Expose
    private Boolean IsAdmin;

    /**
     * Get User UIN or user group ID. 
     * @return PrincipalUin User UIN or user group ID.
     */
    public String getPrincipalUin() {
        return this.PrincipalUin;
    }

    /**
     * Set User UIN or user group ID.
     * @param PrincipalUin User UIN or user group ID.
     */
    public void setPrincipalUin(String PrincipalUin) {
        this.PrincipalUin = PrincipalUin;
    }

    /**
     * Get Reference: web_standard_enum.proto -> PrincipalType (User / Group / Owner). 
     * @return PrincipalType Reference: web_standard_enum.proto -> PrincipalType (User / Group / Owner).
     */
    public String getPrincipalType() {
        return this.PrincipalType;
    }

    /**
     * Set Reference: web_standard_enum.proto -> PrincipalType (User / Group / Owner).
     * @param PrincipalType Reference: web_standard_enum.proto -> PrincipalType (User / Group / Owner).
     */
    public void setPrincipalType(String PrincipalType) {
        this.PrincipalType = PrincipalType;
    }

    /**
     * Get Username or user group name. 
     * @return PrincipalName Username or user group name.
     */
    public String getPrincipalName() {
        return this.PrincipalName;
    }

    /**
     * Set Username or user group name.
     * @param PrincipalName Username or user group name.
     */
    public void setPrincipalName(String PrincipalName) {
        this.PrincipalName = PrincipalName;
    }

    /**
     * Get Reference: web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE). 
     * @return Permission Reference: web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE).
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set Reference: web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE).
     * @param Permission Reference: web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE).
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get Indicates whether it is inherited from the parent. 
     * @return IsInherit Indicates whether it is inherited from the parent.
     */
    public Boolean getIsInherit() {
        return this.IsInherit;
    }

    /**
     * Set Indicates whether it is inherited from the parent.
     * @param IsInherit Indicates whether it is inherited from the parent.
     */
    public void setIsInherit(Boolean IsInherit) {
        this.IsInherit = IsInherit;
    }

    /**
     * Get Indicates whether it is the entity owner. 
     * @return IsOwner Indicates whether it is the entity owner.
     */
    public Boolean getIsOwner() {
        return this.IsOwner;
    }

    /**
     * Set Indicates whether it is the entity owner.
     * @param IsOwner Indicates whether it is the entity owner.
     */
    public void setIsOwner(Boolean IsOwner) {
        this.IsOwner = IsOwner;
    }

    /**
     * Get Indicates whether it is a system administrator. 
     * @return IsAdmin Indicates whether it is a system administrator.
     */
    public Boolean getIsAdmin() {
        return this.IsAdmin;
    }

    /**
     * Set Indicates whether it is a system administrator.
     * @param IsAdmin Indicates whether it is a system administrator.
     */
    public void setIsAdmin(Boolean IsAdmin) {
        this.IsAdmin = IsAdmin;
    }

    public PermissionGrant() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PermissionGrant(PermissionGrant source) {
        if (source.PrincipalUin != null) {
            this.PrincipalUin = new String(source.PrincipalUin);
        }
        if (source.PrincipalType != null) {
            this.PrincipalType = new String(source.PrincipalType);
        }
        if (source.PrincipalName != null) {
            this.PrincipalName = new String(source.PrincipalName);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.IsInherit != null) {
            this.IsInherit = new Boolean(source.IsInherit);
        }
        if (source.IsOwner != null) {
            this.IsOwner = new Boolean(source.IsOwner);
        }
        if (source.IsAdmin != null) {
            this.IsAdmin = new Boolean(source.IsAdmin);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrincipalUin", this.PrincipalUin);
        this.setParamSimple(map, prefix + "PrincipalType", this.PrincipalType);
        this.setParamSimple(map, prefix + "PrincipalName", this.PrincipalName);
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamSimple(map, prefix + "IsInherit", this.IsInherit);
        this.setParamSimple(map, prefix + "IsOwner", this.IsOwner);
        this.setParamSimple(map, prefix + "IsAdmin", this.IsAdmin);

    }
}

