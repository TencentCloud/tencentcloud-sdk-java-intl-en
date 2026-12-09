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

public class ExecuteDatabaseStatementRequest extends AbstractModel {

    /**
    * <p>ID of the platform-managed PostgreSQL database. The database must be in the READY state.</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>Only ADMIN is supported. The lowercase admin is compatible for backward compatibility.</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>SQL statement to execute, up to 10,000 characters. When executed through the console, each statement has a timeout of 15 seconds and returns up to 200 rows.</p>
    */
    @SerializedName("SQL")
    @Expose
    private String SQL;

    /**
    * <p>Binding parameters, as a JSON array string. Only one SQL statement is allowed when this parameter is used.</p>
    */
    @SerializedName("Parameters")
    @Expose
    private String Parameters;

    /**
    * <p>Workspace ID. It must belong to the current account.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
     * Get <p>ID of the platform-managed PostgreSQL database. The database must be in the READY state.</p> 
     * @return DatabaseId <p>ID of the platform-managed PostgreSQL database. The database must be in the READY state.</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>ID of the platform-managed PostgreSQL database. The database must be in the READY state.</p>
     * @param DatabaseId <p>ID of the platform-managed PostgreSQL database. The database must be in the READY state.</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>Only ADMIN is supported. The lowercase admin is compatible for backward compatibility.</p> 
     * @return Scope <p>Only ADMIN is supported. The lowercase admin is compatible for backward compatibility.</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>Only ADMIN is supported. The lowercase admin is compatible for backward compatibility.</p>
     * @param Scope <p>Only ADMIN is supported. The lowercase admin is compatible for backward compatibility.</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>SQL statement to execute, up to 10,000 characters. When executed through the console, each statement has a timeout of 15 seconds and returns up to 200 rows.</p> 
     * @return SQL <p>SQL statement to execute, up to 10,000 characters. When executed through the console, each statement has a timeout of 15 seconds and returns up to 200 rows.</p>
     */
    public String getSQL() {
        return this.SQL;
    }

    /**
     * Set <p>SQL statement to execute, up to 10,000 characters. When executed through the console, each statement has a timeout of 15 seconds and returns up to 200 rows.</p>
     * @param SQL <p>SQL statement to execute, up to 10,000 characters. When executed through the console, each statement has a timeout of 15 seconds and returns up to 200 rows.</p>
     */
    public void setSQL(String SQL) {
        this.SQL = SQL;
    }

    /**
     * Get <p>Binding parameters, as a JSON array string. Only one SQL statement is allowed when this parameter is used.</p> 
     * @return Parameters <p>Binding parameters, as a JSON array string. Only one SQL statement is allowed when this parameter is used.</p>
     */
    public String getParameters() {
        return this.Parameters;
    }

    /**
     * Set <p>Binding parameters, as a JSON array string. Only one SQL statement is allowed when this parameter is used.</p>
     * @param Parameters <p>Binding parameters, as a JSON array string. Only one SQL statement is allowed when this parameter is used.</p>
     */
    public void setParameters(String Parameters) {
        this.Parameters = Parameters;
    }

    /**
     * Get <p>Workspace ID. It must belong to the current account.</p> 
     * @return ZoneId <p>Workspace ID. It must belong to the current account.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Workspace ID. It must belong to the current account.</p>
     * @param ZoneId <p>Workspace ID. It must belong to the current account.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    public ExecuteDatabaseStatementRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExecuteDatabaseStatementRequest(ExecuteDatabaseStatementRequest source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.SQL != null) {
            this.SQL = new String(source.SQL);
        }
        if (source.Parameters != null) {
            this.Parameters = new String(source.Parameters);
        }
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "SQL", this.SQL);
        this.setParamSimple(map, prefix + "Parameters", this.Parameters);
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);

    }
}

