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

public class PermissionGrantItem extends AbstractModel {

    /**
    * Required. User UIN or user group ID. max_len=64
    */
    @SerializedName("PrincipalUin")
    @Expose
    private String PrincipalUin;

    /**
    * Required. See web_standard_enum.proto -> PrincipalType (User / Group / Owner)
    */
    @SerializedName("PrincipalType")
    @Expose
    private String PrincipalType;

    /**
    * Required. Entity ID. max_len=128
    */
    @SerializedName("EntityId")
    @Expose
    private String EntityId;

    /**
    * Required. Entity type. Refer to the values returned by ListEntityTypeMetas.
    */
    @SerializedName("EntityType")
    @Expose
    private String EntityType;

    /**
    * Required. See web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE)
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
     * Get Required. User UIN or user group ID. max_len=64 
     * @return PrincipalUin Required. User UIN or user group ID. max_len=64
     */
    public String getPrincipalUin() {
        return this.PrincipalUin;
    }

    /**
     * Set Required. User UIN or user group ID. max_len=64
     * @param PrincipalUin Required. User UIN or user group ID. max_len=64
     */
    public void setPrincipalUin(String PrincipalUin) {
        this.PrincipalUin = PrincipalUin;
    }

    /**
     * Get Required. See web_standard_enum.proto -> PrincipalType (User / Group / Owner) 
     * @return PrincipalType Required. See web_standard_enum.proto -> PrincipalType (User / Group / Owner)
     */
    public String getPrincipalType() {
        return this.PrincipalType;
    }

    /**
     * Set Required. See web_standard_enum.proto -> PrincipalType (User / Group / Owner)
     * @param PrincipalType Required. See web_standard_enum.proto -> PrincipalType (User / Group / Owner)
     */
    public void setPrincipalType(String PrincipalType) {
        this.PrincipalType = PrincipalType;
    }

    /**
     * Get Required. Entity ID. max_len=128 
     * @return EntityId Required. Entity ID. max_len=128
     */
    public String getEntityId() {
        return this.EntityId;
    }

    /**
     * Set Required. Entity ID. max_len=128
     * @param EntityId Required. Entity ID. max_len=128
     */
    public void setEntityId(String EntityId) {
        this.EntityId = EntityId;
    }

    /**
     * Get Required. Entity type. Refer to the values returned by ListEntityTypeMetas. 
     * @return EntityType Required. Entity type. Refer to the values returned by ListEntityTypeMetas.
     */
    public String getEntityType() {
        return this.EntityType;
    }

    /**
     * Set Required. Entity type. Refer to the values returned by ListEntityTypeMetas.
     * @param EntityType Required. Entity type. Refer to the values returned by ListEntityTypeMetas.
     */
    public void setEntityType(String EntityType) {
        this.EntityType = EntityType;
    }

    /**
     * Get Required. See web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE) 
     * @return Permission Required. See web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE)
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set Required. See web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE)
     * @param Permission Required. See web_standard_enum.proto -> PermissionType (MANAGE / EDIT / RUN / VIEW / USE)
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    public PermissionGrantItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PermissionGrantItem(PermissionGrantItem source) {
        if (source.PrincipalUin != null) {
            this.PrincipalUin = new String(source.PrincipalUin);
        }
        if (source.PrincipalType != null) {
            this.PrincipalType = new String(source.PrincipalType);
        }
        if (source.EntityId != null) {
            this.EntityId = new String(source.EntityId);
        }
        if (source.EntityType != null) {
            this.EntityType = new String(source.EntityType);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PrincipalUin", this.PrincipalUin);
        this.setParamSimple(map, prefix + "PrincipalType", this.PrincipalType);
        this.setParamSimple(map, prefix + "EntityId", this.EntityId);
        this.setParamSimple(map, prefix + "EntityType", this.EntityType);
        this.setParamSimple(map, prefix + "Permission", this.Permission);

    }
}

