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

public class AIGWESConfig extends AbstractModel {

    /**
    * <p>ip address.</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>Port.</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>ES username.</p>
    */
    @SerializedName("Username")
    @Expose
    private String Username;

    /**
    * <p>ES password.</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>Id of the ES inference model.</p>
    */
    @SerializedName("ModelId")
    @Expose
    private String ModelId;

    /**
    * <p>ES configuration ID.</p>
    */
    @SerializedName("ESConfigId")
    @Expose
    private String ESConfigId;

    /**
    * <p>ES configuration name.</p>
    */
    @SerializedName("ESConfigName")
    @Expose
    private String ESConfigName;

    /**
     * Get <p>ip address.</p> 
     * @return Host <p>ip address.</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>ip address.</p>
     * @param Host <p>ip address.</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>Port.</p> 
     * @return Port <p>Port.</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port.</p>
     * @param Port <p>Port.</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>ES username.</p> 
     * @return Username <p>ES username.</p>
     */
    public String getUsername() {
        return this.Username;
    }

    /**
     * Set <p>ES username.</p>
     * @param Username <p>ES username.</p>
     */
    public void setUsername(String Username) {
        this.Username = Username;
    }

    /**
     * Get <p>ES password.</p> 
     * @return Password <p>ES password.</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>ES password.</p>
     * @param Password <p>ES password.</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>Id of the ES inference model.</p> 
     * @return ModelId <p>Id of the ES inference model.</p>
     */
    public String getModelId() {
        return this.ModelId;
    }

    /**
     * Set <p>Id of the ES inference model.</p>
     * @param ModelId <p>Id of the ES inference model.</p>
     */
    public void setModelId(String ModelId) {
        this.ModelId = ModelId;
    }

    /**
     * Get <p>ES configuration ID.</p> 
     * @return ESConfigId <p>ES configuration ID.</p>
     */
    public String getESConfigId() {
        return this.ESConfigId;
    }

    /**
     * Set <p>ES configuration ID.</p>
     * @param ESConfigId <p>ES configuration ID.</p>
     */
    public void setESConfigId(String ESConfigId) {
        this.ESConfigId = ESConfigId;
    }

    /**
     * Get <p>ES configuration name.</p> 
     * @return ESConfigName <p>ES configuration name.</p>
     */
    public String getESConfigName() {
        return this.ESConfigName;
    }

    /**
     * Set <p>ES configuration name.</p>
     * @param ESConfigName <p>ES configuration name.</p>
     */
    public void setESConfigName(String ESConfigName) {
        this.ESConfigName = ESConfigName;
    }

    public AIGWESConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWESConfig(AIGWESConfig source) {
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Username != null) {
            this.Username = new String(source.Username);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.ModelId != null) {
            this.ModelId = new String(source.ModelId);
        }
        if (source.ESConfigId != null) {
            this.ESConfigId = new String(source.ESConfigId);
        }
        if (source.ESConfigName != null) {
            this.ESConfigName = new String(source.ESConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Username", this.Username);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "ModelId", this.ModelId);
        this.setParamSimple(map, prefix + "ESConfigId", this.ESConfigId);
        this.setParamSimple(map, prefix + "ESConfigName", this.ESConfigName);

    }
}

