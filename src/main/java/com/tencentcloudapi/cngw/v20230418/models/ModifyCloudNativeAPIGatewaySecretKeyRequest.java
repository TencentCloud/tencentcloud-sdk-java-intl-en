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

public class ModifyCloudNativeAPIGatewaySecretKeyRequest extends AbstractModel {

    /**
    * Instance ID.
    */
    @SerializedName("GatewayId")
    @Expose
    private String GatewayId;

    /**
    * Key name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Key id
    */
    @SerializedName("SecretKeyId")
    @Expose
    private String SecretKeyId;

    /**
    * Description, within 200 characters.
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get Instance ID. 
     * @return GatewayId Instance ID.
     */
    public String getGatewayId() {
        return this.GatewayId;
    }

    /**
     * Set Instance ID.
     * @param GatewayId Instance ID.
     */
    public void setGatewayId(String GatewayId) {
        this.GatewayId = GatewayId;
    }

    /**
     * Get Key name 
     * @return Name Key name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Key name
     * @param Name Key name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Key id 
     * @return SecretKeyId Key id
     */
    public String getSecretKeyId() {
        return this.SecretKeyId;
    }

    /**
     * Set Key id
     * @param SecretKeyId Key id
     */
    public void setSecretKeyId(String SecretKeyId) {
        this.SecretKeyId = SecretKeyId;
    }

    /**
     * Get Description, within 200 characters. 
     * @return Description Description, within 200 characters.
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Description, within 200 characters.
     * @param Description Description, within 200 characters.
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public ModifyCloudNativeAPIGatewaySecretKeyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyCloudNativeAPIGatewaySecretKeyRequest(ModifyCloudNativeAPIGatewaySecretKeyRequest source) {
        if (source.GatewayId != null) {
            this.GatewayId = new String(source.GatewayId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.SecretKeyId != null) {
            this.SecretKeyId = new String(source.SecretKeyId);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GatewayId", this.GatewayId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "SecretKeyId", this.SecretKeyId);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

