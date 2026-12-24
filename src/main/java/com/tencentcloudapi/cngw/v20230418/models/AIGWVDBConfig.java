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

public class AIGWVDBConfig extends AbstractModel {

    /**
    * <p>Request URL.</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>API key</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>vdb database.</p>
    */
    @SerializedName("Database")
    @Expose
    private String Database;

    /**
    * <p>vdb account.</p>
    */
    @SerializedName("Account")
    @Expose
    private String Account;

    /**
    * <p>Vector database type.</p><p>Valid values:</p><ul><li>ExternalVDB: Fixed to an external VDB cluster.</li></ul>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>VDB reference ID.</p>
    */
    @SerializedName("VDBConfigId")
    @Expose
    private String VDBConfigId;

    /**
    * <p>VDB reference configuration name.</p>
    */
    @SerializedName("VDBConfigName")
    @Expose
    private String VDBConfigName;

    /**
     * Get <p>Request URL.</p> 
     * @return Host <p>Request URL.</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>Request URL.</p>
     * @param Host <p>Request URL.</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>API key</p> 
     * @return ApiKey <p>API key</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>API key</p>
     * @param ApiKey <p>API key</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>vdb database.</p> 
     * @return Database <p>vdb database.</p>
     */
    public String getDatabase() {
        return this.Database;
    }

    /**
     * Set <p>vdb database.</p>
     * @param Database <p>vdb database.</p>
     */
    public void setDatabase(String Database) {
        this.Database = Database;
    }

    /**
     * Get <p>vdb account.</p> 
     * @return Account <p>vdb account.</p>
     */
    public String getAccount() {
        return this.Account;
    }

    /**
     * Set <p>vdb account.</p>
     * @param Account <p>vdb account.</p>
     */
    public void setAccount(String Account) {
        this.Account = Account;
    }

    /**
     * Get <p>Vector database type.</p><p>Valid values:</p><ul><li>ExternalVDB: Fixed to an external VDB cluster.</li></ul> 
     * @return Type <p>Vector database type.</p><p>Valid values:</p><ul><li>ExternalVDB: Fixed to an external VDB cluster.</li></ul>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Vector database type.</p><p>Valid values:</p><ul><li>ExternalVDB: Fixed to an external VDB cluster.</li></ul>
     * @param Type <p>Vector database type.</p><p>Valid values:</p><ul><li>ExternalVDB: Fixed to an external VDB cluster.</li></ul>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>VDB reference ID.</p> 
     * @return VDBConfigId <p>VDB reference ID.</p>
     */
    public String getVDBConfigId() {
        return this.VDBConfigId;
    }

    /**
     * Set <p>VDB reference ID.</p>
     * @param VDBConfigId <p>VDB reference ID.</p>
     */
    public void setVDBConfigId(String VDBConfigId) {
        this.VDBConfigId = VDBConfigId;
    }

    /**
     * Get <p>VDB reference configuration name.</p> 
     * @return VDBConfigName <p>VDB reference configuration name.</p>
     */
    public String getVDBConfigName() {
        return this.VDBConfigName;
    }

    /**
     * Set <p>VDB reference configuration name.</p>
     * @param VDBConfigName <p>VDB reference configuration name.</p>
     */
    public void setVDBConfigName(String VDBConfigName) {
        this.VDBConfigName = VDBConfigName;
    }

    public AIGWVDBConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWVDBConfig(AIGWVDBConfig source) {
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.Database != null) {
            this.Database = new String(source.Database);
        }
        if (source.Account != null) {
            this.Account = new String(source.Account);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.VDBConfigId != null) {
            this.VDBConfigId = new String(source.VDBConfigId);
        }
        if (source.VDBConfigName != null) {
            this.VDBConfigName = new String(source.VDBConfigName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "Database", this.Database);
        this.setParamSimple(map, prefix + "Account", this.Account);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "VDBConfigId", this.VDBConfigId);
        this.setParamSimple(map, prefix + "VDBConfigName", this.VDBConfigName);

    }
}

