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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RevealDatabaseCredentialRequest extends AbstractModel {

    /**
    * <p>Workspace ID. It must belong to the current account.</p><p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>ID of the platform-hosted PostgreSQL database. The database must be in the READY state.</p><p>Database ID. The database must be READY.</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>Credential scope. Only `authenticator` is accepted. Default value: `authenticator`.</p><p>Only `authenticator` is accepted. If not specified, `authenticator` is used by default.</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
     * Get <p>Workspace ID. It must belong to the current account.</p><p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p> 
     * @return ZoneId <p>Workspace ID. It must belong to the current account.</p><p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Workspace ID. It must belong to the current account.</p><p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     * @param ZoneId <p>Workspace ID. It must belong to the current account.</p><p>Makers site ID. The site guard is used to confirm that the site belongs to the current account.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>ID of the platform-hosted PostgreSQL database. The database must be in the READY state.</p><p>Database ID. The database must be READY.</p> 
     * @return DatabaseId <p>ID of the platform-hosted PostgreSQL database. The database must be in the READY state.</p><p>Database ID. The database must be READY.</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>ID of the platform-hosted PostgreSQL database. The database must be in the READY state.</p><p>Database ID. The database must be READY.</p>
     * @param DatabaseId <p>ID of the platform-hosted PostgreSQL database. The database must be in the READY state.</p><p>Database ID. The database must be READY.</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>Credential scope. Only `authenticator` is accepted. Default value: `authenticator`.</p><p>Only `authenticator` is accepted. If not specified, `authenticator` is used by default.</p> 
     * @return Scope <p>Credential scope. Only `authenticator` is accepted. Default value: `authenticator`.</p><p>Only `authenticator` is accepted. If not specified, `authenticator` is used by default.</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Credential scope. Only `authenticator` is accepted. Default value: `authenticator`.</p><p>Only `authenticator` is accepted. If not specified, `authenticator` is used by default.</p>
     * @param Scope <p>Credential scope. Only `authenticator` is accepted. Default value: `authenticator`.</p><p>Only `authenticator` is accepted. If not specified, `authenticator` is used by default.</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    public RevealDatabaseCredentialRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RevealDatabaseCredentialRequest(RevealDatabaseCredentialRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);

    }
}

