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

public class AddConsoleUsersRequest extends AbstractModel {

    /**
    * <p>List of role IDs, which can be obtained through the ListConsoleRoles API.</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul>
    */
    @SerializedName("RoleIds")
    @Expose
    private String [] RoleIds;

    /**
    * <p>List of user UINs. A maximum of 100 UINs can be passed in at a time. Either this parameter or UserNames must be passed in. If both are passed in or neither is passed in, an error will be returned. Only accounts that already exist in CAM can be added.</p>
    */
    @SerializedName("UserUins")
    @Expose
    private String [] UserUins;

    /**
    * <p>List of SSO account names for the roles to create. Either this parameter or UserUins must be passed in. If both are passed in or neither is passed in, an error will be returned.</p><p>Input limits: Letters, digits, and the characters +=,.@-_. A maximum of 64 characters.</p>
    */
    @SerializedName("UserNames")
    @Expose
    private String [] UserNames;

    /**
    * <p>Cam role ID</p><p>ID of the role whose identity provider type is SAML and that supports console login. You can call the GetRole API to obtain the Role ID: https://www.tencentcloud.com/document/product/598/36221?from_cn_redirect=1</p>
    */
    @SerializedName("CamRoleId")
    @Expose
    private String CamRoleId;

    /**
     * Get <p>List of role IDs, which can be obtained through the ListConsoleRoles API.</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul> 
     * @return RoleIds <p>List of role IDs, which can be obtained through the ListConsoleRoles API.</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul>
     */
    public String [] getRoleIds() {
        return this.RoleIds;
    }

    /**
     * Set <p>List of role IDs, which can be obtained through the ListConsoleRoles API.</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul>
     * @param RoleIds <p>List of role IDs, which can be obtained through the ListConsoleRoles API.</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul>
     */
    public void setRoleIds(String [] RoleIds) {
        this.RoleIds = RoleIds;
    }

    /**
     * Get <p>List of user UINs. A maximum of 100 UINs can be passed in at a time. Either this parameter or UserNames must be passed in. If both are passed in or neither is passed in, an error will be returned. Only accounts that already exist in CAM can be added.</p> 
     * @return UserUins <p>List of user UINs. A maximum of 100 UINs can be passed in at a time. Either this parameter or UserNames must be passed in. If both are passed in or neither is passed in, an error will be returned. Only accounts that already exist in CAM can be added.</p>
     */
    public String [] getUserUins() {
        return this.UserUins;
    }

    /**
     * Set <p>List of user UINs. A maximum of 100 UINs can be passed in at a time. Either this parameter or UserNames must be passed in. If both are passed in or neither is passed in, an error will be returned. Only accounts that already exist in CAM can be added.</p>
     * @param UserUins <p>List of user UINs. A maximum of 100 UINs can be passed in at a time. Either this parameter or UserNames must be passed in. If both are passed in or neither is passed in, an error will be returned. Only accounts that already exist in CAM can be added.</p>
     */
    public void setUserUins(String [] UserUins) {
        this.UserUins = UserUins;
    }

    /**
     * Get <p>List of SSO account names for the roles to create. Either this parameter or UserUins must be passed in. If both are passed in or neither is passed in, an error will be returned.</p><p>Input limits: Letters, digits, and the characters +=,.@-_. A maximum of 64 characters.</p> 
     * @return UserNames <p>List of SSO account names for the roles to create. Either this parameter or UserUins must be passed in. If both are passed in or neither is passed in, an error will be returned.</p><p>Input limits: Letters, digits, and the characters +=,.@-_. A maximum of 64 characters.</p>
     */
    public String [] getUserNames() {
        return this.UserNames;
    }

    /**
     * Set <p>List of SSO account names for the roles to create. Either this parameter or UserUins must be passed in. If both are passed in or neither is passed in, an error will be returned.</p><p>Input limits: Letters, digits, and the characters +=,.@-_. A maximum of 64 characters.</p>
     * @param UserNames <p>List of SSO account names for the roles to create. Either this parameter or UserUins must be passed in. If both are passed in or neither is passed in, an error will be returned.</p><p>Input limits: Letters, digits, and the characters +=,.@-_. A maximum of 64 characters.</p>
     */
    public void setUserNames(String [] UserNames) {
        this.UserNames = UserNames;
    }

    /**
     * Get <p>Cam role ID</p><p>ID of the role whose identity provider type is SAML and that supports console login. You can call the GetRole API to obtain the Role ID: https://www.tencentcloud.com/document/product/598/36221?from_cn_redirect=1</p> 
     * @return CamRoleId <p>Cam role ID</p><p>ID of the role whose identity provider type is SAML and that supports console login. You can call the GetRole API to obtain the Role ID: https://www.tencentcloud.com/document/product/598/36221?from_cn_redirect=1</p>
     */
    public String getCamRoleId() {
        return this.CamRoleId;
    }

    /**
     * Set <p>Cam role ID</p><p>ID of the role whose identity provider type is SAML and that supports console login. You can call the GetRole API to obtain the Role ID: https://www.tencentcloud.com/document/product/598/36221?from_cn_redirect=1</p>
     * @param CamRoleId <p>Cam role ID</p><p>ID of the role whose identity provider type is SAML and that supports console login. You can call the GetRole API to obtain the Role ID: https://www.tencentcloud.com/document/product/598/36221?from_cn_redirect=1</p>
     */
    public void setCamRoleId(String CamRoleId) {
        this.CamRoleId = CamRoleId;
    }

    public AddConsoleUsersRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AddConsoleUsersRequest(AddConsoleUsersRequest source) {
        if (source.RoleIds != null) {
            this.RoleIds = new String[source.RoleIds.length];
            for (int i = 0; i < source.RoleIds.length; i++) {
                this.RoleIds[i] = new String(source.RoleIds[i]);
            }
        }
        if (source.UserUins != null) {
            this.UserUins = new String[source.UserUins.length];
            for (int i = 0; i < source.UserUins.length; i++) {
                this.UserUins[i] = new String(source.UserUins[i]);
            }
        }
        if (source.UserNames != null) {
            this.UserNames = new String[source.UserNames.length];
            for (int i = 0; i < source.UserNames.length; i++) {
                this.UserNames[i] = new String(source.UserNames[i]);
            }
        }
        if (source.CamRoleId != null) {
            this.CamRoleId = new String(source.CamRoleId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "RoleIds.", this.RoleIds);
        this.setParamArraySimple(map, prefix + "UserUins.", this.UserUins);
        this.setParamArraySimple(map, prefix + "UserNames.", this.UserNames);
        this.setParamSimple(map, prefix + "CamRoleId", this.CamRoleId);

    }
}

