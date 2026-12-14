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
package com.tencentcloudapi.cam.v20190116.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateOIDCConfigRequest extends AbstractModel {

    /**
    * <p>Identity provider URL</p>
    */
    @SerializedName("IdentityUrl")
    @Expose
    private String IdentityUrl;

    /**
    * <p>Client ID</p>
    */
    @SerializedName("ClientId")
    @Expose
    private String [] ClientId;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Signature public key, base64 required</p>
    */
    @SerializedName("IdentityKey")
    @Expose
    private String IdentityKey;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>OIDC public key automatic rotation switch</p><p>Enumeration values:</p><ul><li>0: Disable</li><li>1: Enable</li></ul><p>Default value: 0</p>
    */
    @SerializedName("AutoRotateKey")
    @Expose
    private Long AutoRotateKey;

    /**
     * Get <p>Identity provider URL</p> 
     * @return IdentityUrl <p>Identity provider URL</p>
     */
    public String getIdentityUrl() {
        return this.IdentityUrl;
    }

    /**
     * Set <p>Identity provider URL</p>
     * @param IdentityUrl <p>Identity provider URL</p>
     */
    public void setIdentityUrl(String IdentityUrl) {
        this.IdentityUrl = IdentityUrl;
    }

    /**
     * Get <p>Client ID</p> 
     * @return ClientId <p>Client ID</p>
     */
    public String [] getClientId() {
        return this.ClientId;
    }

    /**
     * Set <p>Client ID</p>
     * @param ClientId <p>Client ID</p>
     */
    public void setClientId(String [] ClientId) {
        this.ClientId = ClientId;
    }

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Signature public key, base64 required</p> 
     * @return IdentityKey <p>Signature public key, base64 required</p>
     */
    public String getIdentityKey() {
        return this.IdentityKey;
    }

    /**
     * Set <p>Signature public key, base64 required</p>
     * @param IdentityKey <p>Signature public key, base64 required</p>
     */
    public void setIdentityKey(String IdentityKey) {
        this.IdentityKey = IdentityKey;
    }

    /**
     * Get <p>Description.</p> 
     * @return Description <p>Description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Description.</p>
     * @param Description <p>Description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>OIDC public key automatic rotation switch</p><p>Enumeration values:</p><ul><li>0: Disable</li><li>1: Enable</li></ul><p>Default value: 0</p> 
     * @return AutoRotateKey <p>OIDC public key automatic rotation switch</p><p>Enumeration values:</p><ul><li>0: Disable</li><li>1: Enable</li></ul><p>Default value: 0</p>
     */
    public Long getAutoRotateKey() {
        return this.AutoRotateKey;
    }

    /**
     * Set <p>OIDC public key automatic rotation switch</p><p>Enumeration values:</p><ul><li>0: Disable</li><li>1: Enable</li></ul><p>Default value: 0</p>
     * @param AutoRotateKey <p>OIDC public key automatic rotation switch</p><p>Enumeration values:</p><ul><li>0: Disable</li><li>1: Enable</li></ul><p>Default value: 0</p>
     */
    public void setAutoRotateKey(Long AutoRotateKey) {
        this.AutoRotateKey = AutoRotateKey;
    }

    public UpdateOIDCConfigRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateOIDCConfigRequest(UpdateOIDCConfigRequest source) {
        if (source.IdentityUrl != null) {
            this.IdentityUrl = new String(source.IdentityUrl);
        }
        if (source.ClientId != null) {
            this.ClientId = new String[source.ClientId.length];
            for (int i = 0; i < source.ClientId.length; i++) {
                this.ClientId[i] = new String(source.ClientId[i]);
            }
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.IdentityKey != null) {
            this.IdentityKey = new String(source.IdentityKey);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.AutoRotateKey != null) {
            this.AutoRotateKey = new Long(source.AutoRotateKey);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IdentityUrl", this.IdentityUrl);
        this.setParamArraySimple(map, prefix + "ClientId.", this.ClientId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "IdentityKey", this.IdentityKey);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "AutoRotateKey", this.AutoRotateKey);

    }
}

